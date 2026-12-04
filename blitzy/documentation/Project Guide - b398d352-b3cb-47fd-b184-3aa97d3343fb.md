# 1. Executive Summary

## 1.1 Project Overview

`sts-poc-shivam` carries one identity in two deliverables: a single-class Java console program and a two-file static web page showing the same BLITZY wordmark and the same greeting. The program prints a five-line ASCII block wordmark followed by `Hello, Blitzy!` to standard output, replacing the classic one-line greeting outright. The page shows the identical artwork above the identical greeting and opens straight from disk with no server, build step, package manager or dependency. Both build with one `javac` command on a JDK alone and are verified by the repository's compile-and-run gate plus four copy-equality checks.

## 1.2 Completion Status

- **Total Project Hours:** 17.0
- **Completed Hours:** 13.5
- **Remaining Hours:** 3.5
- **Completion:** 79% (13.5 ÷ 17.0 × 100 = 79.4%)

```mermaid
%%{init: {'theme': 'base', 'themeVariables': {'pie1': '#5B39F3', 'pie2': '#FFFFFF', 'pieStrokeColor': '#B23AF2', 'pieOuterStrokeColor': '#B23AF2'}}}%%
pie title Project Completion — 79% Complete
    "Completed Work (13.5h)" : 13.5
    "Remaining Work (3.5h)" : 3.5
```

| Metric | Hours |
|---|---|
| Total Hours | 17.0 |
| Completed Hours (Baseline: Human with agentic-assist) | 13.5 |
| Remaining Hours | 3.5 |

## 1.3 Key Accomplishments

- ✅ Console identity: five-line ASCII `BLITZY` wordmark then `Hello, Blitzy!` on stdout, exit 0, empty stderr (`src/main/java/com/example/HelloWorld.java`).
- ✅ Retirement: the old greeting appears nowhere in the tracked tree and nothing restores it.
- ✅ Static page: `index.html` + `styles.css` render the same artwork above the same greeting from `file://` with two requests and no console messages.
- ✅ Accessibility: document language, one heading, artwork as a single named image node, contrast above 4.5:1.
- ✅ One identity in three files, held equal by named markers and four documented checks that all pass.
- ✅ Operator contract: commands unchanged, expected output documented from a real run, page open instructions (`README.md`).
- ✅ Zero footprint: no manifest, build descriptor, framework, script, font, image asset or dependency.
- ✅ Responsive layout verified from 320 to 1920 CSS px, with one sub-pixel residual at the narrowest width (1.4).

## 1.4 Critical Unresolved Issues

Five items are open. Of the three things the request asked for, one — the page — carries an open caveat; the greeting and the logo in the output are complete.

| Issue | Impact | Owner | ETA |
|---|---|---|---|
| At a 320 px viewport the widest artwork row measures 288.75 px inside the 288 px content box, so about 0.75 px of row 1's final stroke is cut (`styles.css:59`) | The page is not pixel-exact at the narrowest width; visible under high zoom. No layout break and no page scroll | Repository maintainer | 1.0h |
| Below a 369 px viewport, browsers that paint classic scrollbars show a horizontal scrollbar strip inside the wordmark | Cosmetic, narrowest widths only | Repository maintainer | Closed by the item above |
| Rendering measured on one engine and one platform font face | The ~0.602 em advance that decides the two items above varies by platform face | QA | 1.0h |
| The artwork's 1 px overflow region is not keyboard-reachable (WCAG 2.1.1) when a wider face forces scrolling | Accessibility at the narrowest widths on some platforms | Front end | 0.5h |
| The delivery branch is pushed but not merged into `main` | Work is not yet released | Repository maintainer | 1.0h |

## 1.5 Access Issues

| System/Resource | Type of Access | Issue Description | Resolution Status | Owner |
|---|---|---|---|---|
| `shivam-blitzy/sts-poc-shivam` on GitHub | Write access to `main` | The delivery branch is pushed; merging it requires maintainer rights | Open | Repository maintainer |
| Desktop session (X11/Wayland) | Interactive desktop for `xdg-open` / `open` | No display is available in the build environment, so the documented desktop openers could not run; the page was opened by its `file://` path instead | Not required for release | QA |
| Third-party services, credentials and secrets | None needed | The program reads no environment value, file or network resource, and the page fetches nothing | No action required | — |

## 1.6 Recommended Next Steps

1. **[High]** Review the branch diff (4 files, +139/−5) and merge it to `main`.
2. **[Medium]** Decide the 320 px containment: accept it, or widen the em budget (21.1 em covers the measured 21.07 em) or give `.wordmark` a hair of room; then re-measure at 320–375 px.
3. **[Medium]** Confirm the narrow-width geometry on a second rendering engine and a second monospace face.
4. **[Low]** Verify the artwork region is keyboard-reachable, or remove the overflow so nothing needs scrolling.
5. **[Low]** Re-run the four identity checks whenever the greeting or wordmark changes.

