# Metric coverage (103 Java metrics)

Source of truth: `Testable_Strategy_Metrics_Mapping_v0.2.xlsx` and the Java columns of `Testable_Language_Version_Matrix_Verbatim_Fixed.xlsx` (Metric Derivation & Proof sheet).

This repository is the cloned Golden Repo `java` branch. Evidence is the **existing fixture source**, not newly invented metric classes.

`Java-<N>` means the fixture exists for the Excel-supported versions that include that tool (see [version-compatibility.md](version-compatibility.md)). Extra Golden Repo fixtures that the Excel does not list for a version were **kept**, not deleted.

| # | Testing Type (L2) | Technique (L3) | Classification (L4) | Metric (L5) | Java tool (Excel) | Existing evidence | Required modification |
|---|-------------------|----------------|---------------------|-------------|-------------------|-------------------|----------------------|
| 1 | Structural Analysis | Cyclomatic Complexity | Static Analysis Metric | Execution Path Integrity | CK | Java-<N>/CK/OrderService.java | None — Golden Repo fixture reused |
| 2 | Structural Analysis | Cyclomatic Complexity | Decision Coverage | Decision Outcome Verification | CK | Java-<N>/CK/OrderService.java | None — Golden Repo fixture reused |
| 3 | Structural Analysis | Cyclomatic Complexity | Condition Coverage | Logical Sub-expression Validation | CK | Java-<N>/CK/OrderService.java | None — Golden Repo fixture reused |
| 4 | Structural Analysis | Cyclomatic Complexity | Logic Coverage Metric | Total Logical Combinatorial Coverage | CK | Java-<N>/CK/OrderService.java | None — Golden Repo fixture reused |
| 5 | Structural Analysis | Cyclomatic Complexity | Maintainability Analysis | Technical Debt Impact | CK | Java-<N>/CK/OrderService.java | None — Golden Repo fixture reused |
| 6 | Structural Analysis | Cyclomatic Complexity | Test Prioritization | QA Resource Allocation | CK | Java-<N>/CK/OrderService.java | None — Golden Repo fixture reused |
| 7 | Readability / Maintainability | Cognitive Complexity | Maintainability Evaluation | Technical Debt Impact | PMD | Java-<N>/PMD/PmdViolations.java | None — Golden Repo fixture reused |
| 8 | Readability / Maintainability | Cognitive Complexity | Testability Analysis | Unit Test Complexity | PMD | Java-<N>/PMD/PmdViolations.java | None — Golden Repo fixture reused |
| 9 | Readability / Maintainability | Cognitive Complexity | Risk Detection | Defect Probability | PMD | Java-<N>/PMD/PmdViolations.java | None — Golden Repo fixture reused |
| 10 | Readability / Maintainability | Cognitive Complexity | Refactoring Guidance | Modularization Opportunity | PMD | Java-<N>/PMD/PmdViolations.java | None — Golden Repo fixture reused |
| 11 | Readability / Maintainability | Cognitive Complexity | Code Review Support | Reviewer Fatigue Factor | PMD | Java-<N>/PMD/PmdViolations.java | None — Golden Repo fixture reused |
| 12 | Readability / Maintainability | Cognitive Complexity | Testing Effort Prioritization | QA Resource Allocation | PMD | Java-<N>/PMD/PmdViolations.java | None — Golden Repo fixture reused |
| 13 | Readability / Maintainability | Cognitive Complexity | Code Understandability Analysis | Human Cognitive Load | PMD | Java-<N>/PMD/PmdViolations.java | None — Golden Repo fixture reused |
| 14 | Code Quality Auditing | Code Duplication | Defect Propagation Risk Detection | Multi-Point Failure Probability | CPD | Java-<N>/CPD/RetailOrderProcessor.java and WholesaleOrderProcessor.java | None — Golden Repo fixture reused |
| 15 | Code Quality Auditing | Code Duplication | Refactoring Identification | Redundancy Localization | CPD | Java-<N>/CPD/RetailOrderProcessor.java and WholesaleOrderProcessor.java | None — Golden Repo fixture reused |
| 16 | Code Quality Auditing | Code Duplication | Code Quality Assessment | Structural Cleanliness Score | CPD | Java-<N>/CPD/RetailOrderProcessor.java and WholesaleOrderProcessor.java | None — Golden Repo fixture reused |
| 17 | Code Quality Auditing | Code Duplication | Test Maintenance Reduction | Test Suite Streamlining | CPD | Java-<N>/CPD/RetailOrderProcessor.java and WholesaleOrderProcessor.java | None — Golden Repo fixture reused |
| 18 | Code Quality Auditing | Code Duplication | Refactoring Opportunity Detection | Abstraction Potential | CPD | Java-<N>/CPD/RetailOrderProcessor.java and WholesaleOrderProcessor.java | None — Golden Repo fixture reused |
| 19 | Code Quality Auditing | Code Duplication | Risk-Based Testing Prioritization | Regression Focus Mapping | CPD | Java-<N>/CPD/RetailOrderProcessor.java and WholesaleOrderProcessor.java | None — Golden Repo fixture reused |
| 20 | Code Quality Auditing | Code Duplication | Maintainability Testing | Synchronization Verification | CPD | Java-<N>/CPD/RetailOrderProcessor.java and WholesaleOrderProcessor.java | None — Golden Repo fixture reused |
| 21 | Static Code Analysis | Lint / Rule Violations | Rule Detection Test | Violation Density per KLOC | Checkstyle | Java-<N>/Checkstyle/LintViolations.java | None — Golden Repo fixture reused |
| 22 | Static Code Analysis | Lint / Rule Violations | Unused Variable Detection | Resource Waste Identification | Checkstyle | Java-<N>/Checkstyle/LintViolations.java | None — Golden Repo fixture reused |
| 23 | Static Code Analysis | Lint / Rule Violations | Naming Convention Validation | Semantic Consistency Score | Checkstyle | Java-<N>/Checkstyle/LintViolations.java | None — Golden Repo fixture reused |
| 24 | Static Code Analysis | Lint / Rule Violations | Code Style Rule Validation | Syntactic Uniformity Score | Checkstyle | Java-<N>/Checkstyle/LintViolations.java | None — Golden Repo fixture reused |
| 25 | Static Code Analysis | Lint / Rule Violations | Complexity Rule Detection | Structural Threshold Monitoring | Checkstyle | Java-<N>/Checkstyle/LintViolations.java | None — Golden Repo fixture reused |
| 26 | Static Code Analysis | Lint / Rule Violations | Rule Severity Classification | Impact Prioritization | Checkstyle | Java-<N>/Checkstyle/LintViolations.java | None — Golden Repo fixture reused |
| 27 | Static Code Analysis | Lint / Rule Violations | Multiple Violations Detection | Aggregated Risk Assessment | Checkstyle | Java-<N>/Checkstyle/LintViolations.java | None — Golden Repo fixture reused |
| 28 | Static Code Analysis | Lint / Rule Violations | False Positive Prevention | Accuracy Tuning | Checkstyle | Java-<N>/Checkstyle/LintViolations.java | None — Golden Repo fixture reused |
| 29 | Static Code Analysis | Lint / Rule Violations | Custom Rule Validation | Project-Specific Enforcement | Checkstyle | Java-<N>/Checkstyle/LintViolations.java | None — Golden Repo fixture reused |
| 30 | Static Code Analysis | Lint / Rule Violations | Configuration File Handling | Environment Standardization | Checkstyle | Java-<N>/Checkstyle/LintViolations.java | None — Golden Repo fixture reused |
| 31 | Static Code Analysis | Lint / Rule Violations | CI/CD Integration Validation | Automated Gatekeeping | Checkstyle | Java-<N>/Checkstyle/LintViolations.java | None — Golden Repo fixture reused |
| 32 | Static Code Analysis | Lint / Rule Violations | Violation Reporting Validation | Quality Audit Trail | Checkstyle | Java-<N>/Checkstyle/LintViolations.java | None — Golden Repo fixture reused |
| 33 | Security White-box Testing | Static Vulnerabilities (SAST) | Secure Coding Validation | Best Practice Compliance | spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 34 | Security White-box Testing | Static Vulnerabilities (SAST) | Input Validation Testing | Entry Point Sanitization | spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 35 | Security White-box Testing | Static Vulnerabilities (SAST) | Data Flow Security Analysis | Sensitive Information Tracking | spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 36 | Security White-box Testing | Static Vulnerabilities (SAST) | Authentication & Authorization Weakness Detection | Access Control Verification | spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 37 | Security White-box Testing | Static Vulnerabilities (SAST) | Dependency & Library Vulnerability Detection | Supply Chain Security | spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 38 | Security White-box Testing | Static Vulnerabilities (SAST) | Compliance & Security Standard Validation | Regulatory Alignment | spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 39 | Security White-box Testing | Static Vulnerabilities (SAST) | Security Vulnerability Detection | Exploit Surface Identification | spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 40 | Security White-box Testing | Dependency Risk (SCA) | Transitive Dependency Analysis | Hidden Relationship Mapping | OWASP Dependency- Check 10.0.4 | Java-<N>/OWASP-Dependency-Check/pom.xml | None — Golden Repo fixture reused |
| 41 | Security White-box Testing | Dependency Risk (SCA) | License Compliance Testing | Legal Risk Validation | OWASP Dependency- Check 10.0.5 | Java-<N>/OWASP-Dependency-Check/pom.xml | None — Golden Repo fixture reused |
| 42 | Security White-box Testing | Dependency Risk (SCA) | Supply Chain Security Analysis | Trust Integrity Verification | OWASP Dependency- Check 10.0.6 | Java-<N>/OWASP-Dependency-Check/pom.xml | None — Golden Repo fixture reused |
| 43 | Security White-box Testing | Dependency Risk (SCA) | Dependency Health Monitoring | Community Vitality Tracking | OWASP Dependency- Check 10.0.7 | Java-<N>/OWASP-Dependency-Check/pom.xml | None — Golden Repo fixture reused |
| 44 | Security White-box Testing | Dependency Risk (SCA) | Risk Prioritization | Mitigation Effort Ranking | OWASP Dependency- Check 10.0.8 | Java-<N>/OWASP-Dependency-Check/pom.xml | None — Golden Repo fixture reused |
| 45 | Security White-box Testing | Dependency Risk (SCA) | Continuous Dependency Monitoring | Real-Time Alerting | OWASP Dependency- Check 10.0.9 | Java-<N>/OWASP-Dependency-Check/pom.xml | None — Golden Repo fixture reused |
| 46 | Security White-box Testing | Dependency Risk (SCA) | Vulnerability Dependency Detection | Known CVE Count | OWASP Dependency- Check 10.0.10 | Java-<N>/OWASP-Dependency-Check/pom.xml | None — Golden Repo fixture reused |
| 47 | Security White-box Testing | Dependency Risk (SCA) | Outdated Dependency Detection | Version Lag Assessment | OWASP Dependency- Check 10.0.11 | Java-<N>/OWASP-Dependency-Check/pom.xml | None — Golden Repo fixture reused |
| 48 | Control Flow Testing | Statement Coverage | Unit Testing Support | Test Case Granularity | Spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 49 | Control Flow Testing | Statement Coverage | Dead Code Detection | Unreachable Logic Identification | Spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 50 | Control Flow Testing | Statement Coverage | Test Completeness Evaluation | Coverage Gap Analysis | Spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 51 | Control Flow Testing | Statement Coverage | Basic Logic Validation | Surface-Level Correctness | Spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 52 | Control Flow Testing | Statement Coverage | Code Execution Verification | Statement Coverage % | Spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 53 | Control Flow Testing | Branch Coverage | Conditional Logic Testing | Boolean Accuracy Check | Spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 54 | Control Flow Testing | Branch Coverage | Control Flow Validation | Sequence Integrity Mapping | Spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 55 | Control Flow Testing | Branch Coverage | Loop Condition Testing | Iteration Boundary Verification | Spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 56 | Control Flow Testing | Branch Coverage | Edge Case Detection | Boundary Failure Identification | Spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 57 | Control Flow Testing | Branch Coverage | Logic Error Detection | Branch Misdirection Discovery | Spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 58 | Control Flow Testing | Branch Coverage | Test Case Completeness | Decision Coverage Gap Analysis | Spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 59 | Control Flow Testing | Branch Coverage | Decision Outcome Verification | Branch Coverage % | Spotbugs | Java-<N>/SpotBugs/BugPattern.java | None — Golden Repo fixture reused |
| 60 | Control Flow Testing | Path Coverage | Path Execution Tracking | Retrieving data. Wait a few seconds and try to cut or copy again. | Jacoco | Java-<N>/JaCoCo/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 61 | Control Flow Testing | Path Coverage | Complete Coverage Path Verification | Full Logic Validation | Jacoco | Java-<N>/JaCoCo/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 62 | Control Flow Testing | Path Coverage | Partial Path Coverage Detection | Gap Identification | Jacoco | Java-<N>/JaCoCo/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 63 | Control Flow Testing | Path Coverage | Nested Condition Path Testing | Deep Logic Probing | Jacoco | Java-<N>/JaCoCo/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 64 | Control Flow Testing | Path Coverage | Loop Path Detection | Iterative Route Analysis | Jacoco | Java-<N>/JaCoCo/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 65 | Control Flow Testing | Path Coverage | Unreachable Path Detection | Ghost Code Discovery | Jacoco | Java-<N>/JaCoCo/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 66 | Control Flow Testing | Path Coverage | Exception Path Handling | Error Flow Verification | Jacoco | Java-<N>/JaCoCo/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 67 | Control Flow Testing | Path Coverage | Multi-Function Path Tracking | Cross-Component Mapping | Jacoco | Java-<N>/JaCoCo/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 68 | Control Flow Testing | Path Coverage | CI/CD Integration Test | Automated Quality Enforcement | Jacoco | Java-<N>/JaCoCo/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 69 | Control Flow Testing | Path Coverage | Path Detection Testing | Path Coverage % | Jacoco | Java-<N>/JaCoCo/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 70 | Mutation Testing | Mutation Score | Fault Detection Capability | Logic Error Sensitivity | PIT | Java-<N>/PIT/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 71 | Mutation Testing | Mutation Score | Test Coverage Quality Validation | Test Rigor Assessment | PIT | Java-<N>/PIT/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 72 | Mutation Testing | Mutation Score | Test Case Improvement Identification | Weak Spot Localization | PIT | Java-<N>/PIT/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 73 | Mutation Testing | Mutation Score | Edge Case Detection | Boundary Mutant Analysis | PIT | Java-<N>/PIT/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 74 | Mutation Testing | Mutation Score | Fault Detection Capability | Logic Error Sensitivity | PIT | Java-<N>/PIT/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 75 | Mutation Testing | Mutation Score | Test Coverage Quality Validation | Test Rigor Assessment | PIT | Java-<N>/PIT/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 76 | Mutation Testing | Mutation Score | Fault Detection Capability | Logic Error Sensitivity | PIT | Java-<N>/PIT/Calculator.java + CalculatorTest.java | None — Golden Repo fixture reused |
| 77 | Test Regression/Coverage Analysis | Coverage Delta | Regression Testing Monitoring | Coverage Delta % | JaCoCo XML + optional baseline XML; OR diff-coverage-maven-plugin / gw-kit delta-coverage (Gradle) | Java-8/diff-cover, Java-11/diff-cover, Java-17/21 JaCoCo-metrics-composite | None — Golden Repo fixture reused |
| 78 | Test Regression/Coverage Analysis | Coverage Delta | Test Suite Effectiveness Tracking | Discovery Power Assessment | JaCoCo + Git + diff-coverage plugin (recommended); JaCoCo alone for whole-project LINE% | Java-8/diff-cover, Java-11/diff-cover, Java-17/Git, Java-21/Git, JaCoCo XML | None — Golden Repo fixture reused |
| 79 | Test Regression/Coverage Analysis | Coverage Delta | CI/CD Quality Gate Enforcement | Deployment Readiness Guard | JaCoCo (jacoco:check thresholds) + CI comparing XML or Sonar new-code metrics | Java-<N>/JaCoCo plus composites where present | None — Golden Repo fixture reused |
| 80 | Test Regression/Coverage Analysis | Coverage Delta | Change Impact Analysis | Ripple Effect Mapping | JaCoCo package counters in jacoco.xml | Java-<N>/JaCoCo plus composites where present | None — Golden Repo fixture reused |
| 81 | Test Regression/Coverage Analysis | Coverage Delta | New Code Testing Validation | Fresh Logic Proofing | Git + JaCoCo line table + diff-coverage / Sonar | Java-8/diff-cover, Java-11/diff-cover, Java-17/Git, Java-21/Git, JaCoCo XML | None — Golden Repo fixture reused |
| 82 | Test Regression/Coverage Analysis | Coverage Delta | Quality Improvement Measurement | Structural Health Benchmarking | JaCoCo jacoco.xml (root + package counters) | Java-<N>/JaCoCo plus composites where present | None — Golden Repo fixture reused |
| 83 | Data Flow Testing | All Definition Coverage | Variable Definition Detection | All-Defs Coverage % | Static DU (ASM-DefUse / Spoon / ba-dua) + JaCoCo execution witness — NOT JaCoCo alone | Java-17/21/Static-DU-JaCoCo-composite, Java-25/ba-dua | None — Golden Repo fixture reused |
| 84 | Data Flow Testing | All Definition Coverage | Definition-Use Mapping | Data Path Correlation | Static DU graph + JaCoCo line/branch (mb,cb) + optional ba-dua | Java-17/21/Static-DU-JaCoCo-composite, Java-25/ba-dua | None — Golden Repo fixture reused |
| 85 | Data Flow Testing | All Definition Coverage | Coverage Measurement | DU-Path Validation | Static DU-path enumeration + JaCoCo | Java-17/21/Static-DU-JaCoCo-composite, Java-25/ba-dua | None — Golden Repo fixture reused |
| 86 | Data Flow Testing | All Definition Coverage | Uncovered Definition Detection | Dead Data Identification | Static DU + JaCoCo ghost lines (mi>0, ci=0) | Java-17/21/Static-DU-JaCoCo-composite, Java-25/ba-dua | None — Golden Repo fixture reused |
| 87 | Data Flow Testing | All Definition Coverage | Edge Case Handling | Null and Boundary Flow Analysis | JaCoCo branch probes + SpotBugs null patterns (NP_*) + optional Checker/NullAway | Java-<N>/JaCoCo plus composites where present | None — Golden Repo fixture reused |
| 88 | Data Flow Testing | All Definition Coverage | Reporting Validation | Audit Trail Verification | JaCoCo report metadata + CI git SHA + tool versions | Java-8/diff-cover, Java-11/diff-cover, Java-17/Git, Java-21/Git, JaCoCo XML | None — Golden Repo fixture reused |
| 89 | Data Flow Testing | All Uses Coverage | Computational Use Detection (C-Use) | Data Processing Validation | JaCoCo jacoco.xml (execution) + static DU / ba-dua for true use sets | Java-17/21/Static-DU-JaCoCo-composite, Java-25/ba-dua | None — Golden Repo fixture reused |
| 90 | Data Flow Testing | All Uses Coverage | Predicate Use Detection (P-Use) | Logic Influence Assessment | JaCoCo BRANCH + line mb/cb | Java-<N>/JaCoCo plus composites where present | None — Golden Repo fixture reused |
| 91 | Data Flow Testing | All Uses Coverage | Definition-Use Pair Identification | Path Correlation Mapping | JaCoCo line + branch probes (CFG path proxy) | Java-<N>/JaCoCo plus composites where present | None — Golden Repo fixture reused |
| 92 | Data Flow Testing | All Uses Coverage | All-Uses Coverage Verification | Comprehensive Data Proofing | JaCoCo LINE + BRANCH + INSTRUCTION rollups | Java-<N>/JaCoCo plus composites where present | None — Golden Repo fixture reused |
| 93 | Data Flow Testing | All Uses Coverage | Partial Uses Coverage Detection | Data Flow Gap Analysis | JaCoCo ghost lines + high-mi partial lines | Java-<N>/JaCoCo plus composites where present | None — Golden Repo fixture reused |
| 94 | Data Flow Testing | All Uses Coverage | Multiple Definitions Handling | Ambiguity Resolution | JaCoCo branch probes mb/cb | Java-<N>/JaCoCo plus composites where present | None — Golden Repo fixture reused |
| 95 | Data Flow Testing | All Uses Coverage | Cross-Function Use Detection | Inter-procedural Tracking | JaCoCo method/class LINE counters + call-stack tests (manual/IT) | Java-<N>/JaCoCo plus composites where present | None — Golden Repo fixture reused |
| 96 | Data Flow Testing | All Uses Coverage | Unreachable Use Detection | Ghost Use Identification | JaCoCo ghost lines (mi>0, ci=0) + static use map | Java-<N>/JaCoCo plus composites where present | None — Golden Repo fixture reused |
| 97 | Data Flow Testing | All Uses Coverage | Coverage Reporting Validation | Data Integrity Audit | JaCoCo sessioninfo + report metadata + CI SHA (external) | Java-<N>/JaCoCo plus composites where present | None — Golden Repo fixture reused |
| 98 | Data Flow Testing | All Uses Coverage | Variable Use Detection | All-Uses Coverage % | Static DU / ba-dua (/U/) + JaCoCo execution witness | Java-17/21/Static-DU-JaCoCo-composite, Java-25/ba-dua | None — Golden Repo fixture reused |
| 99 | Development Process Analysis | Code Churn | Risk-Based Testing Prioritization | Code Churn Score | Git (log, numstat) + documented composite proxy | Java-8/PyDriller, Java-11/PyDriller, Java-17/Git, Java-21/Git | None — Golden Repo fixture reused |
| 100 | Development Process Analysis | Code Churn | Regression Testing Focus | Impact-Driven Verification | Git + JaCoCo jacoco.xml (optional) + diff-coverage (recommended) | Java-8/diff-cover, Java-11/diff-cover, Java-17/Git, Java-21/Git, JaCoCo XML | None — Golden Repo fixture reused |
| 101 | Development Process Analysis | Code Churn | Defect Prediction | Fault Probability Modeling | Git history density + optional defect linkage (external) | Java-8/PyDriller, Java-11/PyDriller, Java-17/Git, Java-21/Git | None — Golden Repo fixture reused |
| 102 | Development Process Analysis | Code Churn | Test Case Maintenance Identification | Validation Suite Updates | Git path analysis (test vs main) | Java-8/PyDriller, Java-11/PyDriller, Java-17/Git, Java-21/Git | None — Golden Repo fixture reused |
| 103 | Development Process Analysis | Code Churn | Change Impact Analysis | Side Effect Mapping | Git hotspots + architecture/import tools (manual) | Java-8/PyDriller, Java-11/PyDriller, Java-17/Git, Java-21/Git | None — Golden Repo fixture reused |

## Coverage notes

- Performance Testing (algorithmic complexity, DB queries, memory, concurrency) is **not** one of the 103 Java L5 metrics in the derivation sheet. Nested-branch evidence already exists in `JaCoCo-metrics-composite/GradeCalculator.java`. No synthetic loops were added.
- IaC Security, FERPA/COPPA, and SOC 2 Access Control are **not** in the Java 103-metric Excel mapping. Java SAST is SpotBugs; SCA is OWASP Dependency-Check.
- Java 25 Excel tools are Checkstyle and JaCoCo only. `Java-25/ba-dua` was already in the Golden Repo and was kept.

