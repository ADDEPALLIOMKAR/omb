# Run FortuneBank Backend
Write-Host "================================================" -ForegroundColor Cyan
Write-Host "   Starting FortuneBank Backend Server" -ForegroundColor Cyan
Write-Host "================================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Server will start on: http://localhost:8080" -ForegroundColor Yellow
Write-Host "Press Ctrl+C to stop the server" -ForegroundColor Yellow
Write-Host ""

Set-Location -Path "$PSScriptRoot\backend"
& "$env:USERPROFILE\.m2\maven-3.9.6\bin\mvn.cmd" spring-boot:run