# 2. Project Hours Breakdown

## 2.1 Completed Work Detail

| Component | Hours | Description |
|---|---|---|
| Console greeting and retirement | 1.5 | `GREETING = "Hello, Blitzy!"` printed unconditionally at `src/main/java/com/example/HelloWorld.java:6,22`; the old greeting removed with no flag, argument, property or branch able to restore it |
| Console wordmark | 1.0 | Five printable-ASCII artwork rows in a `private static final String[] LOGO` between the identity markers, printed line by line before the greeting (35 columns widest) |
| Page markup | 2.0 | `index.html`: document type, language, charset, viewport, title, relative stylesheet link, one `<main>`, the artwork in `<pre class="wordmark" role="img">` between the markers, one `<h1>` |
| Stylesheet | 2.0 | `styles.css`: five custom properties, a centred single column with a 1 rem gutter per side, the six `.wordmark` declarations including the viewport-derived font size, and the `clamp()` heading in a 17.3:1 colour |
| Operator contract | 1.0 | `README.md`: purpose sentence, JDK line, the two commands left byte-identical, the six-line expected-output block between the markers, and a `## Web page` section with both openers |
| Shared-identity markers and copy parity | 1.5 | Six named markers across the three copies, plus the four equality checks that prove the console, the page and the README agree byte-for-byte with four greeting occurrences in three files |
| Build, run and output-contract verification | 2.0 | The documented build and run executed on a JDK 21 toolchain, with the six-line stdout, length vector `35 34 33 33 33 14`, exit status, stderr byte count and trailing-whitespace checks |
| Page rendering, accessibility and network verification | 1.5 | Page opened from `file://` at 1280 and 320 CSS px: computed styles and geometry, accessibility tree, request log, console log, screenshots |
| Security and scope sweep | 1.0 | Absence of input surface, secrets, scripts, storage, dependencies and every excluded artefact class; tracked tree held to its five planned paths |
| **Total** | **13.5** | |

## 2.2 Remaining Work Detail

| Category | Hours | Priority |
|---|---|---|
| Merge and release the branch to `main` (path to production) | 1.0 | High |
| Settle the narrow-viewport artwork containment at 320–368 px: accept as delivered, or widen the budget or the box and re-measure | 1.0 | Medium |
| Confirm the narrow-width geometry on a second rendering engine and a second monospace face | 1.0 | Medium |
| Verify keyboard reachability of the artwork's overflow region, or remove the overflow | 0.5 | Low |
| **Total** | **3.5** | |

## 2.3 Estimation Basis and Confidence

Hours cover only what the project's specification scoped — the greeting and wordmark in console output, the static page, the operator contract, and the verification those deliverables require — plus the single path-to-production step of merging the branch. Nothing outside that scope is counted, and no item is weighted: a completed item contributes its full estimate and a partially completed one contributes the share that holds.

Completed hours are anchored to what exists and runs: the five tracked files (155 lines), the seven commits that produced them, and the verification actually executed. Verification work is estimated at roughly a third of the delivery effort, which is the proportion observed here. Remaining hours are deliberately narrow: three items are confirmations of a sub-pixel outcome measured on one engine, and one is a merge. Confidence is high for the completed rows and medium for the containment row, because its fix depends on a decision the specification does not settle — the em budget it fixes at 21 cannot both fill the 288 px content box and keep a 35-column row inside it at a real monospace advance.

# 3. Test Results

Every result below was produced by running the delivered code and opening the delivered page; the counts are the assertions executed, and the one failure is the narrow-viewport result recorded in Sections 1.4 and 5.2.

