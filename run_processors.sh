#!/bin/bash

echo "~~~~~~~~~~~~~~"
echo "Java Processor"
echo "~~~~~~~~~~~~~~"
cd /home/jcolestanford/image-processing/java-benchmarking/
./gradlew run

echo ""
echo ""

echo "~~~~~~~~~~~~~~~~"
echo "Python Processor"
echo "~~~~~~~~~~~~~~~~"
cd /home/jcolestanford/image-processing/python-benchmarking/
/home/jcolestanford/miniconda3/envs/cv_bench/bin/python PythonProcessor.py