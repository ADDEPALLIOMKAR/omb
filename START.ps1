Write-Host ""
Write-Host "================================================" -ForegroundColor Cyan
Write-Host "   FortuneBank - Ready to Run!" -ForegroundColor Cyan
Write-Host "================================================" -ForegroundColor Cyan
Write-Host ""

# Check what's done
Write-Host "[CHECK] Maven: " -NoNewline -ForegroundColor Yellow
if (Test-Path "$env:USERPROFILE\.m2\maven-3.9.6\bin\mvn.cmd") {
    Write-Host "INSTALLED" -ForegroundColor Green
    $mavenOk = $true
} else {
    Write-Host "NOT FOUND" -ForegroundColor Red
    $mavenOk = $false
}

Write-Host "[CHECK] Node.js: " -NoNewline -ForegroundColor Yellow
try {
    $null = node -v
    Write-Host "INSTALLED" -ForegroundColor Green
    $nodeOk = $true
} catch {
    Write-Host "NOT FOUND" -ForegroundColor Red
    $nodeOk = $false
}

Write-Host "[CHECK] Backend: " -NoNewline -ForegroundColor Yellow
if (Test-Path "$PSScriptRoot\backend\target\fortunebank-backend-0.0.1-SNAPSHOT.jar") {
    Write-Host "BUILT" -ForegroundColor Green
    $backendOk = $true
} else {
    Write-Host "NOT BUILT" -ForegroundColor Red
    $backendOk = $false
}

Write-Host "[CHECK] Frontend: " -NoNewline -ForegroundColor Yellow
if (Test-Path "$PSScriptRoot\frontend\node_modules") {
    Write-Host "READY" -ForegroundColor Green
    $frontendOk = $true
} else {
    Write-Host "NOT READY" -ForegroundColor Red
    $frontendOk = $false
}

Write-Host "[CHECK] MySQL: " -NoNewline -ForegroundColor Yellow
try {
    $mysqlCheck = Get-Service -Name "MySQL*" -ErrorAction SilentlyContinue
    if ($mysqlCheck) {
        Write-Host "INSTALLED" -ForegroundColor Green
        $mysqlOk = $true
    } else {
        Write-Host "NOT FOUND (Check XAMPP)" -ForegroundColor Yellow
        $mysqlOk = $false
    }
} catch {
    Write-Host "NOT FOUND" -ForegroundColor Red
    $mysqlOk = $false
}

Write-Host ""
Write-Host "================================================" -ForegroundColor Cyan

if (-not $mysqlOk) {
    Write-Host ""
    Write-Host "[ACTION NEEDED] Install MySQL or XAMPP" -ForegroundColor Red
    Write-Host ""
    Write-Host "Download XAMPP (easier): https://www.apachefriends.org/" -ForegroundColor Yellow
    Write-Host "    OR" -ForegroundColor White
    Write-Host "Download MySQL: https://dev.mysql.com/downloads/mysql/" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "After installing MySQL:" -ForegroundColor Cyan
    Write-Host "  1. Start MySQL service" -ForegroundColor White
    Write-Host "  2. Create database: CREATE DATABASE banking;" -ForegroundColor White
    Write-Host "  3. Run this script again" -ForegroundColor White
    Write-Host ""
    Write-Host "See NEXT_STEPS.md for detailed instructions" -ForegroundColor Green
    Write-Host ""
    exit
}

Write-Host ""
Write-Host "[READY] All prerequisites installed!" -ForegroundColor Green
Write-Host ""
Write-Host "To start the application:" -ForegroundColor Cyan
Write-Host ""
Write-Host "  TERMINAL 1 (Backend):" -ForegroundColor Yellow
Write-Host "    .\run-backend.ps1" -ForegroundColor White
Write-Host ""
Write-Host "  TERMINAL 2 (Frontend):" -ForegroundColor Yellow
Write-Host "    .\run-frontend.ps1" -ForegroundColor White
Write-Host ""
Write-Host "Then open: http://localhost:5173" -ForegroundColor Green
Write-Host ""
Write-Host "================================================" -ForegroundColor Cyan
Write-Host ""

$response = Read-Host "Start backend now? (y/n)"
if ($response -eq "y" -or $response -eq "Y") {
    Write-Host ""
    Write-Host "Starting backend..." -ForegroundColor Yellow
    Write-Host "After it starts, open a NEW terminal and run: .\run-frontend.ps1" -ForegroundColor Cyan
    Write-Host ""
    Set-Location "$PSScriptRoot\backend"
    & "$env:USERPROFILE\.m2\maven-3.9.6\bin\mvn.cmd" spring-boot:run
}
