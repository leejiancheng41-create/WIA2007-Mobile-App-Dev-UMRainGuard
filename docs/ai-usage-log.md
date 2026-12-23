# UM RainGuard — AI Usage Log (Level 2 Appendix)

| Field | Details |
|---|---|
| **Document ID** | AI-01 — Mandatory AI Usage Log Appendix |
| **Course / Project** | WIA2007 Mobile Application Development — BudiBytes (`UM RainGuard`) |
| **Applicable Policy** | Universiti Malaya Policy & Guidelines for Use of AI — **Level 2 (Limited Usage – Specific Tasks Only)** |
| **Scope** | Covers (1) justification of in-app AI features and (2) transparent logging of development-time Generative AI assistance across all contributors. |

---

## 1. Justification of In-App AI Capabilities

UM RainGuard integrates AI selectively in **Module 3 (AI-Assisted Report Triage)** so that AI serves a concrete operational problem rather than decorating the interface:

* **Natural Language Processing (Categorisation & Summarisation):** During heavy rainstorms on the Universiti Malaya campus, free-text hazard reports from students arrive rapidly with inconsistent wording. Module 3 uses structured NLP inference (Gemini API with a deterministic local rule-based fallback, `DemoAiTriageClient`) to suggest a hazard category, severity level, and concise moderator summary.
* **Guided Emergency Response & Safety Advice:** Immediately upon submission, the triage layer generates role-appropriate safety guidance for campus users (e.g., avoiding flooded walkways or downed power lines) while surfacing actionable dispatch hints and duplicate-report indicators for administrators.
* **Human-in-the-Loop & Privacy Safeguards:** AI output never overwrites a human decision silently. Moderators can override both severity and category with mandatory audit reasons (`OVERRIDE_AI`). All outbound prompts are restricted to an allowlisted, PII-redacted payload, and network failures gracefully degrade to offline rule-based triage or manual review.

---

## 2. Level 2 Boundary & Human Intellectual Contribution

In accordance with UM Level 2 guidelines, Generative AI tools were restricted to **brainstorming, refining wording/documentation, clarifying technical jargon/APIs, debugging advice, bounded code refinement, and test scaffolding**.

All core software engineering and intellectual work remained **human-authored**:
* **Architecture & Data Modeling:** Five-module system specification (`MS-01`), Room relational schema, entity relationships, and public/private data projection boundaries.
* **Concurrency, Synchronization & Performance:** Background `ExecutorService` scheduling for Room writes, `LiveData`/`MediatorLiveData` observer lifecycle management, resolution of database-teardown race conditions, network timeout boundaries, and model-latency trade-offs.
* **Security, Privacy & Business Logic:** Role-based access control (RBAC), moderation state-machine transitions, sign-out back-stack clearing, and API-key isolation.
* **Verification & Acceptance:** Manual code review, local/instrumented testing, and final commit/merge decisions.

---

## 3. Development-Time AI Usage Log

Entries are recorded chronologically. Each entry details **(a)** the AI tool used, **(b)** the specific prompt or query, and **(c)** how the output was utilized, tested, and modified in the final implementation.

---

### AI-2026-11-18-01 — Documentation formatting, PR #4 review, and Room data-layer refactoring
* **Date:** 2026-11-18 | **Author:** BudiBytes team | **Commit:** `3173939`
* **Tool:** DeepSeek Harness (`dsh`), `deepseek-flash` (web interface)
* **Specific Prompt(s):**
  1. *"Review PR #4 against the attached module specification, summarize the Room database stack used, and help format the Word specification into clean Markdown."*
  2. *"We are using Java 11 and real login. Does `app/src/main/java/com/um/rainguard/data` overlap with `database/`? Suggest a clean way to separate model classes from Room DAOs."*
* **How Output Was Utilized, Tested & Modified:** Used the Markdown conversion as a base for `MS-01` and `DB-01`, then manually corrected wording to enforce Java 11 and real-login requirements. Adopted the suggested package split (moving models to `data/` and keeping DAOs in `database/`), but manually updated Activity bindings and rejected an `INSERT OR REPLACE` suggestion after reproducing SQLite cascade-deletion loss. Verified via Gradle compile, APK build, character-by-character doc comparison, and unchanged Room schema hash (`2495d47b88651f48784e1474dcf1579b`). Not run on a device in this commit.

---

### AI-2026-11-18-02 — Root README development guide refinement
* **Date:** 2026-11-18 | **Author:** BudiBytes team | **Commit:** `docs: explain how to use docs/ while developing`
* **Tool:** DeepSeek Harness (`dsh`), `deepseek-flash` (web interface)
* **Specific Prompt(s):**
  1. *"Help refine the root README structure and wording so teammates know how to navigate `docs/` during development."*
* **How Output Was Utilized, Tested & Modified:** Used the suggested section outline for `README.md`. Manually edited credentials, paths, and tone for the team, and corrected an inaccurate count in `docs/database-layer.md` (10 Activities + 2 shared files rather than 12 Activities). Verified relative links and Markdown tables via script and docs lint; no source code changed.

---

### AI-2026-11-19-01 — CI workflow debugging and API-27 theme inheritance fix
* **Date:** 2026-11-19 | **Author:** BudiBytes team | **Commit:** `fix: unblock the CI gate and restore API-27 theme inheritance`
* **Tool:** DeepSeek Harness (`dsh`), `deepseek-flash` (web interface)
* **Specific Prompt(s):**
  1. *"Explain why our GitHub Actions Android CI job is failing on SDK setup and theme resources, and suggest the minimal fix for API-27 theme inheritance."*
