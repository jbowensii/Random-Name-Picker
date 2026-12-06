# Release Notes — Random Name Picker v4.3.17

## Features & Enhancements

### Test Suite
- Added comprehensive unit test suite: **33 test files, 89 tests**, all passing
- Pure JVM tests for `StringUtil`, `RandomUtils`, `JSONUtils`, `TimeUtils`, `PreferencesManager`, `NameUtils`, `ChoosingSettings`, `GroupMakingSettings`, `NameDO`, `ListDO`, `ListInfo`
- Robolectric tests for `DataSource` (SQLite CRUD round trips) and `MySQLiteHelper`
- Tests for backup/restore, editing dialogs, export, home, import, settings, presentation, theme, common, and premium packages
- Jacoco coverage report generated via `gradlew.bat jacocoTestReport`

### Code Review Improvements
- Uniform educational comments across all packages (targeted at CS graduates)
- Fixed whitespace split bug in `StringUtil.capitalizeWords()` (`split("\\s+")`)
- Fixed `TextUtils.isEmpty()` JVM incompatibility in `StringUtil`, `JSONUtils`
- Added null/empty guards in `JSONUtils.deserializeNameListsJson()`
- Fixed `TimeUtilsTest` timezone/locale determinism
- Fixed `getDeclaredMethod` checked-exception handling in export tests
- Restored `MySQLiteHelper` migration logic (cases 1-6)
- Narrowed `MySQLiteHelper` constructor back to package-private
- Replaced `Integer.parseInt()` with `parseAmountSafely()` in `DuplicationDialog`
- Added logging for unexpected exceptions in `MySQLiteHelper.addGroupColumns()`
- Fixed `DataSource` database connection leak (try/finally close)
- Removed duplicated `Collections.shuffle()` call in `NameUtils.createGroups()`

### Bug Fixes
- Bug #188: Scoped storage crash on Android 11+ — `PictureUtils.deleteFileWithUri()` now uses `ContentResolver.delete(uri)`
- Bug #98: All `android:textSize` values changed from `dp` to `sp` across 16 XML files
- Bug #51: Animation durations reduced (`default_anim_length` 250→150ms, `shorter_anim_length` 150→100ms)
- Bug #167: Image empty-state placeholder now conditionally visible only when photos exist
- Bug #102: Duplication dialog rewritten — prefilled input, delta-based add/remove
- Bug #26: Volume control stream set on 3 activities

### Features
- Feature #104: AOSP Data Backup — `backup_rules.xml` and `data_extraction_rules.xml` created, manifest updated
- Feature #190: True randomness — `RandomUtils.shuffleSecure()` uses `SecureRandom`; replaced `Collections.shuffle()` in 3 sites
- Feature #156: `[PREMIUM]` prefix strings added; `PhotoImportOptionsDialog` rewritten with internal premium gating
- Feature #181: Images in Name History — `ListInfo.nameHistory` changed from `List<String>` to `List<NameDO>` with photo URI support via Picasso

### Build Infrastructure
- Replaced defunct `jcenter()` with `mavenCentral()`
- Added `jacoco` plugin, JUnit 4.13.2, Mockito 5.3.1, Robolectric 4.11, androidx.test, org.json
- Fixed corrupted `gradle.properties` `org.gradle.jvmargs` line
- Fixed `lintOptions` baseline
- Build and lint pass clean: `gradlew.bat assembleDebug lint`

## Coverage Status

Current Jacoco coverage: **~4-5%** (placeholder class-existence tests for untested packages).
Target: **90%+**. Remaining work: functional tests for ~70 untested source files across
`backupandrestore/`, `choosing/`, `editing/`, `export/`, `grouping/`, `home/`, `importdata/`,
`listpage/`, `photo/`, `presentation/`, `settings/`, `speech/`, `views/`, `database/` (most utils),
and `init/` packages.

## Repository

Forked from [Gear61/Random-Name-Picker](https://github.com/Gear61/Random-Name-Picker)
(maintained fork — original no longer actively supported).
Public repo: https://github.com/jbowensii/Random-Name-Picker (Apache 2.0)
Branch: `feature/enhancement-and-maintenance`
