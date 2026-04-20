@echo off
REM Script to build and run the Airline Management System on Windows
echo ==========================================
echo   Airline Management System - Launcher
echo ==========================================
echo.

echo [1/3] Compiling Java files...
if not exist "build\classes" mkdir build\classes
javac -d build\classes src\airlinemanagementsystem\*.java
if %errorlevel% neq 0 (
    echo.
    echo ERROR: Compilation failed! Make sure Java JDK is installed.
    echo Download from: https://adoptium.net/
    pause
    exit /b 1
)

echo [2/3] Copying resources...
xcopy /E /I /Y src\airlinemanagementsystem\icons build\classes\airlinemanagementsystem\icons >nul 2>&1

echo [3/3] Starting Application...
echo.
java -cp build\classes airlinemanagementsystem.Login
