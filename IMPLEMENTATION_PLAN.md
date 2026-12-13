# Implementation Plan — PawLynk

## Working process (from now on)
For every task I do, I will:
1. **Plan**: propose what will change (files, why, alternatives considered).
2. **Wait for your approval** before executing.
3. **Execute** the approved plan.
4. **Verify** (build) if the task touches Gradle/resources/Java.
5. **Ask before committing** — I will not commit anything unless you explicitly say yes.

## Current status
Phase 0 (foundations) is complete and committed:
- `.gitignore` corrected (root: added `*.apk`, `*.ap_`, `*.aab`, `pawlynk_documentation/`, `docs/`, `AGENTS.md`; `app/.gitignore` cleaned).
- Package directories created: `activities`, `adapters`, `models`, `data`, `fragments`.
- Theme colors: Purple Bliss palette (light + night) in `colors.xml`; Material3 color roles in `themes.xml`.
- `viewpager2` added to version catalog and `app/build.gradle.kts`.

## Phase 1 (Assignment 2 screens) — complete, pending commit
- Splash (logo) auto-advances to Login after 3s (explicit Intent).
- Login (email, password; simulated auth), Register (name, email, password, confirm), Forgot Password → Set New Password — all with validation (pwd ≥ 8, letter+number, match, email format).
- **Design (user-approved):** logo above auth headings, Material floating-label inputs, "Forgot password?" / "Sign up" as text links.
- **Home:** BottomNavigationView (Home / Report / Feed / Profile) + fragment tabs; Profile tab = user info, GridLayout stats (Rescues/Points/Level), Logout.
- All screen-to-screen navigation via explicit Intents; tab switches via Fragments.
- Build verified (`:app:assembleDebug` succeeded).

## Next: Phase 2 (Assignment 3 components)
- Adapters + internal (in-memory) data source.
- Options menu, context menu, popup menu.
- TabLayout + ViewPager2 (tabs), NavigationView (drawer).
- Keep all Phase 2 features from A2 working.
