@echo off
echo ================================================
echo    FortuneBank - Installation Helper
echo ================================================
echo.
echo This will open the download pages for required software.
echo.
echo You need to install:
echo   1. Apache Maven
echo   2. MySQL Server (or XAMPP)
echo.
pause
echo.
echo Opening Maven download page...
start https://maven.apache.org/download.cgi
echo.
echo Opening MySQL download page...
start https://dev.mysql.com/downloads/mysql/
echo.
echo Opening XAMPP download page (easier alternative to MySQL)...
start https://www.apachefriends.org/
echo.
echo ================================================
echo Download pages opened in your browser!
echo ================================================
echo.
echo NEXT STEPS:
echo 1. Download and install Maven
echo 2. Download and install MySQL or XAMPP
echo 3. Add Maven to PATH (see SETUP_GUIDE.md)
echo 4. Restart PowerShell
echo 5. Run: setup-backend.ps1
echo.
pause
