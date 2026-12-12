# CLAUDE.md

**Name:** casehub-soc

## CaseHub Platform Context

This repo is one of 31 in the CaseHub platform — a multi-repo Quarkus/Java
infrastructure stack for accountable multi-agent AI systems. You are working
in ONE repo. Other repos own adjacent capabilities. Before designing anything,
check what already exists and where boundaries are.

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

## Application Layer Rule

This is an application, not a framework. If the capability requires knowledge of
cybersecurity, threat intelligence, incident response, or compliance frameworks
(SOC2, DORA, NIS2), it belongs here. If it is purely about cases, commitments,
trust, or audit records, it belongs in the foundation.

**Domain background:** `docs/DOMAIN.md` — SOC architecture, MITRE ATT&CK, incident
response lifecycle, compliance frameworks. Read before designing.

---

## Build & Test

```bash
mvn --batch-mode install                    # full build
mvn --batch-mode install -DskipTests        # skip tests
```

**ATT&CK STIX bundle (~53MB):**
```bash
mvn --batch-mode -Pdownload-attck generate-resources -pl app
```

**Versions:** Quarkus `3.39.3`, casehub `0.4-SNAPSHOT`. Bump together across all repos.

**GitHub Packages:** `server-id: github` at `https://maven.pkg.github.com/casehubio/*`

**Use `mvn` not `./mvnw`** — wrapper not configured.

---

## IntelliJ MCP Tools

One server available: `mcp__intellij-index__*` — use for all code navigation.
`mcp__intellij__*` is disabled (memory leak). Check availability at session start.

---

## Writing Style Guide

Blog and diary entries: load `~/claude-workspace/writing-styles/blog-technical.md` before drafting.
