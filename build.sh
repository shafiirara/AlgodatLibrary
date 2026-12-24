#!/usr/bin/env bash
# Kompilasi, uji, lalu buat JAR. Jalankan dari folder proyek: ./build.sh
set -euo pipefail
cd "$(dirname "$0")"

rm -rf out
javac --release 17 -encoding UTF-8 -Xlint:all -d out/main \
    src/rakit/*/*.java demo/rakit/demo/*.java
javac --release 17 -encoding UTF-8 -Xlint:all -cp out/main -d out/test \
    test/rakit/test/*.java bench/rakit/bench/*.java

java -cp out/main:out/test rakit.test.TestAll

jar --create --file out/rakit-ds-1.0.0.jar --main-class rakit.demo.Demo -C out/main .
echo "Selesai: out/rakit-ds-1.0.0.jar"
