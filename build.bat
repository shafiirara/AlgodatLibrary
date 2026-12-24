@echo off
rem Kompilasi, uji, lalu buat JAR. Jalankan: .\build.bat
setlocal
cd /d "%~dp0"
if exist out rmdir /s /q out
javac --release 17 -encoding UTF-8 -Xlint:all -d out\classes src\rakit\list\*.java src\rakit\stack\*.java src\rakit\queue\*.java src\rakit\sort\*.java src\rakit\tree\*.java src\rakit\graph\*.java src\rakit\demo\*.java src\rakit\test\*.java || exit /b 1
java -cp out\classes rakit.test.TestAll || exit /b 1

rem Sebagian pemasang JDK tidak memasukkan jar ke PATH, jadi dicari lewat lokasi java.
set "JAR=jar"
where jar >nul 2>nul && goto package
for /f "tokens=1* delims==" %%a in ('java -XshowSettings:properties -version 2^>^&1 ^| findstr /c:"java.home"') do set "JDK=%%b"
set "JAR=%JDK:~1%\bin\jar.exe"

:package
"%JAR%" --create --file out\algodat-library.jar --main-class rakit.demo.Demo -C out\classes . || exit /b 1
echo Selesai: out\algodat-library.jar
