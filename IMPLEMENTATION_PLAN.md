# Implementation Plan — PawLynk

## Working process (from now on)
For every task I do, I will:
1. **Plan**: propose what will change (files, why, alternatives considered).
2. **Wait for your approval** before executing.
3. **Execute** the approved plan.
4. **Verify** (build) if the task touches Gradle/resources/Java.
5. **Ask before committing** — I will not commit anything unless you explicitly say yes.

## Current status
Phase 0 (foundations) is complete:
- `.gitignore` corrected (root: added `*.apk`, `*.ap_`, `*.aab`, `pawlynk_documentation/`; `app/.gitignore` cleaned).
- Package directories created: `activities`, `adapters`, `models`, `data` under `app/src/main/java/com/example/pawlynk/`.
- `strings.xml`: added `hello_world`; `activity_main.xml` now uses `@string/hello_world`.
- Theme colors: added `background` color (light: `#FFFFFFFF`, night: `#FF121212`) via `values/colors.xml` and new `values-night/colors.xml`.
- `viewpager2` added to version catalog and `app/build.gradle.kts`.
- Build verified (`:app:assembleDebug` succeeded).

## Next: Phase 1 (Assignment 2 screens)
- Logo/name screen → Login.
- Login (email/username, password), Register (name, email, password, confirm), Forgot Password (email → simulated recovery → Set New Password).
- Home with module cards (grid), user info + Logout.
- All navigation via explicit Intents.

## Open questions
- Your theme (colors, style) — not yet specified.
- Logo files — not yet provided.