* **How Output Was Utilized, Tested & Modified:** Used the diagnostic explanation to update `setup-android@v4` and `platforms;android-37.0` in the workflow file, and restored `AppTheme.Base` inheritance in `values-v27`. Manually reviewed and adjusted CSV quoting in QA docs; declined a suggestion to migrate the whole app to Material3 to avoid regressions. Verified via GitHub Actions run `44547494014` (green in 3m19s: lint, JVM tests, debug APK). Theme change not yet verified on an API-27/37 emulator.

---

### AI-2026-11-20-01 — Relocate `VerificationModuleTest` and fix enum mismatch
* **Date:** 2026-11-20 | **Author:** BudiBytes team | **Commit:** `fix(test): relocate VerificationModuleTest to androidTest and fix enum reference`
* **Tool:** Gemini in Android Studio, `Gemini 2.5 Pro`
* **Specific Prompt(s):**
  1. *"Explain the compilation errors in `VerificationModuleTest.java` when building the debug APK."*
* **How Output Was Utilized, Tested & Modified:** Followed the debugging advice to move the instrumented test from `src/main` to `src/androidTest` and updated the outdated enum reference from `ReportCategory.CLOGGED` to `CLOGGED_DRAIN`. Verified by compiling and running the instrumented test suite on emulator `Pixel_9` (all passed).

---

### AI-2026-12-06-00 — Module 5 alert architecture and skeleton (No AI used)
* **Date:** 2026-12-06 | **Author:** `leejiancheng41-create` | **Commit:** `feat(alert) : implementation of the functions`
* **Tool:** None (human-authored)
* **Specific Prompt(s):** None.
* **How Output Was Utilized, Tested & Modified:** Entirely human-authored. Designed the six-class Module 5 package layout, dependency-injection constructors, `Result<T>` error wrapper, configuration enums, and method stubs. Verified compilation as part of the Module 5 build.

---

### AI-2026-12-06-01 — Room `@Upsert` syntax and unexpired alert DAO queries
* **Date:** 2026-12-06 | **Author:** `leejiancheng41-create` | **Commit:** `feat(alerts): add unexpired alert DAO queries and demo alert seed`
* **Tool:** DeepSeek Harness (`dsh`), `gemini-4-neon` (web interface)
* **Specific Prompt(s):**
  1. *"Compare `@Insert(onConflict = REPLACE)` vs `@Upsert` in Room for our `AlertDao`, and review our SQL query for fetching active unexpired alerts by timestamp."*
* **How Output Was Utilized, Tested & Modified:** Adopted the `@Upsert` recommendation to avoid unintended row replacement side effects and refined the `WHERE isActive = 1 AND expiresAt > :now` SQL syntax for `observeActiveUnexpired(long)` and `getActiveUnexpired(long)`. Manually wrote the three campus demo seeds and updated `DB-01`. Verified via `:app:compileDebugJavaWithJavac` and `:app:lintDebug` (JDK 25).

---

### AI-2026-12-06-02 — Refine `MediatorLiveData` and pure-Java alert filtering helpers
* **Date:** 2026-12-06 | **Author:** `leejiancheng41-create` | **Commit:** `feat(alerts): implement active alert filtering and alert details lookup`
* **Tool:** DeepSeek Harness (`dsh`), `gemini-4-neon` (web interface)
* **Specific Prompt(s):**
  1. *"How can we structure `MediatorLiveData` over `AlertDao.observeActiveUnexpired` so the zone and preference filtering logic stays testable on a plain JVM?"*
* **How Output Was Utilized, Tested & Modified:** Used the suggested separation pattern to extract pure-Java helpers (`isAlertExpired`, `matchesSubscribedZones`) inside the existing `AlertsRepository` stubs while keeping `MediatorLiveData` as a thin wrapper. Manually defined whole-campus empty-zone semantics and emergency-push override rules. Verified via `:app:compileDebugJavaWithJavac` and `:app:lintDebug`.

---

### AI-2026-12-06-03 — Review admin alert validation edge cases
* **Date:** 2026-12-06 | **Author:** `leejiancheng41-create` | **Commit:** `feat(alerts): implement admin alert creation and deactivation`
* **Tool:** DeepSeek Harness (`dsh`), `gemini-4-neon` (web interface)
* **Specific Prompt(s):**
  1. *"Review our validation checks for `createAlert` and `deactivateAlert` (admin role, non-empty title/message, future expiry, `CampusZones.ALL`) for any missed edge cases."*
* **How Output Was Utilized, Tested & Modified:** Incorporated suggested null/blank-string guards and boundary checks on `expiresAt <= now` into our existing stubs, while keeping our custom `Result<T>` error mapping and `UserRole` enforcement unchanged. Verified via `:app:compileDebugJavaWithJavac` and `:app:lintDebug`.

---

### AI-2026-12-06-04 — Refine alert preference persistence and risk overview mapping
* **Date:** 2026-12-06 | **Author:** `leejiancheng41-create` | **Commit:** `feat(alerts): implement notification preferences and sample risk overview`
* **Tool:** DeepSeek Harness (`dsh`), `gemini-4-neon` (web interface)
* **Specific Prompt(s):**
  1. *"Suggest a clean way to serialize subscribed campus zones in `SharedPreferences` without external JSON libraries, and review our `getRiskOverview` data mapping."*
