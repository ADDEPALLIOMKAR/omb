# Auto-Install Maven and Setup Backend
Write-Host "================================================" -ForegroundColor Cyan
Write-Host "   Auto-Installing Maven" -ForegroundColor Cyan
Write-Host "================================================" -ForegroundColor Cyan

$mavenVersion = "3.9.6"
$mavenUrl = "https://dlcdn.apache.org/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip"
$installPath = "$env:USERPROFILE\.m2\maven-$mavenVersion"
$zipPath = "$env:TEMP\maven.zip"

# Download Maven
Write-Host "Downloading Maven $mavenVersion..." -ForegroundColor Yellow
try {
    Invoke-WebRequest -Uri $mavenUrl -OutFile $zipPath -UseBasicParsing
    Write-Host "[OK] Downloaded successfully" -ForegroundColor Green
} catch {
    Write-Host "[ERROR] Download failed. Trying alternate mirror..." -ForegroundColor Red
    $mavenUrl = "https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip"
    Invoke-WebRequest -Uri $mavenUrl -OutFile $zipPath -UseBasicParsing
}

# Extract Maven
Write-Host "Extracting Maven..." -ForegroundColor Yellow
Expand-Archive -Path $zipPath -DestinationPath "$env:USERPROFILE\.m2" -Force
Rename-Item "$env:USERPROFILE\.m2\apache-maven-$mavenVersion" $installPath -Force

# Set Maven path for this session
$mavenBin = Join-Path $installPath "bin"
$env:Path += ";$mavenBin"
Write-Host "[OK] Maven installed to: $installPath" -ForegroundColor Green

# Clean up
Remove-Item $zipPath -Force

# Verify Maven
Write-Host "`nVerifying Maven installation..." -ForegroundColor Yellow
$mvnCmd = Join-Path $installPath "bin\mvn.cmd"
& $mvnCmd -version

Write-Host "`n================================================" -ForegroundColor Green
Write-Host "   Maven installed successfully!" -ForegroundColor Green
Write-Host "================================================" -ForegroundColor Green
Write-Host "`nNow setting up backend..." -ForegroundColor Yellow

# Setup Backend
Set-Location -Path "$PSScriptRoot\backend"
& $mvnCmd clean install -DskipTests

if ($LASTEXITCODE -eq 0) {
    Write-Host "`n================================================" -ForegroundColor Green
    Write-Host "   Backend ready!" -ForegroundColor Green
    Write-Host "================================================" -ForegroundColor Green
    Write-Host "`nTo start backend:" -ForegroundColor Cyan
    Write-Host "  cd backend" -ForegroundColor White
    Write-Host "  $mvnCmd spring-boot:run" -ForegroundColor White
} else {
    Write-Host "`n[WARNING] Backend setup failed. Install MySQL first!" -ForegroundColor Red
}
