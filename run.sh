#!/usr/bin/env bash
cd "$(dirname "$0")"
mkdir -p out
javac -encoding UTF-8 -d out src/capacete/*.java && java -Dfile.encoding=UTF-8 -cp out capacete.Main