* **How Output Was Utilized, Tested & Modified:** Used a `StringSet` defensive-copy snippet for `getPreferences`/`savePreferences` to avoid the Android `SharedPreferences.getStringSet()` mutation pitfall. Manually authored the campus hotspot risk items and updated `DB-01`. Verified via `:app:compileDebugJavaWithJavac` and `:app:lintDebug`.

---

### AI-2026-12-07-01 — Android 13 `POST_NOTIFICATIONS` permission guard and channel boilerplate
* **Date:** 2026-12-07 | **Author:** `leejiancheng41-create` | **Commit:** `feat(alerts): implement emergency push notifications and AlertsViewModel wiring`
* **Tool:** DeepSeek Harness (`dsh`), `gemini-4-neon` (web interface)
* **Specific Prompt(s):**
  1. *"Summarize the required manifest permission and API 33+ runtime guard for Android notification channels in Java, and check our `AlertsViewModel` executor wiring for leaks."*
* **How Output Was Utilized, Tested & Modified:** Adapted the API 33 `POST_NOTIFICATIONS` permission-check boilerplate and channel registration into our notification helper. Manually wired `AlertsViewModel` onto the app's existing background `ExecutorService` and `LiveData` and enforced the emergency-only trigger policy (`shouldTriggerPush`). Verified via `:app:compileDebugJavaWithJavac` and `:app:lintDebug`; device notification delivery tracked for QA.

---

### AI-2026-12-07-02 — Refine Module 5 XML layouts and UI helper formatting
* **Date:** 2026-12-07 | **Author:** `leejiancheng41-create` | **Commit:** `feat(alerts): wire Module 5 UI for alerts, admin actions, preferences, and risk overview`
* **Tool:** DeepSeek Harness (`dsh`), `gemini-4-neon` (web interface)
* **Specific Prompt(s):**
  1. *"Help clean up the XML constraints and spacing for our alert card, create-alert dialog, and hotspot card layouts so they match our existing Material card style."*
* **How Output Was Utilized, Tested & Modified:** Applied the suggested XML layout refinements to the card and dialog layouts. Manually implemented all Activity wiring (`NotificationsActivity`, `RiskOverviewActivity`, `BaseActivity`, `UIUtils`), role-based button visibility, and `UI-01` documentation updates. Verified via `:app:compileDebugJavaWithJavac` and `:app:lintDebug`.

---

### AI-2026-12-07-03 — Module 5 JVM unit test scaffolding
* **Date:** 2026-12-07 | **Author:** `leejiancheng41-create` | **Commit:** `test(alerts): add Module 5 unit tests and sync engineering docs`
* **Tool:** DeepSeek Harness (`dsh`), `gemini-4-neon` (web interface)
* **Specific Prompt(s):**
  1. *"Suggest JUnit 4 test-case templates for expiry boundaries, zone matching, and admin validation in `AlertsRepository`."*
* **How Output Was Utilized, Tested & Modified:** Used the JUnit 4 setup scaffolding to write 10 JVM unit tests, manually adjusting assertions and fixture timestamps to match `MS-01` acceptance criteria. Updated `DB-01` §9.3 open findings. Verified via `:app:compileDebugJavaWithJavac` and `:app:lintDebug`.

---

### AI-2026-12-21-01 — Brainstorm Module 2 public-projection filter and validation checklist
* **Date:** 2026-12-21 | **Author:** `ZIXIANG2025` | **Commit:** `feat: implement campus hazard map and automate validation`
* **Tool:** OpenAI Codex desktop, `GPT-6` (desktop app)
* **Specific Prompt(s):**
  1. *"Given our Section 5 validation requirements, brainstorm edge cases for filtering private fields out of the public campus map projection and suggest a structured automated test checklist."*
* **How Output Was Utilized, Tested & Modified:** Used the edge-case checklist to ensure reporter identities, raw free-text notes, and photos were stripped from public map models. Manually implemented the offline campus map, pin selection, filters, and "Report here" location handoff, then adapted the test checklist into 8 JVM checks and 24 Android instrumented checks recorded in `qa-devops-deliverables/validation.md`. Verified via Gradle build, lint, and two full emulator runs (synthetic test data only).

---

### AI-2026-12-21-02 — Diagnose PR #10 merge-conflict syntax errors
* **Date:** 2026-12-21 | **Author:** `leejiancheng41-create` | **Commit:** `8e58c56`
* **Tool:** DeepSeek Harness (`dsh`), `gemini-4-neon` (web interface)
* **Specific Prompt(s):**
  1. *"PR #10 has a merge conflict in `RiskOverviewActivity.java` and `database-layer.md`. Explain the broken method signature and duplicated lines so I can clean them up safely."*
* **How Output Was Utilized, Tested & Modified:** Used the diff explanation to manually remove a stray unclosed `renderRisks` signature, restore the null guard, prune unused imports, and deduplicate `DB-01`. Verified via `:app:lintDebug`, `:app:testDebugUnitTest` (18/18), android-test compilation, and `:app:assembleDebug`.

---

