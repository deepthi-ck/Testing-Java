# Tool coverage

Mapped from the Java columns of `Testable_Language_Version_Matrix_Verbatim_Fixed.xlsx` and the Java tool column of **Metric Derivation & Proof**.

| Excel tool | Golden Repo fixture | Java versions present | Primary sources | Metrics family |
|---|---|---|---|---|
| CK | `Java-<N>/CK` | 8, 11, 17, 21 | `OrderService.java` | Structural / cyclomatic (6) |
| PMD | `Java-<N>/PMD` | 8, 11, 17, 21 | `PmdViolations.java`, `ruleset.xml` | Cognitive / readability (7) |
| CPD | `Java-<N>/CPD` | 8, 11, 17, 21 | `RetailOrderProcessor.java`, `WholesaleOrderProcessor.java` | Duplication (7) |
| Checkstyle | `Java-<N>/Checkstyle` | 8, 11, 21, 25 | `LintViolations.java`, `checkstyle.xml` | Lint / rule violations (12) |
| SpotBugs | `Java-<N>/SpotBugs` | 8, 11, 17, 21 | `BugPattern.java` | SAST (7) |
| OWASP Dependency-Check 10.0.4–10.0.11 | `Java-<N>/OWASP-Dependency-Check` | 8, 11, 17, 21 | `pom.xml` pins `commons-collections:3.2.1` | SCA (8) |
| JaCoCo | `Java-<N>/JaCoCo` | 8, 11, 17, 21, 25 | `Calculator.java`, `CalculatorTest.java`. Java 8–21 keep Golden Repo **0.8.12**; Java 25 uses **0.8.14** so reports can read class file 69 | Control-flow coverage |
| PIT | `Java-<N>/PIT` | 8, 11, 17, 21 | `Calculator.java`, `CalculatorTest.java` | Mutation score (7) |
| JaCoCo + Git / diff-cover | `diff-cover`, `Git`, `JaCoCo-metrics-composite` | 8, 11, 17, 21 | `jacoco.xml`, `run_pydriller.py`, `GradeCalculator.java` | Coverage delta (6) |
| Static DU / ba-dua + JaCoCo | `Static-DU-JaCoCo-composite`, `ba-dua` | 17, 21, 25 | `DataFlowSample.java`, `DuSample.java` | Data-flow (16) |
| Git / PyDriller | `PyDriller`, `Git` | 8, 11, 17, 21 | `run_pydriller.py` | Code churn (5) |

Each fixture keeps its Golden Repo `trigger.yaml` (`tool`, `jdk_version`, `target_files`, `run.command`).

## Performance / dependency (Excel “where applicable”)

The 103 Java L5 metrics do **not** include a separate Performance Testing type. Existing nested-branch logic in `GradeCalculator.java` is the algorithmic-complexity evidence. No extra dependencies were added. Controller→service→repository graphs are not part of this Golden Repo (it is a tool-fixture tree, not a Spring monolith); CK `OrderService` and CPD processors remain the analyzable graph.

## What was not added

- New Maven parent replacing per-fixture POMs
- Tools Excel does not list for Java 25 (PIT, PMD, CK, SpotBugs, OWASP)
- Checkstyle under Java 17 (absent in both Excel and Golden Repo)
- Fake metric wrapper classes