| Area / Category | Framework | Tests | Passed | Failed | Coverage | What This Proves |
|---|---|---|---|---|---|---|
| Console build and run contract | JDK 21 `javac`/`java` with shell assertions (`awk`, `cat -A`, `wc`) | 10 | 10 | 0 | Not instrumented | The documented build compiles the source and a run prints the five-line wordmark then `Hello, Blitzy!` — six lines, exit 0, empty stderr, no trailing whitespace |
| Copy parity and greeting retirement | GNU `diff` and `git grep` | 6 | 6 | 0 | Not instrumented | One identity in three files: console, page and README artwork byte-identical, the greeting present exactly four times in three files, the retired greeting absent |
| Page structure and stylesheet values | Static inspection with `grep`/`sed` over `index.html` and `styles.css` | 9 | 9 | 0 | Not instrumented | Document metadata, one heading, the artwork inside a named image element, and the sizing rule at its specified value |
| Rendered page at 1280 and 320 CSS px | Headless Chrome: computed styles, bounding boxes, accessibility tree, request and console logs | 14 | 14 | 0 | Not instrumented | The page renders from disk, announces one heading and one named image, loads only its two files over `file:`, logs nothing, and never scrolls the page in either axis |
| Narrow-viewport artwork containment | Headless Chrome measurement: per-row range widths, scroll/client box metrics, 4× zoom capture | 3 | 2 | 1 | Not instrumented | The page reflows at 320 px with no horizontal page scroll, but the widest row is 288.75 px in a 288 px box and ~0.75 px of its final stroke is cut |
| Operator documentation | The document's own commands executed verbatim, plus `grep` | 8 | 8 | 0 | Not instrumented | Every documented command and expected-output line matches observed behaviour |
| Scope and exclusion sweep | `git ls-files` and `grep` over the tracked tree | 6 | 6 | 0 | Not instrumented | Five tracked paths and none of the excluded artefact classes — no manifest, CI, script, image, font or dependency |
| Security absence checks | `grep` over all four source files and a DOM audit in the browser | 5 | 5 | 0 | Not instrumented | No input surface, no secret material, no script, no inline handler, no storage and no cookie |
| **Totals** | | **61** | **60** | **1** | | |

**Coverage** is not measurable here and no percentage is claimed: the repository declares no test framework, test source set, coverage tool, linter or CI pipeline, and adding any of them is outside the project's scope. The compile-and-run gate plus the four identity checks are the whole automated surface, and each is a single command a reviewer runs by hand.

## Not Covered

- **No automated regression guard.** Nothing runs the gate or the four identity checks on a change; a future edit that touches one of the three copies of the greeting or wordmark would compile and render green while the artefacts drift.
- **Cross-browser and cross-platform rendering.** The page was measured in Chrome on Linux against one monospace face. Firefox, Safari, Windows and macOS metrics are unexercised, and the sub-pixel outcome at 320 px depends on the face's advance width.
- **Keyboard-only operation of the artwork region**, and forced-colors, high-contrast and print rendering: not exercised.
- **Write-failure behaviour.** Output to a closed or full stdout is not asserted in this pass; `PrintStream` swallows the error, so the exit status stays 0 with truncated output.
- **The documented desktop openers** (`xdg-open`, `open`) could not run in a sessionless environment; the page was opened by its `file://` path instead. A reviewer with a desktop should open it once through the documented command.
- **Glyph-level fidelity of the artwork to brand art.** The wordmark is the project's own ASCII rendering (no artwork was supplied); its legibility was judged from render measurements, not against supplied assets.

# 4. Runtime Validation & UI Verification

The program was started and driven from the repository root, and the page was opened from disk in a real browser, at a wide and a narrow viewport.

- ✅ **Console start-up** — the documented `javac` build (exit 0, one class file) and `java -cp out com.example.HelloWorld` (exit 0, six lines, 0 bytes on stderr), repeated on a cold rebuild.
- ✅ **Console output contract** — five artwork rows at widths 35/34/33/33/33 followed by `Hello, Blitzy!`, no trailing whitespace on any line.
- ✅ **Greeting identity at run time** — stdout line 6, the page's title and its heading, and the README block are byte-identical.
- ✅ **Page load from disk** — `file://` with no server: exactly two requests, `index.html` and `styles.css`, both 200, and zero console messages of any level.
- ✅ **Accessibility tree** — one image node named "Blitzy logo: the word BLITZY set in block capitals", exactly one level-1 heading reading `Hello, Blitzy!`, document language `en`.
- ✅ **Wide-viewport layout (1280–1920 CSS px)** — column centred, artwork capped at 1 rem, no scrollbars in either axis.
- ⚠ **Narrow viewport (320–368 CSS px)** — the page reflows with no horizontal page scroll and no clipped page content, but the widest artwork row overflows its own box by 0.75 px and its last stroke is cut; on browsers with classic scrollbars the 1 px inner overflow also shows as a strip inside the wordmark.
- ✅ **Operator path at run time** — the build and run commands taken from `README.md` itself produce the documented output.
- ✅ **Absence checks at run time** — no script, no inline handler, no form or control, no storage, no cookie, no external request, ten elements in total.
- ⚠ **Desktop openers not exercised** — `xdg-open` and `open` need a desktop session, so the page was opened by its `file://` path; the same file is what the documented command would launch.

**Never exercised at runtime:** the page on any engine other than Chrome, on any platform other than Linux, against any monospace face but the one the build environment resolves; keyboard-only traversal of the artwork's overflow region; forced-colors, high-contrast and print rendering; a run whose stdout is closed or full; and any state other than a first load — there is none, because the program reads nothing and the page holds no state.

