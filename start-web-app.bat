@echo off
REM Hotel Reservation System - Web Application Startup Script

echo ========================================
echo   Hotel Reservation System
echo   Starting Web Application...
echo ========================================
echo.

REM Run PowerShell script
powershell.exe -ExecutionPolicy Bypass -File "%~dp0start-web-app.ps1"

