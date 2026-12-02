@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -encoding UTF-8 -d out src\capacete\*.java || exit /b 1
chcp 65001 >nul
java -Dfile.encoding=UTF-8 -cp out capacete.Main %*
