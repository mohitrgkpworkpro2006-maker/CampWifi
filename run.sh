#!/usr/bin/env bash
set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

JAR="lib/mysql-connector-j-26.7.0.jar"

echo "Compiling..."
javac -cp "$JAR" -d . *.java

echo "Launching Campus Wi-Fi & Deadzone Mapper..."
java -cp ".:$JAR" LoginPage
