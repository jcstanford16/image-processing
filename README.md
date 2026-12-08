# Image Processing Benchmarks
This repository contains the code for a COMP 2210 Honors Project at Auburn University. 

The project compares BoofCV (Java) and scikit-image (Python) on both an x86_64 laptop and an ARM Raspberry Pi 4.
The image operations tested are color to grayscale conversion, Gaussian blur, rotation (180 degrees), resizing (by a factor of 0.5) and flipping horizontally.

## Repository Structure
- java-benchmarking/ - Contains the Java implementation using BoofCV 1.5.0 (managed with Gradle) and the output images from the test
- python-benchmarking/ - Contains the Python implementation using scikit-image/NumPy and the output images from the test
- run_processors.sh - Bash script that runs both benchmark suites

## Prerequisites
- Java 21
- Python 3 with scikit-image and NumPy (Miniconda was used to manage the laptop runs, while Miniforge was used to manage the Pi runs)
- Bash to run the benchmarking suite

## How to Run
```bash
chmod +x run_processors.sh
./run_processors.sh
```

Images are saved in the corresponding language folders, with new images replacing the old ones if old ones are left there

## Summary of Results
- BoofCV averaged 11x faster than scikit-image overall, although the Python code was much shorter and simpler
- The laptop averaged 5x faster than the Raspberry Pi
- The images produced from each device in each language looked identical to the naked eye, although no doubt there are some pixel-level differences
