@echo off
REM Hotel Reservation System - Web Application Launcher
echo ========================================
echo   Hotel Reservation System - Web App
echo ========================================
echo.

REM Check if JDK is available
where javac >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Java compiler (javac) not found!
    echo.
    echo Please install JDK:
    echo 1. Download JDK from: https://www.oracle.com/java/technologies/downloads/
    echo 2. Install JDK
    echo 3. Add JDK bin folder to PATH
    echo 4. Restart terminal and try again
    echo.
    pause
    exit /b 1
)

echo [1/4] Cleaning previous build...
if exist bin rmdir /s /q bin
mkdir bin

echo [2/4] Compiling Java source files...
javac -d bin -cp "lib/*" src\com\hotel\*.java src\com\hotel\factory\*.java src\com\hotel\strategy\*.java src\com\hotel\persistence\*.java src\com\hotel\exceptions\*.java src\com\hotel\manager\*.java api\*.java
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Compilation failed!
    pause
    exit /b 1
)

echo [3/4] Compilation successful!
echo [4/4] Starting web server on http://localhost:8080
echo.
echo ========================================
echo   Server is running!
echo   Open your browser to: http://localhost:8080
echo   Press Ctrl+C to stop the server
echo ========================================
echo.

REM Start the API server
java -cp bin HotelAPIServer

pause
