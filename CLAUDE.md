<!-- GENERATED FILE — do not edit directly.
     Edit claude-md.yaml in this repo + platform.yaml in parent,
     then run: python3 ../parent/docs/claude-md/generate.py
     Source: docs/claude-md/template.md + platform.yaml + claude-md.yaml -->

# CLAUDE.md

**Name:** casehub-soc

## CaseHub Platform Context

**This repo:** Security Operations Center, incident response

**CaseHub** is a 31-repo Quarkus/Java platform for accountable multi-agent AI systems.
Four tiers:
- **Foundation:** platform, ledger, work, qhorus, eidos, neocortex, connectors, worker, ras, desiredstate, iot, pages, mosaic
- **Orchestration:** engine
- **Integration:** agency, claudony, workers, openclaw, ops, chat-app, casehub-langchain4j
- **Applications:** aml, clinical, devtown, life, drafthouse, quarkmind, soc, fsitrading, scaffold

This repo sits in the **applications** tier.

**Pre-release discipline:**
- Best design is paramount — APIs can change across repos. No backward compatibility constraints.
- Right work in the right repo. Check platform docs first: does this already exist? Is this the right owner?
- Check decisions against the platform for coherence. Don't reinvent what another repo provides.

**Documentation — read via parent, write locally:**

Read all docs — including this repo's — through parent:
- `../parent/docs/INDEX.md` — start here, links to every repo and topic
- `../parent/docs/brief/PLATFORM-BRIEF.md` — full capability catalog
- `../parent/docs/repos/<name>/` — any repo's guides via submodule
- GitHub fallback: `https://raw.githubusercontent.com/casehubio/parent/main/docs/`

Parent aggregates all 31 repos as submodules under `docs/repos/<name>/`.
That includes this repo — don't follow links back into your own repo
through parent; you're already here.

Parent is READ-ONLY. Never commit or write to parent.

Write guide updates to this repo's local copies:
- `docs/guides/consumer-guide.md`
- `docs/guides/contributor-guide.md`

CI syncs local guides into parent's copies automatically.

---

## Project Type

**Type:** java
**Stack:** Java 21 (on Java 26 JVM), Quarkus 3.39.3

---

## Work Tracking

**Issue tracking:** enabled
**Repository:** casehubio/soc

All commits reference an issue — `Refs #N` or `Closes #N`. Before implementation,
check for an active issue. If none, run issue-workflow Phase 1 first.

---

## Documentation Index

| Topic | Document | Section |
|-------|----------|---------|
| Internal architecture (layering, source layout) | `docs/guides/contributor-guide.md` | §Internal Architecture |
| Worker registration & factory patterns | `docs/guides/contributor-guide.md` | §Key Implementation Patterns |
| Case context key vocabulary | `docs/guides/contributor-guide.md` | §Case Context Key Vocabulary |
| Case definition YAML details | `docs/guides/contributor-guide.md` | §Case Definition YAML Details |
| RAS situation configuration | `docs/guides/contributor-guide.md` | §RAS Situation Configuration |
| Test coverage | `docs/guides/contributor-guide.md` | §Test Coverage |
| Alert ingestion pipeline | `docs/guides/consumer-guide.md` | §Alert Ingestion Pipeline |
| Investigation pipeline | `docs/guides/consumer-guide.md` | §Investigation Pipeline |
| Risk classification & containment gates | `docs/guides/consumer-guide.md` | §Risk Classification and Containment Gates |
| REST endpoints & SSE push | `docs/guides/consumer-guide.md` | §Web Application |
| Domain model (enums, records, workers) | `docs/guides/consumer-guide.md` | §Domain Model |
| Domain background (ATT&CK, compliance) | `docs/DOMAIN.md` | — |

---

## Build & Test

```bash
mvn --batch-mode install                    # full build
mvn --batch-mode install -DskipTests        # skip tests
mvn --batch-mode -Pdownload-attck generate-resources -pl app  # download ATT&CK STIX bundle (~53MB)
```

**GitHub Packages:** `server-id: github` at `https://maven.pkg.github.com/casehubio/*`

**Use `mvn` not `./mvnw`** — wrapper not configured.

**Versions:** Quarkus `3.39.3`, casehub `0.4-SNAPSHOT`. Bump together across all repos.

---

## Application Layer Rule

This is an application, not a framework. If the capability requires knowledge of
cybersecurity, threat intelligence, incident response, or compliance frameworks
(SOC2, DORA, NIS2), it belongs here. If it is purely about cases, commitments,
trust, or audit records, it belongs in the foundation.

**Domain background:** `docs/DOMAIN.md` — SOC architecture, MITRE ATT&CK, incident
response lifecycle, compliance frameworks. Read before designing.


---

## Critical Gotchas

These cause silent failures — read before making changes in the relevant area.

- **Worker `@Priority` required.** `ComposableAgentRoutingStrategy` selects workers by priority — missing `@Priority` means unpredictable selection.
- **RAS ganglia activate by classpath presence.** No CDI config needed, but no error if the ganglion JAR is missing — alerts silently unprocessed.
- **Case context keys must match YAML bindings exactly.** A typo in a context key means the binding condition never fires — no error, investigation stalls.
- **`testing/` is test scope only.** Compile scope silently adds mock ganglia and stub workers to production.

---

## IntelliJ MCP Tools

Two servers available: `mcp__intellij__*` and `mcp__intellij-index__*`. Prefer IntelliJ over Bash for all code navigation. Check availability at session start.


---

## Writing Style Guide

Blog and diary entries: load `~/claude-workspace/writing-styles/blog-technical.md` before drafting.
