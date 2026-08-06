#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")" && pwd)"
cd "$ROOT"
java -jar ba-dua-agent.jar -cp . -o dua-report.ser fixture.DuSampleTest
java -jar ba-dua-report.jar -i dua-report.ser -o dua-report.csv
