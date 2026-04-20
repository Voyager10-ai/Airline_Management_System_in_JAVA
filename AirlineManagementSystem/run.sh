#!/bin/bash
# ==========================================
#   Airline Management System - Launcher
# ==========================================

# Auto-detect Java
if command -v javac &> /dev/null; then
    JAVAC="javac"
    JAVA="java"
elif [ -f "/opt/homebrew/opt/openjdk/bin/javac" ]; then
    JAVAC="/opt/homebrew/opt/openjdk/bin/javac"
    JAVA="/opt/homebrew/opt/openjdk/bin/java"
elif [ -f "/usr/lib/jvm/java-17-openjdk-amd64/bin/javac" ]; then
    JAVAC="/usr/lib/jvm/java-17-openjdk-amd64/bin/javac"
    JAVA="/usr/lib/jvm/java-17-openjdk-amd64/bin/java"
else
    echo "ERROR: Java JDK not found!"
    echo "Please install Java JDK 17+ from: https://adoptium.net/"
    exit 1
fi

# Navigate to project directory
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$SCRIPT_DIR"

echo "=========================================="
echo "  Airline Management System - Launcher"
echo "=========================================="
echo ""

echo "[1/3] Compiling Java files..."
mkdir -p build/classes
$JAVAC -d build/classes src/airlinemanagementsystem/*.java

if [ $? -ne 0 ]; then
    echo ""
    echo "ERROR: Compilation failed!"
    exit 1
fi

echo "[2/3] Copying resources..."
cp -r src/airlinemanagementsystem/icons build/classes/airlinemanagementsystem/

echo "[3/3] Starting Application..."
echo ""
$JAVA -cp build/classes airlinemanagementsystem.Login
