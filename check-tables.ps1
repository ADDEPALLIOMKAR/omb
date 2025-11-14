# Check MySQL Tables
$mysqlPath = "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe"
$password = "Vinu@6306"

Write-Host "Checking tables in banking database..." -ForegroundColor Cyan

& $mysqlPath -u root -p$password -e "USE banking; SHOW TABLES;"

Write-Host "`nChecking users table structure..." -ForegroundColor Cyan
& $mysqlPath -u root -p$password -e "USE banking; DESCRIBE users;"

Write-Host "`nChecking accounts table structure..." -ForegroundColor Cyan
& $mysqlPath -u root -p$password -e "USE banking; DESCRIBE accounts;"

Write-Host "`nChecking transactions table structure..." -ForegroundColor Cyan
& $mysqlPath -u root -p$password -e "USE banking; DESCRIBE transactions;"

Write-Host "`nChecking data counts..." -ForegroundColor Cyan
& $mysqlPath -u root -p$password -e "USE banking; SELECT COUNT(*) as user_count FROM users; SELECT COUNT(*) as account_count FROM accounts; SELECT COUNT(*) as transaction_count FROM transactions;"