### AI-2026-12-21-03 — Brainstorm Module 3 triage interface, PII redaction, and timeout pattern
* **Date:** 2026-12-21 | **Author:** `HinataTsuji` | **Commit:** `feat(aitriage): implement AI-assisted report triage`
* **Tool:** GitHub Copilot, `GPT-5.2` (VS Code Copilot Chat)
* **Specific Prompt(s):**
  1. *"Compare our `docs/` spec for Module 3 (`aitriage`) with the existing Java codebase, identify schema mismatches, and suggest a clean provider-interface and timeout-fallback pattern."*
* **How Output Was Utilized, Tested & Modified:** Adopted the suggested `AiTriageClient` interface abstraction and regex patterns for redacting emails/phone numbers from outbound text. Manually designed and implemented the allowlisted payload builder, background timeout handling, unavailable-provider fallback, Room DAO/repository wiring, role-filtered UI briefs, and four focused JVM tests. Verified via `:app:compileDebugJavaWithJavac`, `:app:testDebugUnitTest`, and `git diff --check`.

---

### AI-2026-12-21-04 — Refine Report Details contrast and timeline filtering logic
* **Date:** 2026-12-21 | **Author:** `HinataTsuji` | **Commit:** `fix(aitriage): polish report details visibility and contrast`
* **Tool:** GitHub Copilot, `GPT-5.2` (VS Code Copilot Chat)
* **Specific Prompt(s):**
  1. *"Suggest WCAG-friendly colour tokens for our Admin AI review card and review our filter condition for hiding internal `OVERRIDE_AI` audit entries from Campus Users."*
* **How Output Was Utilized, Tested & Modified:** Applied the suggested high-contrast colour tokens to the admin review card XML, removed the duplicate safety-advice row on the admin view, and verified our non-admin `OVERRIDE_AI` filter predicate without altering any enum or model contracts. Updated `UI-01`. Verified via `:app:compileDebugJavaWithJavac` and `git diff --check`.

---

### AI-2026-12-21-05 — Review Room transaction for moderator severity override
* **Date:** 2026-12-21 | **Author:** `HinataTsuji` | **Commit:** `fix(aitriage): sync effective severity after override`
* **Tool:** GitHub Copilot, `GPT-5.2` (VS Code Copilot Chat)
* **Specific Prompt(s):**
  1. *"Review our Room DAO `updateSeverity` query inside `recordModeratorOverride` to confirm it updates `reports.severity` atomically while preserving existing audit and privacy rules."*
* **How Output Was Utilized, Tested & Modified:** Confirmed the `@Query` parameter binding and transaction placement inside `recordModeratorOverride`, keeping our existing role checks, mandatory reason checks, and `OVERRIDE_AI` logging intact. Updated `DB-01` and `MS-01` notes. Verified via `:app:compileDebugJavaWithJavac` (including Room query verification) and `git diff --check`.

---

### AI-2026-12-21-06 — Brainstorm rule-based keyword heuristics for offline `DemoAiTriageClient`
* **Date:** 2026-12-21 | **Author:** `HinataTsuji` | **Commit:** `feat(aitriage): add rule-based DemoAiTriageClient with offline fallback`
* **Tool:** Gemini in Android Studio, `Gemini 2.5 Pro`
* **Specific Prompt(s):**
  1. *"Suggest a clean keyword-scoring structure for a local rule-based `DemoAiTriageClient` that maps campus storm descriptions to category, severity, and safety advice while keeping offline fallback intact."*
* **How Output Was Utilized, Tested & Modified:** Used the keyword-scoring structure as a starting point, then manually tailored all UM-specific hazard keywords, confidence thresholds, safety advice copy, and offline connectivity checks inside `DemoAiTriageClient`. Added unit tests covering both rule generation and fallback paths. Verified via `:app:compileDebugJavaWithJavac` and `:app:testDebugUnitTest` (7/7).

---

### AI-2026-12-21-07 — Explain Module 3 routing and diagnose `MissingPermission` lint errors on PR #14
* **Date:** 2026-12-21 | **Author:** `leejiancheng41-create` | **Commit:** `fix(aitriage): merge main into PR #14, resolve conflicts, and fix lint permission`
* **Tool:** DeepSeek Harness (`dsh`), `gemini-4-neon` (web interface)
* **Specific Prompt(s):**
  1. *"Summarize how PR #14 routes Module 3 triage calls and explain why `:app:lintDebug` is raising `MissingPermission` on the network check."*
* **How Output Was Utilized, Tested & Modified:** Used the summary to review teammate HinataTsuji's PR #14 architecture and added the missing `ACCESS_NETWORK_STATE` permission declaration flagged by lint. Manually resolved merge conflicts across the repository and tests. Verified via `:app:lintDebug`, `:app:testDebugUnitTest` (24/24), android-test compilation, and `:app:assembleDebug`.

---

### AI-2026-12-21-08 — Audit unmerged Module 1 branch against `main` documentation
* **Date:** 2026-12-21 | **Author:** `leejiancheng41-create` | **Commit:** `feat(hazardreporting): merge main into feature/module-1-hazardreporting and resolve regressions AI-2026-12-21-08`
* **Tool:** Google Antigravity IDE assistant
* **Specific Prompt(s):**
  1. *"Inspect `origin/feature/module-1-hazardreporting` against `main` and list any duplicate utility classes, doc mismatches, or potential regressions with Modules 2 and 3. Do not edit files."*