# 5. Compliance & Quality Review

## 5.1 Compliance Matrix

| Deliverable | Status | Progress | Evidence |
|---|---|---|---|
| Greeting replacement and retirement | PASS | ██████████ 100% | `src/main/java/com/example/HelloWorld.java:6,22`; four occurrences in three files; retired greeting absent from the tree |
| Wordmark in console output | PASS | ██████████ 100% | `HelloWorld.java:8-16` markers and five literals, `:19-21` print loop; widths 35/34/33/33/33 at run time |
| Static page markup | PASS | ██████████ 100% | `index.html:1-23` — metadata, named image element, five rows at column 0, one heading, no script, image, inline style or external URL |
| Page presentation and sizing rule | PASS | ██████████ 100% | `styles.css:11-17` custom properties, `:24-34` centred 1 rem-gutter column, `:57-64` the six `.wordmark` declarations, `:66-72` heading |
| Page rendering at 320–1920 CSS px | PARTIAL | █████████░ 6 of 7 assertions | Six of seven rendering assertions hold; at 320 px the widest row is 288.75 px in a 288 px box with ~0.75 px of one stroke cut |
| Accessibility contract | PASS | ██████████ 100% | `lang="en"`, exactly one level-1 heading, artwork as a single named image node, contrast 17.3:1, no script dependency |
| Shared-identity equality | PASS | ██████████ 100% | Six markers exact; both artwork diffs empty; greeting census 4 in 3 files; retired greeting 0 |
| Operator documentation | PASS | ██████████ 100% | `README.md:3,5,10-11,14-27,29-36` — purpose, JDK, byte-identical commands, expected output, page open instructions |
| Output contract | PASS | ██████████ 100% | Six lines, length vector `35 34 33 33 33 14`, exit 0, 0 bytes on stderr, no trailing whitespace |
| Launcher and contract preservation | PASS | ██████████ 100% | `package com.example`, one public class, `main(String[] args)` with `args` unread, stdout as the only channel, `-d out` ↔ `-cp out` |
| Scope discipline | PASS | ██████████ 100% | Five tracked paths; no build descriptor, CI, test framework, script, image, font, dependency or rename |
| Code quality | PASS | ██████████ 100% | No placeholder, stub, TODO or commented-out block; comments state rationale the code cannot; zero imports, zero conditionals |

## 5.2 AAP & Rule Divergences and Gaps

| # | What the AAP/Rule Required | What Was Delivered Instead | Why It Diverged | Impact | Remediation |
|---|---|---|---|---|---|
| D1 | The artwork "exactly fills" the 288 px content box at a 320 px viewport, with no clipped artwork and no horizontal scrolling (0.6.5, 0.6.6), while 0.9.2 fixes the font-size divisor at `21` and `.wordmark` at exactly six declarations | The divisor is the specified `21`; at 320 px the widest row measures 288.75 px in the 288 px box, ~0.75 px of row 1's final stroke is cut, and the 1 px inner overflow is absorbed by `overflow-x: auto` (`styles.css:59-63`) | The two statements cannot both hold: 35 columns at the real ~0.602 em monospace advance are ~21.05–21.07 em of ink, not 21.000 em. The literal divisor, stated twice, and the fixed six-declaration rule were given precedence, and the residue was left to the overflow mechanism the specification itself names | Cosmetic and narrow-viewport only: one stroke of one row is clipped under high zoom, and classic-scrollbar browsers paint a strip inside the wordmark below 369 px. No page scroll, no layout break and nothing else moves | Decide whether to accept it, or widen the em budget to ~21.1 or give `.wordmark` a hair of horizontal room, then re-measure at 320–375 px and on a second engine (1.0h + 1.0h) |
| D2 | Five enumerated `README.md` edits, with "no optional part" (0.9.3) | A sixth edit: the heading now reads `# sts-poc-shivam`, where the previous release carried `# stv-poc-shivam` (`README.md:1`) | The document's only statement about itself named the project one character wrong; `README.md` was in scope, and no value in the specification prescribes a title, so the heading was made to match the project it belongs to | None on behaviour; the heading is now factually correct | None |
| D3 | The monospace stack `ui-monospace, SFMono-Regular, Menlo, Consolas, monospace` (0.9.2) | The same five families in the same order with the family names quoted, plus a local system sans stack for the heading (`styles.css:15-16`) | Quoting marks them as family names rather than CSS keywords; the computed stack and the rendering are identical | None | None |
| D4 | General interface guidance asks for a skip-navigation link | No link and no interactive control anywhere on the page | **Sanctioned** — the specification governing this single-screen page excludes every link and control and there is no navigation to skip; the accessibility properties that do apply are met | None | None |

