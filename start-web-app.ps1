# Hotel Reservation System - Web Application Startup Script
# This script starts both the backend server and React frontend

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Hotel Reservation System" -ForegroundColor Cyan
Write-Host "  Starting Web Application..." -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check if Java is installed
$javaVersion = java -version 2>&1 | Select-Object -First 1
if ($LASTEXITCODE -ne 0) {
    Write-Host "Error: Java is not installed or not in PATH" -ForegroundColor Red
    Write-Host "Please install Java JDK 8 or higher" -ForegroundColor Red
    exit 1
}

Write-Host "Java found: $javaVersion" -ForegroundColor Green

# Check if Node.js is installed
$nodeVersion = node --version 2>&1
if ($LASTEXITCODE -ne 0) {
    Write-Host "Error: Node.js is not installed or not in PATH" -ForegroundColor Red
    Write-Host "Please install Node.js from https://nodejs.org/" -ForegroundColor Red
    exit 1
}

Write-Host "Node.js found: $nodeVersion" -ForegroundColor Green
Write-Host ""

# Step 1: Compile the backend
Write-Host "Step 1: Compiling backend..." -ForegroundColor Yellow
javac -d bin -sourcepath src src/api/HotelAPIServer.java
if ($LASTEXITCODE -ne 0) {
    Write-Host "Error: Failed to compile backend" -ForegroundColor Red
    exit 1
}
Write-Host "Backend compiled successfully!" -ForegroundColor Green
Write-Host ""

# Step 2: Check if node_modules exists for React
if (-not (Test-Path "react-frontend/node_modules")) {
    Write-Host "Step 2: Installing React dependencies..." -ForegroundColor Yellow
    cd react-frontend
    npm install
    if ($LASTEXITCODE -ne 0) {
        Write-Host "Error: Failed to install React dependencies" -ForegroundColor Red
        exit 1
    }
    cd ..
    Write-Host "React dependencies installed successfully!" -ForegroundColor Green
    Write-Host ""
}

# Step 3: Start backend server
Write-Host "Step 3: Starting backend server..." -ForegroundColor Yellow
$backendJob = Start-Job -ScriptBlock {
    Set-Location $using:PWD
    java -cp bin api.HotelAPIServer
}

# Wait a moment for backend to start
Start-Sleep -Seconds 3

# Step 4: Start React frontend
Write-Host "Step 4: Starting React frontend..." -ForegroundColor Yellow
$frontendJob = Start-Job -ScriptBlock {
    Set-Location "$using:PWD/react-frontend"
    npm start
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "  Application Started Successfully!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""
Write-Host "Backend API: http://localhost:8080" -ForegroundColor Cyan
Write-Host "Frontend:    http://localhost:3000" -ForegroundColor Cyan
Write-Host ""
Write-Host "The browser should open automatically." -ForegroundColor Yellow
Write-Host "Press Ctrl+C to stop both servers." -ForegroundColor Yellow
Write-Host ""

# Wait for user to press Ctrl+C
try {
    while ($true) {
        Start-Sleep -Seconds 1
    }
} finally {
    Write-Host ""
    Write-Host "Stopping servers..." -ForegroundColor Yellow
    Stop-Job $backendJob -ErrorAction SilentlyContinue
    Stop-Job $frontendJob -ErrorAction SilentlyContinue
    Remove-Job $backendJob -ErrorAction SilentlyContinue
    Remove-Job $frontendJob -ErrorAction SilentlyContinue
    Write-Host "Servers stopped." -ForegroundColor Green
}