* **How Output Was Utilized, Tested & Modified:** Used the read-only audit report to plan the merge order. Manually consolidated duplicate `utils/Result` onto `data.model.Result`, reconciled repository and Activity conflicts while preserving Module 2 privacy projections and Module 3 triage/advice views, and updated `DB-01`/`UI-01`/`LC-01`. Verified via conflict-marker scan, `:app:lintDebug`, `:app:testDebugUnitTest`, android-test compilation, and `:app:assembleDebug`.

---

### AI-2026-12-22-01 — Review Room 1-to-2 migration and category-override precedence
* **Date:** 2026-12-22 | **Author:** `leejiancheng41-create` | **Commit:** `fix(aitriage): correct category precedence and add moderator category overrides`
* **Tool:** GitHub Copilot, `GPT-5.2` (VS Code Copilot Chat)
* **Specific Prompt(s):**
  1. *"Review our Room `Migration(1, 2)` SQL for adding `overrideCategory` to `ai_triage_results` and check our category-precedence helper for issues M3-1, M3-2, and M3-6."*
* **How Output Was Utilized, Tested & Modified:** Verified the `ALTER TABLE` migration syntax and null-safe precedence order (moderator override > AI suggestion, kept distinct from user-reported category). Manually added the `INTERNET` permission, moderator category spinner UI, and persistence wiring. Verified via `:app:testDebugUnitTest` and re-evaluation against 12 synthetic AI cases (category 12/12, severity 6/12).

---

### AI-2026-12-22-02 — Refine `DUPLICATE` status enum and admin confirmation dialog
* **Date:** 2026-12-22 | **Author:** `leejiancheng41-create` | **Commit:** `feat(verification): add DUPLICATE status and admin Mark as Duplicate workflow`
* **Tool:** Gemini in Android Studio, `Gemini 2.5 Pro`
* **Specific Prompt(s):**
  1. *"Check all `switch` statements on `ReportStatus` that need updating if we add a `DUPLICATE` status, and suggest a reusable note-required dialog pattern matching our existing Reject flow."*
* **How Output Was Utilized, Tested & Modified:** Used the switch-case checklist to ensure `DUPLICATE` reports are excluded from public map projections. Manually added `ReportStatus.DUPLICATE`, `MARK_DUPLICATE` audit logging, the repository method, and the admin button/dialog in `ReportDetailsActivity.java`. Verified via Gradle compile and build.

---

### AI-2026-12-22-03 — Refine in-memory `Comparator` logic for `MyReportsActivity` sorting
* **Date:** 2026-12-22 | **Author:** `leejiancheng41-create` | **Commit:** `feat(reports): add Sort dropdown to MyReportsActivity and AllReportsActivity`
* **Tool:** Gemini in Android Studio, `Gemini 2.5 Pro`
* **Specific Prompt(s):**
  1. *"Suggest a clean Java 11 `Comparator` snippet for sorting reports in memory by Newest, Oldest, Category, Location, and Status without breaking null safety."*
* **How Output Was Utilized, Tested & Modified:** Adapted the null-safe `Comparator.comparing` snippet inside `updateTableResults()` while manually adding the Sort spinner UI and confirming all existing filter controls remained unaffected across `MyReportsActivity` and `AllReportsActivity`. Verified via `./gradlew testDebugUnitTest` and build.

---

### AI-2026-12-22-04 — Test scaffolding for `VerificationModuleTest` U-2/U-3 rules
* **Date:** 2026-12-22 | **Author:** `leejiancheng41-create` | **Commit:** `test(verification): extend VerificationModuleTest with ReportRepository workflows and U-2/U-3 rules`
* **Tool:** Gemini in Android Studio, `Gemini 2.5 Pro`
* **Specific Prompt(s):**
  1. *"Suggest test-case outlines for `VerificationModuleTest` covering verify, reject (non-empty remarks), assign (verified-only), and resolve transitions."*
* **How Output Was Utilized, Tested & Modified:** Used the test outlines to implement instrumented workflow tests and manually added the non-empty reject-remarks and verified-status assignment guards in `ReportRepository`. Verified via `./gradlew testDebugUnitTest` and build.

---

### AI-2026-12-22-05 — Flexible date-parsing helper (`yyyy-MM-dd` and `dd/MM/yyyy`)
* **Date:** 2026-12-22 | **Author:** `leejiancheng41-create` | **Commit:** `feat(reports): update date filter hint and support flexible date formats (yyyy-MM-dd and dd/MM/yyyy)`
* **Tool:** Gemini in Android Studio, `Gemini 2.5 Pro`
* **Specific Prompt(s):**
  1. *"Give a concise Java helper to normalize user date input accepting both `yyyy-MM-dd` and `dd/MM/yyyy` into a canonical `yyyy-MM-dd` string."*
* **How Output Was Utilized, Tested & Modified:** Integrated the normalization helper into `visibleReports` after adding lenient-parsing guards (`setLenient(false)`), and manually updated the input hints in both layout XML files. Verified via `./gradlew testDebugUnitTest` and build.

---

### AI-2026-12-22-06 — Session persistence, navigation sizing, and Google Maps fallback references
* **Date:** 2026-12-22 | **Author:** `leejiancheng41-create` | **Commit:** `5d4a880`, `24525aa`, `4530949`, `b303e18`, `0e44bdd`
* **Tool:** Google Antigravity IDE assistant (`Claude Opus`)
* **Specific Prompt(s):**
  1. *"Suggest best practices for storing a non-sensitive login session in `SharedPreferences` without saving raw passwords, and explain how to conditionally fall back from Google Maps SDK to a custom canvas view when `MAPS_API_KEY` is blank."*
