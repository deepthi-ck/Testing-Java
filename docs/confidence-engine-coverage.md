# Confidence Engine coverage

```
Excel (103 metrics + Java version matrix)
  → Tool (CK, PMD, CPD, Checkstyle, SpotBugs, OWASP, JaCoCo, PIT, Git, ba-dua)
    → Strategy / classification / L5 metric
      → Java version folder (8 / 11 / 17 / 21 / 25)
        → Golden Repo source (unchanged fixtures)
          → Modification (docs + Maven test wiring only)
            → Testable execution (trigger.yaml)
              → Evidence (jacoco.xml, PMD/CPD/Checkstyle/SpotBugs output, OWASP report, git log)
                → Confidence object
                  → Confidence Engine PASS / FAIL
```

This repository does **not** hard-code Confidence Engine scores, rewrite database rows, or claim PASS without a Testable run.

Connect **https://github.com/deepthi-ck/Testing-Java** at https://staging-frontend.testable.cloud/confidence-engine and use the live result.

See [metric-coverage.md](metric-coverage.md) for the 103-row Excel → fixture map and [testable-execution.md](testable-execution.md) for the runbook.
