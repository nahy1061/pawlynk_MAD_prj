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

## Phase 2a (registration with role) — complete, pending commit
- Sign up → **role selection first** (Reporter | Rescuer) → **one** registration screen (name, email, password, confirm, city); rescuers must tick a required **"I am 18 or older" checkbox** — registration blocked without it.
- Rescuer keeps all Reporter functionality (single dashboard); reporters cannot see the case feed — only their own reported cases.
- Shared in-memory store (role-filtered views). App 2 (Service Providers) deferred.
- **Bugs fixed during 2a:** wrong `MaterialCheckBox` package in XML (crash → bounced to Login) + `CheckBox` cast mismatch — full write-up in `docs/DEV_LOG.md` (B4).
- Build verified (`:app:assembleDebug` succeeded) + tested on device.

## Next: Phase 2b (Reporter screens) then 2c (Rescuer screens)
- Reporter: report form (species, condition tags, urgency, description), own cases list with status badges.
- Rescuer: feed of open unassigned cases, claim, template selection, case dashboard (chain + timeline), My Cases (one tab: Reports + Rescue History).