* **How Output Was Utilized, Tested & Modified:** Followed the non-password session token pattern and conditional Maps-key check. Manually implemented auto-login routing to Home, enlarged bottom-navigation text dimensions, simplified UI copy across screens, and wired the offline sketch-map fallback so secrets are never committed. Verified via `:app:lintDebug`, `:app:testDebugUnitTest` (`CampusMapTest` 9/9), `:app:assembleDebug`, and `:app:assembleDebugAndroidTest`. Live Maps tiles not tested on device without a local key.

---

### AI-2026-12-22-07 — Debugging map pin geocoding, RBAC checks, and sign-out back-stack leak (N6)
* **Date:** 2026-12-22 | **Author:** `leejiancheng41-create` | **Commit:** `741392a`, `ef566ed`, `17a62e5`, `9d94826`, `97aad59`, `9de0b17`
* **Tool:** Google Antigravity IDE assistant (`Claude Opus`)
* **Specific Prompt(s):**
  1. *"After device testing we found four issues: (1) map pin reverse-geocoding returns wrong campus names, (2) anyone can pick Admin on login, (3) moderation methods lack caller-role guards, and (4) pressing Back after sign-out reopens the map (N6). Suggest clean Android/Java patterns to fix each."*
* **How Output Was Utilized, Tested & Modified:** Used the `FLAG_ACTIVITY_CLEAR_TASK | FLAG_ACTIVITY_NEW_TASK` + `onResume` session-guard advice to fix N6, and adapted a nearest-landmark distance check for pin naming. Manually implemented the admin email allow-list, separate admin credential check, pure-Java caller-role guards, and `SignOutPrivacyTest`. Verified via `lintDebug`, `testDebugUnitTest` (37/37), and `Pixel_10a` API 37 device tests (`SignOutPrivacyTest` 2/2; full suite 26/27 with one pre-existing `CampusFlowTest` failure).

---

### AI-2026-12-22-08 — Explain PR #23 merge conflicts and sync documentation
* **Date:** 2026-12-22 | **Author:** `leejiancheng41-create` | **Commit:** `docs: update README sign-in guide and append AI usage log entries AI-2026-12-22-08`
* **Tool:** Google Antigravity IDE assistant (`Gemini 2.5 Pro`)
* **Specific Prompt(s):**
  1. *"Summarize the conflicting hunks between PR #23 and `origin/main` in repository and moderation test helpers, and help polish the updated README sign-in guide."*
* **How Output Was Utilized, Tested & Modified:** Reviewed the conflict breakdown and manually resolved the repository, moderation, and test-helper files to preserve both branches' fixes. Refined the README sign-in wording. Verified via conflict-marker scan, `lintDebug`, `testDebugUnitTest` (39/39), APK builds, and `gh pr view 23` (`MERGEABLE`).

---

### AI-2026-12-22-09 — Review moderation state-transition table (U-3)
* **Date:** 2026-12-22 | **Author:** Xuan Pei (`xuanpeichu-2025`) | **Commit:** `fix(moderation): allow each action from one status only (AI-2026-12-22-09)`
* **Tool:** Anthropic Claude, `Claude Opus 5.6` (chat)
* **Specific Prompt(s):**
  1. *"Review our U-3 status-transition table against `MS-01` (verify/reject/mark-duplicate only from `PENDING_MODERATOR`; progress updates only from `IN_PROGRESS`) and suggest unit tests to catch invalid transitions."*
* **How Output Was Utilized, Tested & Modified:** Confirmed the single-source-status preconditions and implemented the transition guards in `ModerationRules`. Adapted five suggested negative-path unit tests into `ModerationRulesTest`. Verified on JVM (`ModerationRulesTest` 13/13 passed; confirmed 2/13 failed on the pre-fix code) before merging PR #25.

---

### AI-2026-12-22-10 *(formerly duplicate `-02`)* — Gemini REST API payload & `BuildConfig` key-loading reference
* **Date:** 2026-12-22 | **Author:** `leejiancheng41-create` | **Commit:** `feat(aitriage): add Gemini provider and BuildConfig key fallback`
* **Tool:** GitHub Copilot, `GPT-5.2` (VS Code Copilot Chat)
* **Specific Prompt(s):**
  1. *"Show how to read an optional API key from `local.properties` into Gradle `BuildConfig` safely with an empty fallback, and outline the JSON request/response schema for the Gemini REST endpoint."*
* **How Output Was Utilized, Tested & Modified:** Used the `local.properties` Gradle snippet and Gemini JSON schema reference to implement the REST client, input sanitization, response parsing, and automatic fallback to `DemoAiTriageClient` when no key is configured. Verified via `:app:testDebugUnitTest` (all existing unit tests passed); live API inference deferred until local key testing.

---

### AI-2026-12-22-12 — Brainstorm Room-first Firebase Realtime Database mirror & security rules
* **Date:** 2026-12-22 | **Author:** Xuan Pei (`xuanpeichu-2025`) | **Commit:** `feat(cloud): sync reports, triage, history and alerts through Firebase`
* **Tool:** Anthropic Claude, `Claude Opus 5.6` (chat)
* **Specific Prompt(s):**
  1. *"Brainstorm an optional cloud-mirror pattern using Firebase Realtime Database REST where local Room remains authoritative without changing the Room schema, and explain Firebase security-rule syntax for restricting write paths."*
