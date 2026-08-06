#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")" && pwd)"
cd "$ROOT"
mvn test jacoco:report
radon cc GradeCalculator.java 2>/dev/null || echo "(complexity reported via JaCoCo's own CC column)"
