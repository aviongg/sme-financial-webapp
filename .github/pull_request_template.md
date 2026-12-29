## What changed and why

## Risk areas
Tick all that apply, and say what the reviewer should look at.
- [ ] Financial calculation, posting, rounding or currency
- [ ] Login, roles, permissions or business (tenant) separation
- [ ] Database migration (number: V__)
- [ ] API contract used by the other developer
- [ ] Dependency, CI, Docker or deployment
- [ ] None of these

## Evidence
Commands run, commit tested, and results, including anything skipped or not tested.

## AI assistance
Which parts an AI wrote, and what you checked yourself. Write "none" if it was not used.

## Checklist
- [ ] I have read every line of this change and can explain it
- [ ] No real customer data, credentials, tokens or private keys (this repository is public)
- [ ] No existing Flyway migration edited; any new number was agreed with Suleman
- [ ] New behaviour has a test that fails without the change
- [ ] English and Urdu text and right-to-left layout checked, if the screen changed
- [ ] Documentation updated, if behaviour or setup changed
