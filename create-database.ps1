# Create Banking Database
Write-Host "Creating banking database..." -ForegroundColor Yellow

# Try to find MySQL executable
$mysqlPaths = @(
    "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe",
    "C:\Program Files\MySQL\MySQL Server 8.4\bin\mysql.exe",
    "C:\xampp\mysql\bin\mysql.exe",
    "C:\mysql\bin\mysql.exe"
)

$mysqlExe = $null
foreach ($path in $mysqlPaths) {
    if (Test-Path $path) {
        $mysqlExe = $path
        break
    }
}

if ($mysqlExe) {
    Write-Host "Found MySQL at: $mysqlExe" -ForegroundColor Green
    
    # Create database
    $createDbCommand = "CREATE DATABASE IF NOT EXISTS banking;"
    & $mysqlExe -u root -pVinu@6306 -e $createDbCommand
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "[SUCCESS] Database 'banking' created!" -ForegroundColor Green
    } else {
        Write-Host "[ERROR] Failed to create database" -ForegroundColor Red
    }
} else {
    Write-Host "[WARNING] MySQL executable not found in common locations" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "Please create the database manually:" -ForegroundColor Cyan
    Write-Host "1. Open MySQL Command Line Client or MySQL Workbench" -ForegroundColor White
    Write-Host "2. Login with password: Vinu@6306" -ForegroundColor White
    Write-Host "3. Run: CREATE DATABASE banking;" -ForegroundColor White
}
