@echo off
REM Hotel Reservation System - Build and Run Script
REM Batch script for Windows

echo ========================================
echo    Hotel Reservation System - Build
echo ========================================
echo.

REM Create bin directory if it doesn't exist
if not exist "bin" (
    mkdir bin
    echo [+] Created 'bin' directory
)

REM Compile all Java files
echo [*] Compiling Java source files...

REM Compile model package
javac -d bin -encoding UTF-8 src\model\*.java
if errorlevel 1 goto compileerror

REM Compile factory package
javac -cp bin -d bin -encoding UTF-8 src\factory\*.java
if errorlevel 1 goto compileerror

REM Compile strategy package
javac -cp bin -d bin -encoding UTF-8 src\strategy\*.java
if errorlevel 1 goto compileerror

REM Compile persistence package
javac -cp bin -d bin -encoding UTF-8 src\persistence\*.java
if errorlevel 1 goto compileerror

REM Compile manager package
javac -cp bin -d bin -encoding UTF-8 src\manager\*.java
if errorlevel 1 goto compileerror

REM Compile Main class
javac -cp bin -d bin -encoding UTF-8 src\Main.java
if errorlevel 1 goto compileerror

echo [+] Compilation successful!
echo.

REM Ask to run
set /p run="Do you want to run the application? (y/n): "

if /i "%run%"=="y" (
    echo.
    echo ========================================
    echo    Running Hotel Reservation System
    echo ========================================
    echo.
    
    REM Run the application
    java -cp bin Main
)

goto end

:compileerror
echo [!] Compilation failed. Please check the errors above.
exit /b 1

:end
echo.
echo ========================================
echo Build script completed!
echo ========================================
pause
