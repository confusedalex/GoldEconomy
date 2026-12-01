# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [2.1.3] - 2026-12-01
### Fixed
- Forgot to bump the version for 2.1.2, so the plugin still reported 2.1.1. This release just bumps the version.
## [2.1.2] - 2026-12-01
### Added
- added baltop command to view a leaderboard of all balances (thanks to @jnsthepigeon!)
### Changed
- Update checker now uses Modrinth instead of SpigotMC and the update warning links to the Modrinth page
## [2.1.1] - 2026-10-07
As I implemented Folia support I just tested it with a single player on a Folia server. Turns out, that you need many,
many players (or simulate some threads) to really find the errors and race condition. I'm sorry for any data loss or
inconvenience you might have encountered.
### Fixed
- Spending gold from bank account and inventory now returns the correct amount (This was only a display bug, the logic was correct)
- Folia: Balance changes from different regions at the same time no longer get lost.
- Folia: Vault and `/bank remove` now use the correct thread to change inventories.
- Folia: Balances are saved again after a player leaves.
- Folia: Saves from several threads at once no longer corrupt the balance file.
### Changed
- Remove fakeAccounts file and different logic for fake accounts. As a user/admin nothing the plugin still behaves as expected. Just simplified the code.
- Language now relies on 2-letter codes like "en" and not "en_US". This is an internal change. 4-letter codes like are still supported.
## [2.1.0] - 2026-09-18
### Added
- Add VaultUnlocked Support

## [2.0.0] - 2026-09-18
This release drops support for Spigot and now fully depends on Paper
starting with version 1.21.11.
Spigot users are advised to use Paper instead.

### Added
- /pay alias for /bank pay
- Support [Folia](https://papermc.io/software/folia/)

### Changed
- **Breaking:** Switched Spigot API to Paper API 1.21.11.

## [1.13.0] - 2026-08-06
### Added
- Turkish translations from [Weblate](https://hosted.weblate.org/projects/thegoldeconomy/). 

## [1.12.1] - 2026-04-20

### Fixed
- Spelling mistake in Bulgarian

## [1.12.0] - 2026-03-07

### Added

- "/bal" alias for "/bank balance"

## [1.11.0] - 2026-02-15

### Added

- Russian language

## [1.10.0] - 2025-11-13

### Added

- Polish language
- Tamil language

[1.13.0]: https://github.com/confusedalex/GoldEconomy/releases/tag/v1.13.0
[1.12.1]: https://github.com/confusedalex/GoldEconomy/releases/tag/v1.12.1
[1.12.0]: https://github.com/confusedalex/GoldEconomy/releases/tag/v1.12.0
[1.11.0]: https://github.com/confusedalex/GoldEconomy/releases/tag/v1.11.0
[1.10.0]: https://github.com/confusedalex/GoldEconomy/releases/tag/1.10.0
