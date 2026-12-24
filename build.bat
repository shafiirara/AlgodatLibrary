@echo off
rem Kompilasi, uji, lalu buat JAR. Jalankan dari folder proyek: .\build.bat
setlocal
cd /d "%~dp0"

if exist out rmdir /s /q out
javac --release 17 -encoding UTF-8 -Xlint:all -d out\main src\rakit\list\*.java src\rakit\stack\*.java src\rakit\queue\*.java src\rakit\sort\*.java src\rakit\tree\*.java src\rakit\heap\*.java src\rakit\graph\*.java demo\rakit\demo\*.java || exit /b 1
javac --release 17 -encoding UTF-8 -Xlint:all -cp out\main -d out\test test\rakit\test\*.java bench\rakit\bench\*.java || exit /b 1

java -cp "out\main;out\test" rakit.test.TestAll || exit /b 1

jar --create --file out\rakit-ds-1.0.0.jar --main-class rakit.demo.Demo -C out\main . || exit /b 1
echo Selesai: out\rakit-ds-1.0.0.jar
