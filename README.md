# StayView Android — starter repo

Frontend Developer Role-Based Lab · Mobile (Android) track · Jira STAY-4.
Synthetic brownfield Jetpack Compose app. Participants add the skills, rules,
subagents, plan, V2 card, tests, and report during the lab — none are included here.

## Setup
1. Open this folder in Android Studio and let Gradle sync (bundled JDK 17).
2. Create the Gradle wrapper once — the wrapper JAR is not committed in this starter:
   `gradle wrapper --gradle-version 8.9` from the Android Studio terminal,
   then commit `gradlew`, `gradlew.bat`, and `gradle/wrapper/`.
3. Start an emulator (Device Manager), then `./gradlew assembleDebug` (Windows: `gradlew.bat assembleDebug`).

Package / application id: `com.stayview`.
After the lab adds the override, V2 is switched on with:
`adb shell am start -n com.stayview/.MainActivity --ez FF_ROOM_LISTING_V2 true`

## Layout
- `app/src/main/java/com/stayview/` — MainActivity; rooms/ (RoomListScreen, RoomCard = V1 do not replace, FilterBar); core/ (FeatureFlags, Analytics, Models)
- `app/src/test`, `app/src/androidTest` — baseline tests
- `docs/` — workshop-config.json (do not edit), jira_figma_artifacts/ (no-MCP files), perf-baseline.json, MCP_SETUP.md
- `.cursor/rules/` — instructor rules (read, do not edit). `.cursor/skills/` and `.cursor/agents/` start empty.

Instructor: replace `figmaDesignUrl` in docs/workshop-config.json and add
`docs/jira_figma_artifacts/figma-stay4-android-design.png` before release.
