#!/usr/bin/env bash
# Kompilasi, uji, lalu buat JAR. Jalankan: bash build.sh
set -e
cd "$(dirname "$0")"
rm -rf out
javac --release 17 -encoding UTF-8 -Xlint:all -d out/classes src/rakit/*/*.java
java -cp out/classes rakit.test.TestAll
jar --create --file out/algodat-library.jar --main-class rakit.demo.Demo -C out/classes .
echo "Selesai: out/algodat-library.jar"
