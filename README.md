# Testing-Java

Clone of the Testable Golden Repository **java** branch, pushed as **Testing-Java**.

| | |
|---|---|
| Source | https://github.com/testable-platform/Golden_Repo_Lite/tree/java |
| Destination | https://github.com/deepthi-ck/Testing-Java |
| Excel versions | Java **8, 11, 17, 21, 25** (`Testable_Language_Version_Matrix_Verbatim_Fixed.xlsx`) |
| Metrics | **103** Java L5 metrics (`Testable_Strategy_Metrics_Mapping_v0.2.xlsx` + derivation sheet) |

This is **not** a new Java application. The Golden Repo layout is preserved: one folder per supported JDK, and under each JDK a **tool fixture** (JaCoCo, PIT, PMD, Checkstyle, SpotBugs, CK, CPD, OWASP Dependency-Check, Git/PyDriller, ba-dua, composites).

```
Golden_Repo_Lite (java)
        ↓ clone
Existing Java fixtures (Java-8 … Java-25)
        ↓ Excel gap analysis
Docs + Maven compile/test wiring only
        ↓
GitHub: deepthi-ck/Testing-Java
        ↓
Testable Confidence Engine
```

## What was already in the Golden Repo

- Java 8, 11, 17, 21, 25 fixture trees
- Per-tool `trigger.yaml`, run scripts, and sample sources (`Calculator`, `OrderService`, `BugPattern`, CPD pair, OWASP CVE pin, data-flow samples)
- Maven POMs on JaCoCo / PIT / OWASP / composite fixtures

## What this clone added (only gaps)

- Documentation mapped to the Excel (versions, tools, 103 metrics, security, Testable runbook)
- `supported-versions.json`
- Maven compiler/surefire so fixture-root `*.java` actually compiles and tests (files were **not** moved; Testable `target_files` stay at the fixture root)
- GitHub Actions CI over the JaCoCo fixtures
- `.gitignore`

No `CognitiveComplexityMetric.java` (or similar) files were created. No scores were hard-coded.

## Supported Java versions

See [docs/version-compatibility.md](docs/version-compatibility.md). Every version named for Java in the language matrix is present.

## Docs

- [docs/version-compatibility.md](docs/version-compatibility.md)
- [docs/metric-coverage.md](docs/metric-coverage.md)
- [docs/tool-coverage.md](docs/tool-coverage.md)
- [docs/confidence-engine-coverage.md](docs/confidence-engine-coverage.md)
- [docs/security-coverage.md](docs/security-coverage.md)
- [docs/testable-execution.md](docs/testable-execution.md)

## Local validation

Requires JDK matching the fixture (or a newer JDK that can compile that `--release`) and Maven 3.9+.

```bash
mvn -f Java-8/JaCoCo/pom.xml test
mvn -f Java-11/JaCoCo/pom.xml test
mvn -f Java-17/JaCoCo/pom.xml test
mvn -f Java-21/JaCoCo/pom.xml test
mvn -f Java-25/JaCoCo/pom.xml test
```

PIT fixtures:

```bash
mvn -f Java-8/PIT/pom.xml test
```

Tool-specific Golden scripts remain: `bash Java-8/JaCoCo/run_jacoco.sh`, `bash Java-21/Checkstyle/run_checkstyle.sh`, and so on.

## Testable

Connect **https://github.com/deepthi-ck/Testing-Java** in Testable and run the Confidence Engine. PASS/FAIL must come from that run, not from this README.
