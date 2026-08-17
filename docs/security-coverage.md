# Security coverage

Verified against the Java 103-metric mapping (SAST = SpotBugs, SCA = OWASP Dependency-Check). Types that do not appear on the Java derivation sheet are marked **not applicable** rather than fabricated.

## Static vulnerabilities (SAST) — SpotBugs

| Classification | Evidence | Versions |
|---|---|---|
| Secure coding / input validation / data flow / authz / library / compliance / vulnerability detection | `Java-<N>/SpotBugs/BugPattern.java` (string `==`, possible NPE) | 8, 11, 17, 21 |

## Dependency risk (SCA) — OWASP Dependency-Check

| Classification | Evidence | Versions |
|---|---|---|
| Transitive deps, license, supply chain, health, risk, continuous monitoring, CVE count | `Java-<N>/OWASP-Dependency-Check/pom.xml` intentionally pins `commons-collections:3.2.1` (known CVE, **not a real secret**) | 8, 11, 17, 21 |

Plugin versions 10.0.4–10.0.11 in the Excel map to this same fixture (Golden Repo uses `10.0.4` in the POM).

## IaC security (CIS, open firewall, public storage, unencrypted storage)

**Not in the Java 103-metric Excel mapping.** No Terraform/CloudFormation was added. Adding unused IaC would be fake evidence.

## SOC 2

| Topic | Status |
|---|---|
| Access control (authn/authz APIs) | Not in Java 103-metric Excel mapping. This Golden Repo has no login service; none was invented. |
| Change management | Git history from Golden Repo + GitHub Actions in `.github/workflows/ci.yml` + existing tests. |
| Secrets in repo | No real credentials. OWASP pin is a public CVE version, not a password. SpotBugs/Checkstyle samples are code patterns. |

## Secret and credential scanning

Safe to scan. Do not add GitHub tokens, cloud keys, or production passwords. If a scanner needs a negative test, use an obviously fake value such as `AKIA_NOT_A_REAL_KEY` — none is committed today.