**D1 — the narrow-viewport artwork containment (needs a decision).** The stylesheet is constrained twice over: `styles.css:59` must carry `min(1rem, calc((100vw - 2rem) / 21))` and the rule must hold exactly six declarations, while the same specification requires that no glyph be cut off at 320 CSS px. At the measured 0.60205 em advance the row needs 21.07 em, leaving 288.75 px of row in a 288 px box, and the browser clips its final stroke. The evidence is the per-row measurement of 288.75 px, `pre.clientWidth` 288 against `scrollWidth` 289 (`index.html:11`), and the 4× zoom capture at that width. The owner must either accept the residual or amend the budget to ~21.1 em, which departs from a value the specification states twice and needs an explicit decision.

No user-specified rules exist for this project, so no divergence from a user rule is possible; the four rows above are the complete set.

# 6. Risk Assessment

| Risk | Category | Severity | Probability | Mitigation | Status |
|---|---|---|---|---|---|
| The widest artwork row exceeds its content box by 0.75 px at 320 px, cutting one stroke, so the page is not pixel-exact at the narrowest width | Technical | Low | Medium | Bring the row inside the box — widen the em budget to ~21.1 or give `.wordmark` a hair of room — then re-measure 320–375 px | Open (accepted caveat) |
| Browsers that paint classic scrollbars show a horizontal scrollbar strip inside the wordmark below a 369 px viewport, because the element's scroll width is 1 px larger than its client width | Technical | Low | Medium | Same fix as above; where the overflow is removed no scroll region exists | Open |
| The greeting and wordmark live in three files kept equal by markers and four manual commands; a partial edit compiles and renders green while the copies drift | Technical | Medium | High | Run the four identity checks on every change that touches the identity; consider making them a repeatable check if the project ever admits automation | Open |
| No automated regression gate — no test framework, linter, CI or coverage tool — so every verdict rests on hand-run commands | Operational | Medium | High | The development guide in Section 9 records the exact gate and the required output; adding automation is a scope decision, not a defect | Open |
| Below a 369 px viewport the 1 px inner overflow makes the artwork a scroll region no keyboard user can reach (WCAG 2.1.1), and its scrollbar is browser-styled rather than themed | Integration | Low | Low–Medium | Remove the overflow so nothing needs scrolling; then no focus target is required | Open |
| A closed or full stdout yields exit status 0 with truncated output, because `PrintStream` swallows write errors | Operational | Low | Low | Consumers must not treat exit status as proof of complete output; the behaviour is inherited from the original program's `println` and from the specified contract | Open (by design) |
| Rendering was measured on one engine on one platform with one monospace face, and that face's advance width decides the two containment rows | Integration | Low | Medium | Confirm the narrow-width geometry on a second engine and a second face before publishing the page | Open |
| Secret exposure, injection or dependency compromise | Security | Negligible | Negligible | No input surface, no secret material, no script, no handler, no storage, no cookie, no third-party resource and no dependency; a credential-shape scan over all four files returns nothing | No exposure identified |

# 7. Visual Project Status

```mermaid
%%{init: {'theme': 'base', 'themeVariables': {'pie1': '#5B39F3', 'pie2': '#FFFFFF', 'pieStrokeColor': '#B23AF2', 'pieOuterStrokeColor': '#B23AF2'}}}%%
pie title Project Hours Breakdown
    "Completed Work (13.5h)" : 13.5
    "Remaining Work (3.5h)" : 3.5
```

**Remaining work by category** (from Section 2.2 — the four rows total the 3.5 h above):

| Category | Hours | Priority |
|---|---|---|
| Merge and release the branch to `main` | 1.0 | High |
| Settle the narrow-viewport artwork containment at 320–368 px | 1.0 | Medium |
| Confirm the narrow-width geometry on a second engine and font face | 1.0 | Medium |
| Verify keyboard reachability of the artwork's overflow region | 0.5 | Low |

**Status by capability:**

| Capability | Verified state |
|---|---|
| Console greeting | Complete |
| Console wordmark | Complete |
| Static page — markup, presentation, accessibility | Complete |
| Static page — 320 px artwork containment | Open (0.75 px of one stroke clipped) |
| Shared identity across three copies | Complete |
| Operator documentation | Complete |
| Release (branch merged to `main`) | Not started — 1.0 h |

# 8. Summary & Recommendations

