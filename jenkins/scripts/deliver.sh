#!/usr/bin/env bash
set -euo pipefail

TEST_NUMBER="${1:-2}"

echo 'The following Maven command installs your Maven-built Java application'
echo 'into the local Maven repository.'
set -x
mvn jar:jar install:install help:evaluate -Dexpression=project.name
set +x

echo 'Extracting the <name/> and <version/> of the project (pom.xml).'
set -x
NAME=$(mvn -q -DforceStdout help:evaluate -Dexpression=project.name)
VERSION=$(mvn -q -DforceStdout help:evaluate -Dexpression=project.version)
set +x

echo "Resultado(Test${TEST_NUMBER})"
set -x
java -jar "target/${NAME}-${VERSION}.jar" --test "${TEST_NUMBER}"
set +x
