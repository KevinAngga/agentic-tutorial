# AgenticTutorial

Single-module Android app, Jetpack Compose + Material 3. Currently the Android Studio
starter template — `MainActivity` hosts a `Scaffold` with a `Greeting` composable.

## Build & test

```bash
./gradlew assembleDebug          # build
./gradlew test                   # JVM unit tests (app/src/test)
./gradlew connectedAndroidTest   # instrumented tests, needs a device/emulator
./gradlew lint                   # Android lint
```

## Layout

- `:app` — the only module. `com.angga.agentictutorial` is both namespace and applicationId.
- `app/src/main/java/com/angga/agentictutorial/` — sources.
- `ui/theme/` — `Theme.kt`, `Color.kt`, `Type.kt`. Wrap new UI in `AgenticTutorialTheme`.
- `gradle/libs.versions.toml` — version catalog. **All** dependencies go here, referenced
  as `libs.*`; never hardcode a version in a `build.gradle.kts`.

## Conventions

- Kotlin DSL for Gradle (`.kts`), `kotlin.code.style=official`.
- minSdk 24, targetSdk/compileSdk 36, Java 11 source/target compatibility.
- Compose only — no XML layouts or Views. `buildFeatures.compose = true`.
- Every composable takes `modifier: Modifier = Modifier` as its first optional param and
  applies it to its root element.
- Pair new screen-level composables with an `@Preview` wrapped in `AgenticTutorialTheme`.
- Material 3 components (`androidx.compose.material3`), not Material 2.

## Notes

- No DI, networking, persistence, or navigation yet. If a task needs one, propose the
  library before adding it rather than picking one unilaterally.
- `local.properties` is machine-specific and gitignored — never edit or commit it.