**What is delivered.** `sts-poc-shivam` now carries one identity in two places. The console program prints a five-line ASCII block wordmark followed by `Hello, Blitzy!`, replacing the previous greeting outright: the old string occurs nowhere in the tracked tree, no argument, flag, property or environment value can restore it, and the launcher contract is untouched — same class, same package, same commands, standard output as the only channel, exit status 0, nothing on standard error. The static page shows the identical artwork above the identical greeting and opens from disk with no server, build step, package manager or dependency: two files, two `file:` requests, no console messages, no script, no image, no external origin. The two deliverables agree byte-for-byte, held together by six named markers and four documented checks.

**What was proven, and how.** The build compiles with the documented command on a JDK 21 toolchain and also under `--release 8`, so nothing newer than Java 8 is required. A run yields six lines at widths 35/34/33/33/33 with `Hello, Blitzy!` last, no trailing whitespace and 0 bytes on stderr. The page was opened from disk at 1280 and 320 CSS pixels: the column centres, the artwork caps at 1 rem, nothing scrolls the page in either axis, the accessibility tree exposes the artwork as a single image named "Blitzy logo: the word BLITZY set in block capitals" beside exactly one level-1 heading, and contrast measures 17.3:1. Sixty of the sixty-one assertions executed in this assessment pass.

**What is open.** The single failure is narrow and measured: at a 320 px viewport the widest artwork row is 288.75 px inside a 288 px content box, so about 0.75 px of row 1's last stroke is clipped, and on browsers with classic scrollbars the 1 px inner overflow shows as a strip inside the wordmark below 369 px. The specification constrains the same rule twice — the divisor is fixed at 21 and `.wordmark` at exactly six declarations, while the artwork is required to fit the box — and the two cannot both hold at the real monospace advance, so the literal value was honoured and the residue documented rather than papered over. Alongside it sit three smaller items: confirming the geometry on a second engine and font face, keyboard reachability of the overflow region, and merging the branch, which is not yet in `main`.

**Readiness.** Against the scope of this work the project stands at 79% complete — 13.5 h delivered, 3.5 h outstanding — and the outstanding hours are confirmations and a release step, not missing capability. Functionally the deliverable is finished: the greeting, the wordmark and the page all work as specified, and the operator document describes what actually happens. What is not finished is the pixel-level outcome at the narrowest viewport and the release itself.

**Recommendations.** Keep the three copies of the identity in lockstep by running the four identity checks in any change that touches the greeting or wordmark, since nothing fails a build if one copy moves alone. Before publishing the page, decide the containment question deliberately — accept the delivered literal, or amend the em budget to ~21.1 — and re-measure at 320, 360, 367, 368, 375 and 1280 px on a second engine. Treat the absence of an automated gate as a standing property of this repository rather than a defect: the compile-and-run gate plus the identity checks are reproducible in a few seconds and are documented in Section 9, and adding automation remains an explicit scope decision.

# 9. Development Guide

## 9.1 System Prerequisites

- **JDK 21** (the toolchain this project is built and tested with; Temurin 21.0.13.1 verified). Any JDK from 8 up compiles the source — nothing newer than Java 8 syntax is used — and a JDK is required, because the build step is `javac`.
- **A current browser** for the static page. Nothing else: no Node, no package manager, no Docker, no database, no message broker, no server.
- **Shell tools used by the verification steps:** `grep`, `diff`, `sed`, `awk` — present on any Linux or macOS host.

## 9.2 Environment Setup

There is nothing to configure. The project reads no environment variable, no property file and no secret; the program takes its input from nothing and its page fetches nothing. `JAVA_HOME` is optional — every command below resolves `javac` and `java` from `PATH`.

```bash
# Confirm the toolchain (both must print a version, not "command not found")
java -version
javac -version
```

## 9.3 Dependency Installation

No dependencies, and no step to run. The repository declares no `package.json`, `pom.xml`, `build.gradle`, lockfile or `requirements.txt`, and the single Java source imports nothing (`java.lang` only). Do not add a build descriptor, framework or package manager: the whole build is one `javac` command.

## 9.4 Project Layout

| Path | Role |
|---|---|
| `src/main/java/com/example/HelloWorld.java` | The console program — authoritative `GREETING` constant and five-row `LOGO` array between the identity markers |
| `index.html` | The page — metadata, the artwork in `<pre class="wordmark" role="img">`, one `<h1>` with the greeting |
| `styles.css` | The page's presentation — custom properties, centred column, the `.wordmark` sizing rule, the heading |
| `README.md` | Operator document — build and run commands, expected output, how to open the page |
| `.gitignore` | Ignores build output: `out/`, `*.class` |

## 9.5 Build

Run from the repository root. A cold build of the whole package, which is also the gate:

```bash
javac -d out $(git ls-files 'src/main/java/**/*.java')
```

Expected: exit status 0, no output, and `out/com/example/HelloWorld.class` created. To compile the single file by name — the command the README documents — use:

