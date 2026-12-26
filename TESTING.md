# Testing and known bugs

This file feeds the repo's GitHub issues. Each `###` entry under **Known bugs** becomes a Bug issue, and each one under **To test** a Testing issue. After adding entries, run `python3 scripts/sync_issues.py <path to this checkout>` from [ucucraft/.github](https://github.com/ucucraft/.github). It opens the missing issues and writes their numbers after the headings. When an issue is closed, remove its entry.

## Known bugs

None known.

## To test

### Which events each plant fires on Paper · #3

**Kind:** Needs testing · **Environment:** scratch Paper 26.4 server, fresh Sundered Sea world, raised `randomTickSpeed`

From the README's "Not yet verified on a live server":

- [ ] Every listed plant reaches the event the plugin listens to (bamboo and cave vines may fire `BlockGrowEvent` instead of `BlockSpreadEvent`)
- [ ] The sapling stage step is silent, and the sapling is still in place at `StructureGrowEvent`
- [ ] Dispenser bone meal fires `BlockFertilizeEvent`, so dispensers can't bypass the rule

### Growth rates at home, kindred and foreign spots · #4

**Kind:** Needs testing · **Environment:** as above

- [ ] Plant wheat, oak saplings and sugar cane at a native, a kindred and a foreign spot; after a fixed time, kindred has about 25% of the native growth and foreign none
- [ ] `/growth` names the right region, belt and verdicts at Heartland centre (X 312, Z −299)
- [ ] Bone meal in a denied spot is refused and not used up
- [ ] Mushrooms deeper than `surface-depth` grow normally

### Seed Reliquary growth · #5

**Kind:** Needs testing · **Environment:** server with Countries and a Seed Reliquary in a country shrine

- [ ] Kindred plants (crops, saplings, bone meal) in the country's claims grow at 50% (37.5% at half strength) instead of the configured 25%
- [ ] Native plants still always grow, and blocked ones never do
