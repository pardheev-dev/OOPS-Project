# Hotel Reservation System - Setup Helper
# This script helps you get started with the project

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Hotel Reservation System Setup" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check Java Runtime
Write-Host "[*] Checking Java Runtime..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1 | Select-String "version"
    Write-Host "[+] Java Runtime found: $javaVersion" -ForegroundColor Green
} catch {
    Write-Host "[!] Java Runtime not found!" -ForegroundColor Red
    Write-Host "    Please install Java from: https://www.oracle.com/java/technologies/downloads/" -ForegroundColor Yellow
    exit 1
}

# Check Java Compiler
Write-Host ""
Write-Host "[*] Checking Java Compiler (javac)..." -ForegroundColor Yellow
try {
    $javacVersion = javac -version 2>&1
    Write-Host "[+] Java Compiler found: $javacVersion" -ForegroundColor Green
    $hasJDK = $true
} catch {
    Write-Host "[!] Java Compiler (javac) not found!" -ForegroundColor Red
    Write-Host "" 
    Write-Host "You have Java Runtime (JRE) but need Java Development Kit (JDK)" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "SOLUTION:" -ForegroundColor Cyan
    Write-Host "1. Download JDK from: https://www.oracle.com/java/technologies/downloads/" -ForegroundColor White
    Write-Host "   OR" -ForegroundColor Yellow
    Write-Host "2. Download OpenJDK from: https://adoptium.net/" -ForegroundColor White
    Write-Host ""
    Write-Host "3. After installation, add to PATH:" -ForegroundColor White
    Write-Host "   - Open System Properties > Environment Variables" -ForegroundColor Gray
    Write-Host "   - Edit 'Path' variable" -ForegroundColor Gray
    Write-Host "   - Add: C:\Program Files\Java\jdk-<version>\bin" -ForegroundColor Gray
    Write-Host ""
    Write-Host "4. Restart PowerShell and run this script again" -ForegroundColor White
    Write-Host ""
    
    $hasJDK = $false
}

# Check Python (optional for diagrams)
Write-Host ""
Write-Host "[*] Checking Python (optional for UML diagrams)..." -ForegroundColor Yellow
try {
    $pythonVersion = python --version 2>&1
    Write-Host "[+] Python found: $pythonVersion" -ForegroundColor Green
    
    # Check graphviz
    Write-Host "[*] Checking graphviz package..." -ForegroundColor Yellow
    $graphviz = python -c "import graphviz" 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "[+] Graphviz package installed" -ForegroundColor Green
    } else {
        Write-Host "[!] Graphviz package not installed" -ForegroundColor Yellow
        Write-Host "    Run: pip install graphviz" -ForegroundColor Gray
    }
} catch {
    Write-Host "[!] Python not found (optional - needed only for diagrams)" -ForegroundColor Yellow
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan

if ($hasJDK) {
    Write-Host "  READY TO BUILD!" -ForegroundColor Green
    Write-Host "========================================" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "Next steps:" -ForegroundColor Cyan
    Write-Host "1. Run: .\build.ps1" -ForegroundColor White
    Write-Host "   OR" -ForegroundColor Yellow
    Write-Host "2. Run: .\build.bat" -ForegroundColor White
    Write-Host ""
} else {
    Write-Host "  ACTION REQUIRED" -ForegroundColor Red
    Write-Host "========================================" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "Please install JDK and try again." -ForegroundColor Yellow
    Write-Host ""
}

Write-Host "For detailed instructions, see: SETUP.md" -ForegroundColor Cyan
Write-Host ""