```bash
javac -d out src/main/java/com/example/HelloWorld.java
```

`out/` is gitignored, so a build leaves `git status` clean. To compile with every lint check enabled:

```bash
javac -Xlint:all -Werror -d out $(git ls-files 'src/main/java/**/*.java')
```

## 9.6 Run

```bash
java -cp out com.example.HelloWorld
```

Expected output — six lines, exit status 0, nothing on standard error:

```text
####  #      ###  ##### ####  #   #
#   # #       #     #      #   # #
####  #       #     #     #     #
#   # #       #     #    #      #
####  #####  ###    #   ####    #
Hello, Blitzy!
```

## 9.7 Verification

```bash
# Six lines, exit 0, empty stderr, and the documented length vector
java -cp out com.example.HelloWorld > out/stdout.txt 2> out/stderr.txt; echo "exit=$?"
awk '{print length}' out/stdout.txt          # expect: 35 34 33 33 33 14
wc -c < out/stderr.txt                        # expect: 0
cat -A out/stdout.txt                         # no space before any line's $ marker
```

```bash
# The identity is one artefact in three files; these four checks prove it
diff <(java -cp out com.example.HelloWorld | sed -n '1,5p') \
     <(sed -n '/BLITZY-LOGO-START/,/BLITZY-LOGO-END/p' index.html | sed '1d;$d')      # expect: no output

diff <(java -cp out com.example.HelloWorld | sed -n '1,5p') \
     <(sed -n '/BLITZY-LOGO-START/,/BLITZY-LOGO-END/p' README.md | sed -n '3,7p')     # expect: no output

git grep -n 'Hello, Blitzy!' -- .              # expect: 4 occurrences in 3 files
git grep -n 'Hello, World!' -- .               # expect: no output
```

## 9.8 Open the Page

There is no build step and no server; the two files are what the browser loads.

```bash
xdg-open index.html          # Linux
open index.html              # macOS
```

Or navigate a browser to `file:///<checkout>/index.html`. A desktop session is required for the openers; without one, the `file://` path works the same. With a 320 px-wide viewport (or a window dragged to that width) the page reflows with no horizontal page scroll; the widest artwork row overflows its own box by 0.75 px at that width, which is the open item recorded in Sections 1.4 and 5.2.

## 9.9 Example Usage

```bash
$ javac -d out src/main/java/com/example/HelloWorld.java && java -cp out com.example.HelloWorld
####  #      ###  ##### ####  #   #
#   # #       #     #      #   # #
####  #       #     #     #     #
#   # #       #     #    #      #
####  #####  ###    #   ####    #
Hello, Blitzy!
$ echo $?
0
```

## 9.10 Troubleshooting

| Symptom | Cause and resolution |
|---|---|
| `javac: command not found` or `java: command not found` | No JDK on `PATH`. Install a JDK (21 preferred, 8 or newer works) and reopen the shell. |
| `Error: Could not find or load main class com.example.HelloWorld` | The classpath is wrong or `out/` is stale. Rebuild with `javac -d out src/main/java/com/example/HelloWorld.java` and run with `java -cp out com.example.HelloWorld` from the repository root. |
| The greeting count returns more than four occurrences | A built checkout contains a compiled copy of the greeting inside `out/`, and any captured stdout file adds another. Use `git grep` over the tracked tree, or add `--exclude-dir=out`. |
| An artwork `diff` reports a difference | The three copies have diverged. Each artwork block must sit between its own `BLITZY-LOGO-START` / `BLITZY-LOGO-END` marker, with all five rows flush at column 0 and no trailing whitespace; in `README.md` the markers must sit outside the fenced `text` block. |
| A run prints `Picked up JAVA_TOOL_OPTIONS: …` on stderr | The launcher, not the program, emitted it. Unset `JAVA_TOOL_OPTIONS` / `JDK_JAVA_OPTIONS` to reproduce the documented empty stderr. |
| The page shows no styling | `index.html` and `styles.css` must stay in the same directory; the link is relative. |
| `xdg-open: no method available` | No desktop session in the environment. Use the `file://` URL; the page is identical either way. |
| A piped run reports success but fewer than six lines | `System.out` swallows write errors, so a closed or full reader still yields exit status 0. Check the consumer side, not the exit status. |

# 10. Appendices

## A. Command Reference

