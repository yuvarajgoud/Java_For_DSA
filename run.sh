#!/bin/bash
javac -d bin "$1"
java -cp bin "${1%.java}"