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

## Phase 2a (registration with role) — complete, committed (`a5d0a7b`)
- Sign up → **role selection first** (Reporter | Rescuer) → **one** registration screen (name, email, password, confirm, city); rescuers must tick a required **"I am 18 or older" checkbox** — registration blocked without it.
- Rescuer keeps all Reporter functionality (single dashboard); reporters cannot see the case feed — only their own reported cases.
- Shared in-memory store (role-filtered views). App 2 (Service Providers) deferred.
- **Bugs fixed during 2a:** wrong `MaterialCheckBox` package in XML (crash → bounced to Login) + `CheckBox` cast mismatch — full write-up in `docs/DEV_LOG.md` (B4).
- Build verified + tested on device.

## Phase 2b (Reporter screens) — complete, pending commit
- **Report form** (`ReportFormActivity`): species (Dog/Cat/Other + Other text), 7 condition-tag checkboxes (≥1), urgency (Low/Medium/High/Critical), description; validation; submit → `InMemoryCaseStore` → Home on Reports tab.
- **Own cases list** ("Reports" tab): ListView + custom `CaseAdapter` (BaseAdapter), status badges (Pending / Rescued / Cancelled / Animal Not Found / Active), empty state + Report a Stray button, own cases only, most recent first.
- **Data layer (D4/Q4=A):** `models/Case` + `data/InMemoryCaseStore` (A3 internal data source).
- **Role-aware nav (D14):** Reporter = Home/Activity/Reports; Rescuer = Home/Feed/My Cases; **drawer** (hamburger) = Profile / Settings (stub) / Logout. Home = "Report a Stray" CTA + stats line (REP-13b).
- Removed superseded: `ReportFragment`, `fragment_report.xml`, `bottom_nav_menu.xml`.
- **Bug fixed:** B5 (missing + duplicate string resources) — `docs/DEV_LOG.md`.
- Build verified (`:app:assembleDebug` succeeded). **Device test pending.**

## Auth v2 (Claude mockup rebuild) — complete, pending commit
- **Decision D16** (refines D12): reference = Claude screens (`E:\Desktop\PawLynk\MAD-I (Pawlynk)\screens by claude\`) + `PawLynk_Screen_Flow.md`; requirements still from PRD v1.7.
- Restyled Login ("Welcome back", or-divider, Continue with Google), Register (static labels, pill buttons), Forgot password (header + bottom-pinned button).
- Register: DOB (Material date picker) replaces checkbox + city; Rescuer <18 → **Under 18 blocked** screen → "Continue as a Reporter" (activity result, data kept) / "Go back".
- New: **Set location** (4 city chips + simulated current location + map placeholder), **Rescuer levels** (Scout/Rescuer/Veteran), **Verify ID** (simulated upload + Skip), **Verify email** (built, **not wired** yet).
- Registration now ends at **Home directly**; Rescuer chain: Register → Set location → Levels → Verify ID → Home (CLEAR_TASK).
- Google sign-in buttons behind `auth/GoogleSignInHelper` seam (backend later; toast for now).
- Build verified + **installed on device**; user test pending.

## Next: Phase 2c (Rescuer screens) then Phase 3 (remaining A3 components)
- Rescuer: feed of open cases (Open/Ongoing/Resolved tabs), claim, template selection, case dashboard (chain + timeline + quick status chips), My Cases (Reports + Rescue History), Activity tab content, case detail view (REP-14).
- Phase 3: options/context/popup menus, TabLayout + ViewPager2 tabs.
