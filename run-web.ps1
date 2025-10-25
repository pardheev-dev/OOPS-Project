# Hotel Reservation System - Web Application Launcher
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Hotel Reservation System - Web App" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check if JDK is available
$javacPath = Get-Command javac -ErrorAction SilentlyContinue
if (-not $javacPath) {
    Write-Host "[ERROR] Java compiler (javac) not found!" -ForegroundColor Red
    Write-Host ""
    Write-Host "Please install JDK:" -ForegroundColor Yellow
    Write-Host "1. Download JDK from: https://www.oracle.com/java/technologies/downloads/"
    Write-Host "2. Install JDK"
    Write-Host "3. Add JDK bin folder to PATH"
    Write-Host "4. Restart PowerShell and try again"
    Write-Host ""
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "[1/4] Cleaning previous build..." -ForegroundColor Yellow
if (Test-Path "bin") {
    Remove-Item -Recurse -Force "bin"
}
New-Item -ItemType Directory -Path "bin" | Out-Null

Write-Host "[2/4] Compiling Java source files..." -ForegroundColor Yellow
$sourceFiles = @(
    "src\com\hotel\*.java",
    "src\com\hotel\factory\*.java",
    "src\com\hotel\strategy\*.java",
    "src\com\hotel\persistence\*.java",
    "src\com\hotel\exceptions\*.java",
    "src\com\hotel\manager\*.java",
    "api\*.java"
)

javac -d bin -cp "lib/*" $sourceFiles
if ($LASTEXITCODE -ne 0) {
    Write-Host "[ERROR] Compilation failed!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "[3/4] Compilation successful!" -ForegroundColor Green
Write-Host "[4/4] Starting web server on http://localhost:8080" -ForegroundColor Yellow
Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Server is running!" -ForegroundColor Green
Write-Host "  Open your browser to: http://localhost:8080" -ForegroundColor Cyan
Write-Host "  Press Ctrl+C to stop the server" -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Start the API server
java -cp bin HotelAPIServer
