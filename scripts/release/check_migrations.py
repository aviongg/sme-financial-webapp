"""Refuse a change that edits, renames or deletes an existing Flyway migration,
reuses a version number, or adds one at or below the newest version on the base.

Usage: python3 scripts/release/check_migrations.py BASE_COMMIT
"""
import re
import subprocess
import sys

DIRECTORY = "backend/src/main/resources/db/migration"
NAME = re.compile(r"V(\d+)__\w+\.sql$")


def git(*args):
    return subprocess.run(["git", *args], check=True, capture_output=True, text=True).stdout


def migrations(commit):
    """Map file name to content hash for each migration in a commit."""
    found = {}
    for line in git("ls-tree", "-r", commit, "--", DIRECTORY).splitlines():
        details, path = line.split("\t", 1)
        found[path.removeprefix(DIRECTORY + "/")] = details.split()[2]
    return found


def problems(old, new):
    issues = [f"{name}: an existing migration was edited, renamed or deleted"
              for name, content in sorted(old.items()) if new.get(name) != content]
    versions = {}
    for name in new:
        match = NAME.fullmatch(name)
        if match:
            versions.setdefault(int(match[1]), []).append(name)
        else:
            issues.append(f"{name}: expected a name like V53__short_description.sql")
    issues += [f"V{version} is used more than once: {', '.join(sorted(names))}"
               for version, names in sorted(versions.items()) if len(names) > 1]
    newest = max((int(m[1]) for m in map(NAME.fullmatch, old) if m), default=0)
    issues += [f"{name}: must be numbered above V{newest}"
               for version, names in sorted(versions.items()) for name in sorted(names)
               if name not in old and version <= newest]
    return issues


def main():
    if len(sys.argv) != 2:
        raise SystemExit(__doc__)
    base = git("merge-base", sys.argv[1], "HEAD").strip()
    old, new = migrations(base), migrations("HEAD")
    issues = problems(old, new)
    # A version merged to the base after this branch started also collides.
    current = migrations(sys.argv[1])
    added = {m[1] for n in new if n not in old and (m := NAME.fullmatch(n))}
    issues += [f"{name}: this version has since been used on the base branch"
               for name in sorted(current) if name not in old and name not in new
               and (m := NAME.fullmatch(name)) and m[1] in added]
    if issues:
        raise SystemExit("\n".join(issues))
    print(f"{len(new)} migrations; {len(new) - len(old)} new; none changed")


if __name__ == "__main__":
    main()
