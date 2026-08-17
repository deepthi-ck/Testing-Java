# Testable execution

## Repository to connect

https://github.com/deepthi-ck/Testing-Java

Frontend: https://staging-frontend.testable.cloud/confidence-engine

## Expected detection

1. GitHub repo `Testing-Java`
2. Language Java (fixture trees `Java-8` … `Java-25`)
3. All Excel-supported versions: **8, 11, 17, 21, 25**
4. Tools from each `trigger.yaml`
5. 103 metrics via [metric-coverage.md](metric-coverage.md)
6. Security: SpotBugs + OWASP (not IaC/FERPA — not in Java Excel mapping)
7. Evidence written by fixture run scripts
8. Confidence Engine object — **actual PASS or FAIL**

## How fixtures run

Each tool directory contains:

- `trigger.yaml` — tool name, `jdk_version`, `target_files`, command
- `run_*.sh` (or `run_pydriller.py`) — local/Testable command
- source / POM / ruleset as required by that tool

Testable should honor `jdk_version` per fixture rather than compiling the whole repo on a single JDK.

## Local smoke (does not replace Testable)

```bash
mvn -f Java-8/JaCoCo/pom.xml test
mvn -f Java-21/JaCoCo/pom.xml test
mvn -f Java-25/JaCoCo/pom.xml test
```

PIT mutation:

```bash
mvn -f Java-21/PIT/pom.xml org.pitest:pitest-maven:mutationCoverage
```

Checkstyle / PMD / SpotBugs / CPD still use the Golden `run_*.sh` scripts (they call the CLI, not Maven).
