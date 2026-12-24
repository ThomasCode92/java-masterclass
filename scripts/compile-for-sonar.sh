#!/usr/bin/env bash

# Compile every standalone IntelliJ module into its own output directory so the
# SonarQube Java analyzer has bytecode available. This repo has no build tool,
# and most modules declare a default-package Main class, so a single shared
# output directory would produce duplicate class errors.

set -euo pipefail

cd "$(dirname "$0")/.."

rm -rf build/classes

failed=0
while IFS= read -r src; do
  module="${src%/src}"
  module="${module#./}"
  out="build/classes/${module}"
  mkdir -p "$out"

  echo "Compiling ${module}"
  if ! find "$src" -name '*.java' -print0 | xargs -0 -r javac -d "$out"; then
    echo "WARNING: failed to compile ${module}" >&2
    failed=1
  fi
done < <(find . -type d -name src -not -path './build/*' | sort)

if [ "$failed" -ne 0 ]; then
  echo "Some modules failed to compile; analysis will run with partial bytecode." >&2
fi
