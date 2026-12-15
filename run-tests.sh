#!/usr/bin/env bash
# Build the split packages, then run the BDD scenarios under src/test/resources against them.
# Extra arguments go to every Maven call, such as -Dmaven.repo.local=/tmp/m2 or -o.
set -euo pipefail
shopt -s nullglob

cd "$(dirname "$0")"

if [ ! -f package-mapping.json ]; then
    echo "package-mapping.json is missing: generate the packages first"
    exit 1
fi

./scripts/check-packages.sh "$@"

# The first <artifactId> and <version> elements of a package's pom.xml are its own.
first() {
    grep -m 1 -o "<$1>[^<]*</$1>" "$2" | sed "s:</*$1>::g"
}

core_version=$(first version packages/core/pom.xml)
# Only the jar each current pom.xml builds, so jars of older versions or removed packages stay off.
jars=()
for pom in packages/*/pom.xml; do
    dir=$(dirname "$pom")
    [ "$dir" = packages/core ] && continue
    jar="$PWD/$dir/target/$(first artifactId "$pom")-$(first version "$pom").jar"
    if [ ! -f "$jar" ]; then
        echo "$jar is missing"
        exit 1
    fi
    jars+=("$jar")
done
classpath=$(IFS=,; echo "${jars[*]}")

rerun=$([ "${CI:-}" == "true" ] && echo 1 || echo 0)
mvn -B --no-transfer-progress "$@" -f tests/pom.xml test \
    -Dcore.version="$core_version" \
    -Dmaven.test.additionalClasspath="$classpath" \
    -Dsurefire.rerunFailingTestsCount="$rerun"
