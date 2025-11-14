# Run FortuneBank Frontend
Write-Host "================================================" -ForegroundColor Cyan
Write-Host "   Starting FortuneBank Frontend Server" -ForegroundColor Cyan
Write-Host "================================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Server will start on: http://localhost:5173" -ForegroundColor Yellow
Write-Host "Press Ctrl+C to stop the server" -ForegroundColor Yellow
Write-Host ""

Set-Location -Path "$PSScriptRoot\frontend"
npm run dev
