# Random Name Picker

Simple, beautiful Android app to help you choose from a list of names at random.
Downloaded 1,100,000+ times on Google Play with a 4.7 rating after 6,000+ reviews.

## Download

<a href="https://play.google.com/store/apps/details?id=com.randomappsinc.studentpicker" target="_blank">
<img src="https://play.google.com/intl/en_us/badges/images/generic/en-play-badge.png" alt="Get it on Google Play" height="100"/></a>

## About this fork

This repository is a maintained fork of the original [Random Name Picker](https://github.com/Gear61/Random-Name-Picker)
by **Alexander Chiou** (Copyright 2015-present), which is no longer actively supported.

The original code would not compile out of the box — it referenced a `PremiumBackDoor`
class that is intentionally excluded from version control. This fork:

- Makes the project compile cleanly with `gradlew.bat assembleDebug`
  (Android Gradle Plugin 8.3.2, compileSdk 34, targetSdk 34, minSdk 21)
- Passes Android Lint with zero errors
- Replaces all source-code comments with meaningful, educational comments written so a
  developer with a B.S. in Computer Science can understand how the app works
- Replaces the defunct `jcenter()` repository with `mavenCentral()`
- Provides a `PremiumBackdoor.java` template (see below) so developers can set their own
  premium unlock password
- Includes JaCoCo offline instrumentation so Robolectric tests register in code coverage
- Extracts pure-Java presenters out of Android Activities/Adapters across all packages
  (choosing, editing, grouping, home, listpage, importdata, premium, backupandrestore,
  settings, speech, presentation, photo, views)
- Includes a comprehensive unit test suite (~135 test files, 520+ tests) runnable with
  `gradlew.bat testDebugUnitTest`. All tests pass. Jacoco coverage report is generated
  with `gradlew.bat jacocoTestReport`.
- Bumped app version to **5.0.0**

The project includes a growing unit test suite covering choosing logic, group creation,
data models, backup/restore JSON serialization, database operations, premium features,
theme, export, speech, home, list page, editing, settings, presentation, import, common
utilities, and string/name/JSON/time/random utilities.

### Running Tests

```cmd
gradlew.bat testDebugUnitTest
```

All tests must pass before committing. To generate a Jacoco code coverage report:

```cmd
gradlew.bat jacocoTestReport
```

Coverage report HTML is written to `app/build/reports/jacoco/index.html`.

**Current coverage:** ~48% instruction coverage across app-owned classes (up from ~15%).
Coverage is tracked per-package in `app/build/reports/jacoco/com.randomappsinc.studentpicker.*/index.html`.

### Test File Organization

| Directory | Packages covered |
|-----------|-----------------|
| `choosing/` | `NameChoosingPresenter`, `NameChoosingActivity` (Robolectric), `ChoosingSettings`, `ChoicesDisplayDialog`, `NameChoosingAdapter`, `NameChoosingHistoryManager` |
| `common/` | `Constants`, `Language`, `StandardActivity` (Robolectric) |
| `database/` | `DataSource` (Robolectric), `MySQLiteHelper`, `DatabaseTables`, `DatabaseColumns` |
| `editing/` | `EditNameListPresenter`, `EditNameListActivity` (Robolectric), `DuplicationDialog`, `DeleteNameDialog`, `EditNameListAdapter`, `NameEditChoicesDialog`, `NameListImporterDialog`, `RenameDialog` |
| `export/` | `CsvExporter` (plain + Robolectric), `TxtExporter` (plain + Robolectric) |
| `grouping/` | `GroupMakingPresenter`, `GroupMakingActivity` (Robolectric), `GroupMakingSettings`, `GroupMakingAdapter` |
| `home/` | `HomePresenter`, `HomeActivity` (Robolectric), `NameListsPresenter`, `NameListsAdapter` |
| `importdata/` | `FileImportPresenter`, `FileImportManager`, `FileImportType`, `ImportFromFileActivity` (Robolectric), `PhotoImportPresenter` |
| `init/` | `MyApplication`, `SplashActivity` (Robolectric) |
| `listpage/` | `ListLandingPagePresenter`, `ListLandingPageActivity` (Robolectric), `ListOptionsPresenter`, `ListOptionsAdapter`, fragment tests |
| `models/` | `ListDO`, `ListInfo`, `NameDO` |
| `photo/` | `PhotoUtilsPresenter`, `PhotoPresenter`, `PictureUtils` (Robolectric), `PictureFullViewActivity` (Robolectric), `PhotoImportManager`, `PhotoImportOptionsDialog` |
| `premium/` | `PremiumPresenter`, `PremiumFeaturePresenter`, `PaymentPresenter`, `BuyPremiumActivity` (Robolectric), `PaymentManager`, `PremiumFeatureOpener` |
| `presentation/` | `PresentationPresenter`, `PresentationActivity` (Robolectric), `PresentationManager`, `PresentationTextSizeDialog` |
| `settings/` | `SettingsPresenter`, `SettingsFragment` (Robolectric), `SettingsAdapter` |
| `speech/` | `SpeechPresenter`, `SpeechToTextPresenter`, `TextToSpeechPresenter`, `TextToSpeechManager` (Robolectric), `SpeechToTextManager` |
| `theme/` | `ThemeManager`, `ThemeMode` |
| `utils/` | `FileUtils`, `JSONUtils`, `NameUtils`, `PreferencesManager`, `RandomUtils`, `StringUtil`, `TimeUtils`, `UIUtils`, `PermissionUtils` |
| `backupandrestore/` | `BackupRestorePresenter`, `BackupDataManager`, `RestoreDataManager` |
| `views/` | `BottomNavigationPresenter`, `BottomNavigationView` |

Note: `PremiumBackdoor.java` in `app/src/main/java/.../premium/` is intentionally
excluded from version control via `.gitignore`. Developers must create their own copy
with their own `PASSWORD` constant (see "The Code Doesn't Compile?" above).

## The Code Doesn't Compile?

If you run this code, you will get a compilation error telling you that the
`PremiumBackDoor` class doesn't exist. The purpose of this class is to create a password
that developers (and friends of the developers) can enter in to get Random Name Picker
Premium for free. Simply create your own `PremiumBackDoor.java` with a public constant
variable named `PASSWORD`. You can set it to whatever you wish. When you type that string
into the name list creator, you will get Random Name Picker Premium.

This class is intentionally excluded from version control via `.gitignore` (line 10:
`*PremiumBackDoor*`). Create it at:

```
app/src/main/java/com/randomappsinc/studentpicker/premium/PremiumBackdoor.java
```

Example:

```java
package com.randomappsinc.studentpicker.premium;

public class PremiumBackdoor {
    public static final String PASSWORD = "your-chosen-password-here";
}
```

Note: the `.gitignore` entry uses the spelling `PremiumBackDoor` while the source file
and imports use `PremiumBackdoor`. On case-insensitive filesystems (Windows, macOS default)
these refer to the same file; on case-sensitive filesystems (Linux) make sure the spelling
matches exactly.

## Branch naming

Open issues from the original repository are tracked as numbered branches. Each issue fix
is developed on a branch labeled with its issue number, e.g. `fix/190-true-randomness`.

## License

    Copyright 2015-present Alexander Chiou

    Licensed under the Apache License, Version 2.0 (the "License");
    you may not use this file except in compliance with the License.
    You may obtain a copy of the License at

       http://www.apache.org/licenses/LICENSE-2.0

    Unless required by applicable law or agreed to in writing, software
    distributed under the License is distributed on an "AS IS" BASIS,
    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    See the License for the specific language governing permissions and
    limitations under the License.
