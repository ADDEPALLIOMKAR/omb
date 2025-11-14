# FortuneBank Backend Setup Script
Write-Host "================================================" -ForegroundColor Cyan
Write-Host "   FortuneBank Backend Setup" -ForegroundColor Cyan
Write-Host "================================================" -ForegroundColor Cyan
Write-Host ""

# Check Java
Write-Host "Checking Java installation..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1 | Select-String "version"
    Write-Host "✓ Java found: $javaVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Java not found! Please install Java 17" -ForegroundColor Red
    Write-Host "  Download: https://adoptium.net/temurin/releases/?version=17" -ForegroundColor Yellow
    exit 1
}

# Check Maven
Write-Host "Checking Maven installation..." -ForegroundColor Yellow
try {
    $mvnVersion = mvn -version 2>&1 | Select-String "Apache Maven"
    Write-Host "✓ Maven found: $mvnVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Maven not found! Please install Maven" -ForegroundColor Red
    Write-Host "  Download: https://maven.apache.org/download.cgi" -ForegroundColor Yellow
    exit 1
}

Write-Host ""
Write-Host "Installing backend dependencies..." -ForegroundColor Yellow
Set-Location -Path "$PSScriptRoot\backend"

mvn clean install -DskipTests

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "================================================" -ForegroundColor Green
    Write-Host "   Backend setup completed successfully!" -ForegroundColor Green
    Write-Host "================================================" -ForegroundColor Green
    Write-Host ""
    Write-Host "To start the backend server, run:" -ForegroundColor Cyan
    Write-Host "  cd backend" -ForegroundColor White
    Write-Host "  mvn spring-boot:run" -ForegroundColor White
    Write-Host ""
    Write-Host "Backend will run on: http://localhost:8080" -ForegroundColor Cyan
} else {
    Write-Host ""
    Write-Host "✗ Backend setup failed!" -ForegroundColor Red
    Write-Host "  Please check the error messages above" -ForegroundColor Yellow
    exit 1
}
