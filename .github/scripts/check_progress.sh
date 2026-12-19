#!/usr/bin/env bash
set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="$(cd "$SCRIPT_DIR/../.." && pwd)"
STEP_FILE="$REPO_ROOT/.github/current_step.txt"
STEPS_DIR="$REPO_ROOT/.github/steps"
README_FILE="$REPO_ROOT/README.md"

cd "$REPO_ROOT"

CURRENT_STEP="1"
if [ -f "$STEP_FILE" ]; then
  CURRENT_STEP=$(tr -d '[:space:]' < "$STEP_FILE")
fi

BRANCH_NAME="${GITHUB_REF_NAME:-$(git rev-parse --abbrev-ref HEAD 2>/dev/null || echo main)}"

echo "============================================================"
echo "🤖 CCD Week 8 Evaluator — Full Java REST API on AWS EB"
echo "   Current Step: $CURRENT_STEP | Branch: $BRANCH_NAME"
echo "============================================================"

ADVANCED=false
NEXT_STEP=""

if [ "$CURRENT_STEP" = "1" ]; then
  echo "🔍 Evaluating Step 1: GET /api/{operation} Endpoints..."
  if mvn -f calculator-api/pom.xml -B test -Dtest=Step1CoreApiTest; then
    echo "✅ Step 1 tests passed!"
    if [ "$BRANCH_NAME" = "main" ]; then
      echo "2" > "$STEP_FILE"
      cp "$STEPS_DIR/step-2.md" "$README_FILE"
      ADVANCED=true
      NEXT_STEP="Step 2: POST /api/calculate & History"
    else
      echo "ℹ️  Passed on '$BRANCH_NAME'. Merge into 'main' and push to unlock Step 2."
    fi
  else
    echo "❌ Step 1 tests failed."
    exit 1
  fi

elif [ "$CURRENT_STEP" = "2" ]; then
  echo "🔍 Evaluating Step 2: Full REST API & RestApiClient..."
  if mvn -f calculator-api/pom.xml -B test && javac -d /tmp/w8-client calculator-client/src/RestApiClient.java; then
    echo "✅ Step 2 checks passed!"
    if [ "$BRANCH_NAME" = "main" ]; then
      echo "3" > "$STEP_FILE"
      cp "$STEPS_DIR/step-3.md" "$README_FILE"
      ADVANCED=true
      NEXT_STEP="Step 3: Deploy API to AWS Elastic Beanstalk"
    else
      echo "ℹ️  Passed on '$BRANCH_NAME'. Merge into 'main' and push to unlock Step 3."
    fi
  else
    echo "❌ Step 2 tests or RestApiClient compile failed."
    exit 1
  fi

elif [ "$CURRENT_STEP" = "3" ]; then
  echo "🔍 Evaluating Step 3: AWS Deployment Evidence..."
  mvn -f calculator-api/pom.xml -B test
  javac -d /tmp/w8-client calculator-client/src/RestApiClient.java
  if [ ! -f "AWS_DEPLOYMENT.md" ] || grep -qi "TODO" AWS_DEPLOYMENT.md; then
    echo "❌ Please replace all TODO placeholders in AWS_DEPLOYMENT.md."
    exit 1
  fi
  if [ "$(wc -l < AWS_DEPLOYMENT.md)" -lt 12 ]; then
    echo "❌ AWS_DEPLOYMENT.md looks incomplete."
    exit 1
  fi
  echo "✅ Step 3 verified!"
  if [ "$BRANCH_NAME" = "main" ]; then
    echo "completed" > "$STEP_FILE"
    cp "$STEPS_DIR/completed.md" "$README_FILE"
    ADVANCED=true
    NEXT_STEP="Exercise Completed"
  fi

else
  echo "🎉 Lab already completed. Verifying..."
  mvn -f calculator-api/pom.xml -B test
  javac -d /tmp/w8-client calculator-client/src/RestApiClient.java
fi

if [ "$ADVANCED" = "true" ]; then
  git config user.name "github-actions[bot]"
  git config user.email "github-actions[bot]@users.noreply.github.com"
  git add "$README_FILE" "$STEP_FILE"
  git commit -m "🤖 [CCD Lab] Advance to $NEXT_STEP [skip ci]"
  git push origin main
  echo "✅ Advanced to: $NEXT_STEP"
fi
