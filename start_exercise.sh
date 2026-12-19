#!/usr/bin/env bash
set -e

echo "============================================================"
echo "🚀 Welcome to CCD Week 8: Full Java REST API on AWS EB!"
echo "   Cloud Computing Development (CRN 17561) · Level 6"
echo "============================================================"

CURRENT_BRANCH=$(git rev-parse --abbrev-ref HEAD 2>/dev/null || echo "unknown")
if [ "$CURRENT_BRANCH" = "main" ]; then
  git checkout -b feature/step1-core-rest
  echo "✅ Created and switched to branch: feature/step1-core-rest"
else
  echo "ℹ️  Currently on branch: $CURRENT_BRANCH"
fi

if command -v mvn >/dev/null 2>&1; then
  mvn -f calculator-api/pom.xml test-compile
fi

echo "👉 Open README.md and follow Step 1 instructions!"