* **How Output Was Utilized, Tested & Modified:** Adopted the timestamp-based compare/merge concept and Firebase security-rule syntax reference. Manually designed and implemented the cloud-sync engine, Room adapter (zero schema changes), screen-visible sync hook, and privacy-safe field filtering. Verified via 14 JVM tests, a two-phone local fake-server sync simulation, and an offline rule checker before approving PR #26. Live Firebase device testing tracked as a follow-up.

---

### AI-2026-12-22-13 — Firebase Auth, Google Sign-In, and password-hashing references on `feature/login`
* **Date:** 2026-12-22 | **Author:** `leejiancheng41-create` | **Commit:** `feat(auth): add persistent registration, email sign-in, and Google Sign-In`
* **Tool:** Google Antigravity IDE assistant (`Gemini 2.5 Pro`)
* **Specific Prompt(s):**
  1. *"Summarize how to combine Firebase Email/Password and Google Sign-In with a local fallback store in Android Java, and provide a salted PBKDF2/SHA-256 hashing reference for local fallback credentials."*
* **How Output Was Utilized, Tested & Modified:** Used the credential-hashing reference and Google Sign-In dependency setup as building blocks. Manually designed and implemented the dual-provider auth flow, Campus/Admin registration rules, admin access-code validation (`UM-ADMIN-2026`), open email-domain policy, Settings wiring, and auth unit tests. Verified via `lintDebug`, `testDebugUnitTest` (74/74), and APK builds (pre-existing `ExtraQA` mismatch noted separately).

---

### AI-2026-12-22-14 — Review `origin/main` merge diffs into `feature/login`
* **Date:** 2026-12-22 | **Author:** `leejiancheng41-create` | **Commit:** `chore(auth): merge origin/main into feature/login`
* **Tool:** Google Antigravity IDE assistant (`Gemini 2.5 Pro`)
* **Specific Prompt(s):**
  1. *"Explain the differences in `MainActivity.java` and `BaseActivity.java` between `origin/main` (`cc03a0e`) and `feature/login` (`5e8e232`) so I can resolve conflicts while keeping the latest `main` navigation behaviour."*
* **How Output Was Utilized, Tested & Modified:** Used the diff explanation to manually reconcile `MainActivity`, `BaseActivity`, and `README.md` under our "prefer latest `main`" policy. Verified via conflict scan, `lintDebug`, `testDebugUnitTest` (92/92), APK builds, and extended-QA compilation.

---

### AI-2026-12-22-15 — Refine rolling report-age filter and boundary test cases
* **Date:** 2026-12-22 | **Author:** `ZIXIANG2025` | **Commit:** `Filter campus hazards by report age and record map and QA regression evidence`
* **Tool:** OpenAI Codex desktop, `GPT-6` (desktop app)
* **Specific Prompt(s):**
  1. *"Suggest boundary test cases (exact cutoff, screen rotation, resume refresh) for a rolling time-window filter (`CampusMap.Window`) on public campus hazards."*
* **How Output Was Utilized, Tested & Modified:** Implemented `CampusMap.Window`, the `filter(..., Window, now)` overload, recency spinner UI, and `onResume()` refresh manually, then used the suggested boundary cases to verify screen recreation and cutoff accuracy without exposing photos or free text. Results logged in `qa-devops-deliverables/all-modules/logs/map-recency.csv` and `evidence.md`.

---

### AI-2026-12-23-01 — Refine coordinate-handoff fix and KK8 regression assertion
* **Date:** 2026-12-23 | **Author:** `ZIXIANG2025` | **Commit:** `Preserve campus map coordinates when reporting at an existing hazard`
* **Tool:** OpenAI Codex desktop, `GPT-6` (desktop app)
* **Specific Prompt(s):**
  1. *"We found a coordinate mismatch when tapping 'Report here' on an existing marker (e.g., KK8). Review how `PublicHazards` passes marker coordinates to the submission form and suggest a regression assertion."*
* **How Output Was Utilized, Tested & Modified:** Enforced rendered marker coordinates as the single source of truth in `PublicHazards` and updated named-site/selected-coordinate handoff logic. Added the KK8 regression assertion to `CampusFlowTest`. Verified via 92 JVM tests, 37 emulator tests, and manual KK8 verification (coordinates matched before and after approval under one marker) prior to merging PR #35.

---

### AI-2026-12-23-02 — Check Room test-executor syntax for observer-teardown race condition
* **Date:** 2026-12-23 | **Author:** `ZIXIANG2025` | **Commit:** `Stabilize verification and reporting tests before Room teardown`
* **Tool:** OpenAI Codex desktop, `GPT-6` (desktop app)
* **Specific Prompt(s):**
  1. *"We diagnosed flaky Room teardown failures caused by active `LiveData` observers and async test writes. Suggest the cleanest way to inject a direct test executor without changing our production `ExecutorService`."*
* **How Output Was Utilized, Tested & Modified:** Used the dependency-injection suggestion to add a package-private test-executor hook while keeping the production background executor untouched. Manually implemented `detachReportObserver()`, removed arbitrary `Thread.sleep` calls, and fixed UI-thread vote handling in tests. Verified via 92 JVM tests, 10 consecutive passes of both test classes, and the full 37-test emulator suite before merging PR #36.

---

