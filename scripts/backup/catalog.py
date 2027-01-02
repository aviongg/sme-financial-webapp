"""V52 + explicit V53 structural/grant inventory queries. No domain rows or credentials are returned."""
import hashlib
import json
import copy
from pathlib import Path

MANIFEST = Path(__file__).with_name('manifests') / 'v52.json'
V53_DELTA = Path(__file__).with_name('manifests') / 'v53_delta.json'
CATALOG_SQL = MANIFEST.with_name('catalog.sql').read_text(encoding='utf-8')


def load_manifest():
    return json.loads(MANIFEST.read_text(encoding='utf-8'))


def load_v53_delta():
    return json.loads(V53_DELTA.read_text(encoding='utf-8'))


def apply_v53_delta(base_manifest=None):
    """Apply the reviewed V53 delta over frozen v52.json without modifying the frozen V52 file."""
    manifest = copy.deepcopy(base_manifest or load_manifest())
    delta = load_v53_delta()
    manifest['migration_sha256'].update(delta['migration_sha256'])
    catalog = manifest['catalog']
    catalog['functions'].update(copy.deepcopy(delta['added_functions']))
    for table_name, table_delta in delta['table_deltas'].items():
        table = catalog['tables'][table_name]
        table['grants'] = copy.deepcopy(table_delta['grants'])
        table['triggers'].update(copy.deepcopy(table_delta['added_triggers']))
    return manifest


def load_effective_manifest():
    return apply_v53_delta(load_manifest())


def compare_catalog(actual, expected=None, ignore_owners=False):
    """Exact known public objects, column/constraint/index/trigger definitions and grants."""
    expected = (expected or load_effective_manifest())['catalog']
    if ignore_owners:
        actual, expected = copy.deepcopy(actual), copy.deepcopy(expected)
        for catalog in (actual, expected):
            catalog.pop('schema_owner', None)
            catalog.get('schema_grants', {}).pop('finsight_migrator', None)
            for section in ('tables', 'sequences', 'functions'):
                for obj in catalog.get(section, {}).values():
                    obj.pop('owner', None)
                    obj.get('grants', {}).pop('finsight_migrator', None)
    problems = []
    for field in ('schema_owner', 'schema_grants', 'extensions', 'tables', 'sequences', 'functions'):
        if ignore_owners and field == 'schema_owner':
            continue
        if field in ('tables', 'sequences', 'functions'):
            got, wanted = actual.get(field, {}), expected[field]
            for name in sorted(set(got) | set(wanted)):
                if got.get(name) != wanted.get(name):
                    problems.append(f'{field}:{name}')
        elif actual.get(field) != expected[field]:
            problems.append(field)
    return problems


def migration_digest(directory):
    return {p.name: hashlib.sha256(p.read_text(encoding='utf-8-sig').replace('\r\n','\n').encode()).hexdigest()
            for p in sorted(directory.glob('V*__*.sql'))}
