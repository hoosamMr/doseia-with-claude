# Doseia Lab

Native Android app, Kotlin and Jetpack Compose. The models are customers, jobs,
operations, machines and tools. The owner has not yet confirmed the target users,
online sync, or what the Management tab does: ask, do not assume.

## Rules for everyone
- Never edit `~/Documents/Android/project Azorian/LDB`. It is the owner's original project,
  which the owner builds separately.
- Never touch that project's GitHub repository (`Atid-final-project`): no push, branch, pull request, issue or settings
  change, and never add it as a remote here. This project is a separate copy.
- Do not copy work from this project into the original.
- This project's only remote is `origin`: https://github.com/hoosamMr/doseia-with-claude.git
  It is public, so everything pushed there can be read by anyone.
- Commit and push here only when the owner approves. Never force-push.
- Work on a feature branch, not on `main`. Before switching branches, check `git status`
  and keep the owner's uncommitted work.
- Do only the approved task. Report other problems instead of fixing them.
- Add or upgrade a dependency only if the approved plan names it. Versions go in `gradle/libs.versions.toml`.
- Never put secrets, keys or real customer data in the code.
- Report honestly: say what you ran, what failed and what you did not check.
- The owner is learning. Explain decisions in short, simple English.

## Modules
| Module | Contains | May depend on |
|---|---|---|
| `:core:model` | Plain Kotlin data classes, no Android code | nothing |
| `:core:data` | Room, DAOs, entities, repositories | `:core:model` |
| `:app` | Compose UI, ViewModels, Navigation 3, Hilt modules | both |

## Conventions
- The app is named "Doseia Lab" with app ID `com.meray.doseia.lab`, so it installs next to the
  original Doseia (`com.meray.doseia`). Never change the ID back. The code packages keep the old name.
- Package roots: `com.meray.doseia` (app), `com.meray.core.data`, `com.meray.core.model`.
- One package per feature: `presentation/<feature>/` with `<Feature>Screen.kt` and `<Feature>ViewModel.kt`.
- Data flow: DAO -> repository -> ViewModel -> screen. Screens never use a DAO or repository.
- Repositories return models, never Room entities. New ones implement `CrudRepository<T, ID>`.
- Lists are `Flow`; single writes and reads are `suspend`.
- Hilt providers are in `app/src/main/java/com/meray/doseia/di/`. `:core:data` does not use Hilt.
- Navigation keys are `@Serializable` and live in `navigation/DoseiaNavKeys.kt`.
- Room schemas are exported to `core/data/schemas/` and belong in git. A schema change needs
  a version increase and a migration. Never use destructive migration.
- AGP 9 has Kotlin built in: do not add the `org.jetbrains.kotlin.android` plugin.

## Commands
Run from the project root. The path contains spaces, so quote it.
```bash
./gradlew :app:assembleDebug        # build
./gradlew testDebugUnitTest         # unit tests, Android modules
./gradlew :core:model:test          # unit tests, model module
./gradlew :app:lintDebug            # Android lint
```

### Emulator
Always use a read-only emulator, so tests never change the owner's installed apps or data:
```bash
~/Library/Android/sdk/emulator/emulator -avd Pixel_7 -read-only -no-snapshot-save -no-window -no-audio -port 5580
ANDROID_SERIAL=emulator-5580 ./gradlew connectedDebugAndroidTest
~/Library/Android/sdk/platform-tools/adb -s emulator-5580 emu kill
```
Start it in the background. Always name the device. Stop only the emulator you started.
Never run device tests on the owner's phone.

## Team workflow
The main session is the team lead. The agents are in `.claude/agents/`.
1. `android-architect` writes a plan. **The owner approves it.**
2. `android-data-developer` builds the data layer, then `android-ui-developer` builds the UI.
   They work one after the other, never at the same time.
3. `android-tester` and `android-reviewer` check the finished work at the same time.
4. The developer who owns the file fixes what they find, and the failed checks run again.
5. The lead runs the final build and tests, and shows the owner the result with screenshots.
6. **The owner approves**, and then the lead commits.

Agents do not see the conversation: give each one the approved plan, the relevant files and
what "done" means. For a small fix, the lead works without the team.
