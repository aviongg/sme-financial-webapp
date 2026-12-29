import unittest

from check_migrations import problems

OLD = {"V1__a.sql": "aaa", "V2__b.sql": "bbb"}


class MigrationGuardTests(unittest.TestCase):
    def test_accepts_next_version(self):
        self.assertEqual([], problems(OLD, OLD | {"V3__c.sql": "ccc"}))

    def test_refuses_edit_rename_and_delete(self):
        self.assertTrue(problems(OLD, OLD | {"V2__b.sql": "changed"}))
        self.assertTrue(problems(OLD, {"V1__a.sql": "aaa", "V2__renamed.sql": "bbb"}))
        self.assertTrue(problems(OLD, {"V1__a.sql": "aaa"}))

    def test_refuses_reused_old_or_malformed_version(self):
        self.assertTrue(problems(OLD, OLD | {"V2__other.sql": "ccc"}))
        self.assertTrue(problems({"V5__a.sql": "aaa"}, {"V5__a.sql": "aaa", "V4__b.sql": "bbb"}))
        self.assertTrue(problems(OLD, OLD | {"V3_missing_underscore.sql": "ccc"}))


if __name__ == "__main__":
    unittest.main()