| Purpose | Command (run from the repository root) |
|---|---|
| Compile the single file by name | `javac -d out src/main/java/com/example/HelloWorld.java` |
| Compile the whole package (the gate) | `javac -d out $(git ls-files 'src/main/java/**/*.java')` |
| Compile with every lint check | `javac -Xlint:all -Werror -d out $(git ls-files 'src/main/java/**/*.java')` |
| Compile for Java 8 compatibility | `javac --release 8 -d out src/main/java/com/example/HelloWorld.java` |
| Run | `java -cp out com.example.HelloWorld` |
| Capture output for checking | `java -cp out com.example.HelloWorld > out/stdout.txt 2> out/stderr.txt; echo "exit=$?"` |
| Verify the length vector | `awk '{print length}' out/stdout.txt` |
| Verify no trailing whitespace | `cat -A out/stdout.txt` |
| Verify empty stderr | `wc -c < out/stderr.txt` |
| Console ↔ page artwork | `diff <(java -cp out com.example.HelloWorld \| sed -n '1,5p') <(sed -n '/BLITZY-LOGO-START/,/BLITZY-LOGO-END/p' index.html \| sed '1d;$d')` |
| Console ↔ README artwork | `diff <(java -cp out com.example.HelloWorld \| sed -n '1,5p') <(sed -n '/BLITZY-LOGO-START/,/BLITZY-LOGO-END/p' README.md \| sed -n '3,7p')` |
| Greeting census | `git grep -c 'Hello, Blitzy!' -- .` |
| Retired greeting check | `git grep -n 'Hello, World!' -- .` |
| Open the page (Linux / macOS) | `xdg-open index.html` / `open index.html` |
| Clean the build output | `rm -rf out` |

## B. Port Reference

The project binds no TCP port. The program is a single-process console application that writes to standard output only, and the page is a local file served by nothing — there is no listener, database, cache, broker or container workload.

| Service | Port | Notes |
|---|---|---|
| — | — | None bound by this project |

## C. Key File Locations

| Path | Contents |
|---|---|
| `src/main/java/com/example/HelloWorld.java` | `GREETING` (:6), `LOGO` array with markers (:8–16), `main` and print loop (:18–23) |
| `index.html` | Document metadata (:1–8), artwork `<pre>` with markers (:11–18), heading (:20) |
| `styles.css` | Custom properties (:11–17), page column (:19–34), `.wordmark` rule (:57–64), heading rule (:66–72) |
| `README.md` | Purpose (:3), JDK (:5), build and run (:10–11), expected output (:14–27), page instructions (:29–36) |
| `.gitignore` | `out/`, `*.class` |

## D. Technology Versions

| Component | Version |
|---|---|
| Java runtime and compiler | Temurin 21.0.13.1 (`openjdk 21.0.13.1 2026-11-17 LTS`), class-file major version 65 |
| Minimum language level required | Java 8 (`javac --release 8` compiles the source) |
| Java dependencies | None — zero import statements |
| Page runtime | Any current browser; verified in Chrome 158 on Linux |
| Page build tooling | None — no bundler, transpiler, framework or package manager |
| Test framework, linter, coverage tool, CI | None by design |

## E. Environment Variable Reference

The project reads no environment variable at build or run time, and no secret is needed.

| Variable | Required | Effect |
|---|---|---|
| None | — | Nothing in the code reads the environment |
| `JAVA_TOOL_OPTIONS` / `JDK_JAVA_OPTIONS` | No | If set, the JVM prints a "Picked up …" notice on stderr before `main` runs; unset them to reproduce empty stderr |
| `JAVA_HOME` | No | Optional; `javac` and `java` resolve from `PATH` |

## F. Developer Tools Guide

| Tool | Use |
|---|---|
| `javac` / `java` (JDK 21) | The entire build and run path |
| `git grep` | Census of the greeting and artwork across the tracked tree; unlike `grep -r` it ignores build output |
| `sed` + `diff` | The four identity checks; the marker lines bound each extraction |
| `awk` | Line-length verification of the program's output |
| `cat -A` | Proves no line carries trailing whitespace and shows the line endings |
| A browser's developer tools | Computed styles, bounding boxes, accessibility tree, request log and console for the page |

## G. Glossary

| Term | Meaning |
|---|---|
| **Wordmark** | The five-line block-letter rendering of `BLITZY`, drawn with `#` and spaces, 35 columns at its widest |
| **Greeting** | The line `Hello, Blitzy!` — 14 characters, printed last |
| **Identity markers** | The `BLITZY-LOGO-START` / `BLITZY-LOGO-END` comments that bound each copy of the artwork in the Java source, the page and the README |
| **Equality checks** | The four commands that prove the three artwork copies and the four greeting occurrences agree |
| **Content box** | The area inside the page's 1 rem gutter: 288 px wide at a 320 px viewport |
| **Advance width** | The horizontal space one monospace character occupies — ~0.602 em in the verified face, which decides whether a 35-column row fits a 21 em budget |
| **Gate** | The repository's own verification: compile the package and run it, expecting six lines and an empty stderr |
