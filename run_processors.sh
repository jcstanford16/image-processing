#!/bin/bash
BASE_DIR="$(cd "$(dirname "$0")" && pwd)"

echo "~~~~~~~~~~~~~~"
echo "Java Processor"
echo "~~~~~~~~~~~~~~"
cd $BASE_DIR/java-benchmarking/
./gradlew run

echo ""
echo ""

echo "~~~~~~~~~~~~~~~~"
echo "Python Processor"
echo "~~~~~~~~~~~~~~~~"
cd $BASE_DIR/python-benchmarking/

if [ -f "$HOME/miniconda3/envs/cv_bench/bin/python" ]; then
    "$HOME/miniconda3/envs/cv_bench/bin/python" PythonProcessor.py
elif [ -f "$HOME/miniforge3/envs/cv_bench/bin/python" ]; then
    "$HOME/miniforge3/envs/cv_bench/bin/python" PythonProcessor.py
else
    python3 PythonProcessor.py
fi