### AI-2026-12-23-03 — Refine negation regexes for complete-obstruction triage rules
* **Date:** 2026-12-23 | **Author:** `ZIXIANG2025` | **Commit:** `Flag conflicting campus sites and escalate complete obstructions in demo triage`
* **Tool:** OpenAI Codex desktop, `GPT-6` (desktop app)
* **Specific Prompt(s):**
  1. *"Suggest Java regex patterns that match complete-blockage descriptions while ignoring negated phrases (e.g., 'not blocked'), plus test cases for conflicting campus landmark mentions."*
* **How Output Was Utilized, Tested & Modified:** Refined the negation-aware regex patterns and manually implemented the complete-obstruction severity escalation and landmark-conflict confirmation prompt in `DemoAiTriageClient`. Added regression tests and verified via 98 JVM tests, 37 emulator tests, and manual demo case `RG-E212` (correctly flagged High severity and KK8 vs. Main Library conflict).

---

### AI-2026-12-23-04 — Verify Gemini 3.6 Flash header auth and multipart JSON parsing
* **Date:** 2026-12-23 | **Author:** `ZIXIANG2025` | **Commit:** `Migrate triage to Gemini 3.6 Flash and test the REST client offline`
* **Tool:** OpenAI Codex desktop, `GPT-6` (desktop app)
* **Specific Prompt(s):**
  1. *"Summarize the HTTP header authentication format and multipart/thought-block JSON response structure for `gemini-3.6-flash`, and suggest offline mock-response test cases."*
* **How Output Was Utilized, Tested & Modified:** Updated the model constant, switched from query-param to header auth, removed the unsupported temperature parameter, and implemented multipart/`thought` JSON parsing. Wrote four offline client tests using the suggested mock structures. Verified via 98 JVM and 41 emulator tests (live inference remains unverified without a local key).

---

### AI-2026-12-23-05 — Refine landmark filter and singular/plural wording in triage output
* **Date:** 2026-12-23 | **Author:** Xuan Pei (`xuanpeichu-2025`) | **Commit:** `fix: location warnings, blocked access advice and report count`
* **Tool:** Google Antigravity IDE assistant (`Claude Opus`)
* **Specific Prompt(s):**
  1. *"Our manual QA caught three regressions: person names triggering location warnings, locked-gate reports missing access-check advice, and '1 reports' pluralisation. Suggest minimal fixes and unit test cases."*
* **How Output Was Utilized, Tested & Modified:** Applied the people-vs-place exclusion list, added blocked-access routing advice, and fixed singular/plural report-count formatting. Wrote six regression tests in `TriageWordingTest` and verified they pass in the JVM suite.

---

### AI-2026-12-23-06 — Structure OpenStreetMap UM building coordinates into campus zones
* **Date:** 2026-12-23 | **Author:** Xuan Pei (`xuanpeichu-2025`) | **Commit:** `Add UM faculties, colleges and buildings to the report locations`
* **Tool:** Google Antigravity IDE assistant (`Claude Opus`)
* **Specific Prompt(s):**
  1. *"Help format this OpenStreetMap list of Universiti Malaya faculties, residential colleges, and buildings into Java `CampusPlace` constants and suggest validation tests for duplicate names and zone bounds."*
* **How Output Was Utilized, Tested & Modified:** Used the formatted constant entries after manually verifying each UM building's name and assigned campus zone, then integrated the expanded list into map lookups and location pickers. Added uniqueness, zone, bounds, and marker tests. Verified via `CampusPlacesTest`, `CampusMapTest`, and test APK compilation.

---

### AI-2026-12-23-07 — Check `thinkingLevel` JSON parameter for `gemini-3.5-flash-lite`
* **Date:** 2026-12-23 | **Author:** Lee Jian Cheng (`leejiancheng41-create`) | **Commit:** `fix(ai): changes the gemini model so that the response will be faster`
* **Tool:** Google Antigravity IDE assistant (`Gemini 2.5 Pro`)
* **Specific Prompt(s):**
  1. *"Confirm the exact JSON field name for setting minimal thinking budget (`thinkingLevel: \"MINIMAL\"`) when switching from `gemini-3.6-flash` to `gemini-3.5-flash-lite` without changing our response schema."*
* **How Output Was Utilized, Tested & Modified:** Updated the model constant and request-body parameter to `gemini-3.5-flash-lite` with `thinkingLevel: "MINIMAL"` to reduce triage latency, and updated `GeminiRequestTest` accordingly. Verified via the JVM test suite (real latency benchmarking tracked for live-key QA).

---

### AI-2026-12-23-08 — Brainstorm bitmap resizing and payload limits for Firebase photo sync
* **Date:** 2026-12-23 | **Author:** Xuan Pei (`xuanpeichu-2025`) | **Commit:** `Share report photos between phones`
* **Tool:** Anthropic Claude, `Claude Opus 5.6` (chat)
* **Specific Prompt(s):**
  1. *"Suggest a memory-safe Android `Bitmap` downscaling snippet (max 1024 px) and Firebase security-rule size guard for syncing report and completion photos across devices."*
* **How Output Was Utilized, Tested & Modified:** Adapted the `inSampleSize`/1024-pixel downscaling snippet to prevent `OutOfMemoryError` and added the byte-size guard to our Firebase rules. Manually wired cloud photo read/write support into the existing sync mirror, updated `ReportDetailsActivity` to render shared photos, documented privacy warnings, and wrote `PhotoSyncTest`. Verified via `PhotoSyncTest` and the full JVM suite; two-phone live Firebase testing tracked as a follow-up.