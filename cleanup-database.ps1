# Cleanup Database - Keep only admin and omkar users
$mysqlPath = "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe"
$password = "Vinu@6306"

Write-Host "Cleaning up database..." -ForegroundColor Cyan

# Delete all transactions
Write-Host "Deleting all transactions..." -ForegroundColor Yellow
& $mysqlPath -u root --password=$password banking -e "DELETE FROM transactions;"

# Delete all accounts
Write-Host "Deleting all accounts..." -ForegroundColor Yellow
& $mysqlPath -u root --password=$password banking -e "DELETE FROM accounts;"

# Delete all users except admin and omkar
Write-Host "Deleting users except admin and omkar..." -ForegroundColor Yellow
& $mysqlPath -u root --password=$password banking -e "DELETE FROM users WHERE username NOT IN ('admin', 'omkar');"

# Show remaining users
Write-Host "`nRemaining users:" -ForegroundColor Green
& $mysqlPath -u root --password=$password banking -e "SELECT id, username, is_admin FROM users;"

# Show counts
Write-Host "`nFinal counts:" -ForegroundColor Green
& $mysqlPath -u root --password=$password banking -e "SELECT (SELECT COUNT(*) FROM users) as users, (SELECT COUNT(*) FROM accounts) as accounts, (SELECT COUNT(*) FROM transactions) as transactions;"

Write-Host "`nDatabase cleanup complete!" -ForegroundColor Green
