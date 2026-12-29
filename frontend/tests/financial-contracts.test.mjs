import assert from 'node:assert/strict';
import { readFileSync } from 'node:fs';
import { test } from 'node:test';
import ts from 'typescript';

const source = readFileSync(new URL('../src/lib/api/financial-contracts.ts', import.meta.url), 'utf8');
const compiled = ts.transpileModule(source, { compilerOptions: { module: ts.ModuleKind.ESNext, target: ts.ScriptTarget.ES2022 } }).outputText;
const { RESULT_STATES, SNAPSHOT_ITEMS } = await import(`data:text/javascript,${encodeURIComponent(compiled)}`);
const root = '../../contracts/fixtures/';
const fixture = name => JSON.parse(readFileSync(new URL(`${root}${name}.json`, import.meta.url), 'utf8'));
const businesses = ['trading-pkr', 'trading-illustrative-tax', 'services', 'missing-cost', 'two-businesses']
  .flatMap(name => fixture(name).businesses);

function assertStated(value, state, reason) {
  assert.ok(state in RESULT_STATES, `unknown state ${state}`);
  assert.equal(value !== null, RESULT_STATES[state]);
  if (value !== null) assert.match(value, /^-?\d+(\.\d{1,4})?$/);
  if (state !== 'VALID') assert.ok(reason);
}

test('snapshots state every item, as decimal strings or as unknown with a reason', () => {
  for (const { snapshot } of businesses) {
    assert.deepEqual(Object.keys(snapshot.figures).sort(), [...SNAPSHOT_ITEMS].sort());
    for (const figure of Object.values(snapshot.figures)) assertStated(figure.amount, figure.state, figure.reason);
  }
});

test('metrics follow the same rule', () => {
  for (const { metrics } of businesses) for (const metric of metrics) assertStated(metric.value, metric.state, metric.reason);
});

test('the states and items match the backend types', () => {
  const java = file => readFileSync(new URL(`../../backend/src/main/java/com/app/sme_health_backend/financialcontracts/read/${file}.java`, import.meta.url), 'utf8');
  const states = Object.fromEntries([...java('ResultState').matchAll(/^    ([A-Z_]+)\((true|false)\)/gm)].map(([, name, value]) => [name, value === 'true']));
  assert.deepEqual(states, { ...RESULT_STATES });
  const items = java('FinancialSnapshot').match(/enum Item \{([\s\S]*?)\n    \}/)[1].replace(/\/\*\*.*?\*\//gs, '');
  assert.deepEqual(items.match(/[A-Z_]+/g), [...SNAPSHOT_ITEMS]);
});
