#!/bin/bash

set -e

if [ $# -ne 0 ]; then
    JAR_FILE="google-java-format.jar"
    if [[ -e $JAR_FILE ]]; then
        find "$@" -name '*.java' -print0 | xargs -0 java -jar $JAR_FILE -i
    else
        docker build -t google-java-format -f Dockerfile.format .
        # packages/ lists more files than fit on one command line, so xargs splits them inside the container.
        docker run --rm -v "${PWD}:/app/src" --workdir /app/src --entrypoint sh google-java-format \
            -c 'find "$@" -name "*.java" -print0 | xargs -0 java -jar /app/google-java-format.jar --replace --set-exit-if-changed' \
            sh "$@"
    fi
fi
