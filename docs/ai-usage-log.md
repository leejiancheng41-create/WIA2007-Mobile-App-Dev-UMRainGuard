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

### AI-2026-12-21-01 — Brainstorm Module 2 public-projection filter and validation checklist
* **Date:** 2026-12-21 | **Author:** `ZIXIANG2025` | **Commit:** `feat: implement campus hazard map and automate validation`
* **Tool:** OpenAI Codex desktop, `GPT-6` (desktop app)
* **Specific Prompt(s):**
  1. *"Given our Section 5 validation requirements, brainstorm edge cases for filtering private fields out of the public campus map projection and suggest a structured automated test checklist."*
* **How Output Was Utilized, Tested & Modified:** Used the edge-case checklist to ensure reporter identities, raw free-text notes, and photos were stripped from public map models. Manually implemented the offline campus map, pin selection, filters, and "Report here" location handoff, then adapted the test checklist into 8 JVM checks and 24 Android instrumented checks recorded in `qa-devops-deliverables/validation.md`. Verified via Gradle build, lint, and two full emulator runs (synthetic test data only).

---

