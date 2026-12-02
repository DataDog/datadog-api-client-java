#!/usr/bin/env bash
# Install packages/core, then build every other split package under packages/ on its own against that core.
# Extra arguments go to every Maven call, such as -Dmaven.repo.local=/tmp/m2 or -o.
set -euo pipefail
shopt -s nullglob

cd "$(dirname "$0")/.."

poms=(packages/*/pom.xml)
if [ ${#poms[@]} -eq 0 ]; then
    echo "No packages to check"
    exit 0
fi
if [ ! -f packages/core/pom.xml ]; then
    echo "packages/core/pom.xml is missing"
    exit 1
fi

mvn=(mvn -B -q --no-transfer-progress "$@")

echo "Installing packages/core"
"${mvn[@]}" -f packages/core/pom.xml install

built=1
failed=()
for pom in "${poms[@]}"; do
    dir=$(dirname "$pom")
    [ "$dir" = packages/core ] && continue
    echo "Building $dir"
    if "${mvn[@]}" -f "$pom" package; then
        built=$((built + 1))
    else
        failed+=("$dir")
    fi
done

echo "Built $built of ${#poms[@]} packages"
if [ ${#failed[@]} -ne 0 ]; then
    printf 'Failed: %s\n' "${failed[@]}"
    exit 1
fi
