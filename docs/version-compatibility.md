# Version compatibility

Source: `C:\Users\Deepthi\Downloads\Testable_Language_Version_Matrix_Verbatim_Fixed.xlsx`  
Sheet: **Tool Matrix by Language**, Java column group (Tool, Supported Version).

Every Java version listed as supported in that sheet is present in this clone. No extra versions were invented. Golden Repo fixtures that exist beyond a version’s Excel tool list were **kept**.

## Matrix

| Java version | Testable support | Build configuration | Excel tools (this version) | Additional Golden Repo fixtures kept | Source / configuration | Testable analysis |
|---|---|---|---|---|---|---|
| 8 | Yes | `Java-8/**/pom.xml` `maven.compiler.source/target=8` | JaCoCo, PIT, PMD, CPD, OWASP Dependency-Check, coverage-delta (JaCoCo XML / Git) | Checkstyle, CK, SpotBugs, PyDriller, diff-cover | `Java-8/` | Control flow, mutation, lint/SAST/SCA, duplication, churn |
| 11 | Yes | `Java-11/**` compiler 11 | JaCoCo, PIT, PMD, CPD, SpotBugs, OWASP Dependency-Check | Checkstyle, CK, PyDriller, diff-cover | `Java-11/` | Same family as Java 8 plus SpotBugs in Excel |
| 17 | Yes | `Java-17/**` compiler 17 | CK, JaCoCo, PIT, PMD, CPD, SpotBugs, OWASP Dependency-Check, JaCoCo+Git delta | Git, JaCoCo-metrics-composite, Static-DU-JaCoCo-composite | `Java-17/` | Cyclomatic (CK), coverage, mutation, SAST/SCA, data-flow composite |
| 21 | Yes | `Java-21/**` compiler 21 | CK, Checkstyle, JaCoCo, PIT, PMD, CPD, SpotBugs, OWASP Dependency-Check, JaCoCo+Git | Git, JaCoCo-metrics-composite, Static-DU-JaCoCo-composite | `Java-21/` | Full Excel Java tool set for 21 |
| 25 | Yes | `Java-25/**` compiler 25. JaCoCo plugin **0.8.14** (Java 25 bytecode; Golden Repo 0.8.12 cannot analyze class file 69) | Checkstyle, JaCoCo | ba-dua (Golden Repo data-flow fixture) | `Java-25/` | Lint + coverage; ba-dua kept for DU metrics |

## Version-specific rules from Excel

- **Do not treat Java 21 as a stand-in for all versions.** Fixtures are duplicated per JDK so Testable can bind `jdk_version` in each `trigger.yaml`.
- **Java 25** Excel rows only name Checkstyle and JaCoCo. PIT/PMD/CK/SpotBugs/OWASP were not added for 25.
- **Java 17** Excel does not list Checkstyle; the Golden Repo also had no `Java-17/Checkstyle` folder. None was created.
- **Java 8** Excel does not list CK / Checkstyle / SpotBugs, but those folders already existed and were left in place.

## How Testable should bind versions

```
Java Version
  → folder Java-<N>
    → tool fixture (trigger.yaml jdk_version)
      → run script / Maven
        → evidence (XML, violations, jacoco.xml, git log)
```

`supported-versions.json` at the repo root lists `8, 11, 17, 21, 25` for automation.
