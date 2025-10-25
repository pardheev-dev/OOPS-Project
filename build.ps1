# Hotel Reservation System - Build and Run Script
# PowerShell script for Windows

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   Hotel Reservation System - Build" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Create bin directory if it doesn't exist
if (-Not (Test-Path "bin")) {
    New-Item -ItemType Directory -Path "bin" | Out-Null
    Write-Host "[+] Created 'bin' directory" -ForegroundColor Green
}

# Compile all Java files
Write-Host "[*] Compiling Java source files..." -ForegroundColor Yellow

# Find all Java files
$sourceFiles = Get-ChildItem -Path "src" -Filter "*.java" -Recurse

# Compile
javac -d bin -encoding UTF-8 $sourceFiles.FullName

if ($LASTEXITCODE -eq 0) {
    Write-Host "[+] Compilation successful!" -ForegroundColor Green
    Write-Host ""
    
    # Ask to run
    $run = Read-Host "Do you want to run the application? (y/n)"
    
    if ($run -eq "y" -or $run -eq "Y") {
        Write-Host ""
        Write-Host "========================================" -ForegroundColor Cyan
        Write-Host "   Running Hotel Reservation System" -ForegroundColor Cyan
        Write-Host "========================================" -ForegroundColor Cyan
        Write-Host ""
        
        # Run the application
        java -cp bin Main
    }
} else {
    Write-Host "[!] Compilation failed. Please check the errors above." -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Build script completed!" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
