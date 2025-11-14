# 🔍 System Status Check

**Date**: November 13, 2025

## ✅ Already Installed

1. ✓ **Java**: Version 24.0.2 (You have Java 24, project needs Java 17)
2. ✓ **Node.js**: Version 23.4.0 (Perfect!)
3. ✓ **npm**: Included with Node.js

## ❌ Need to Install

1. ✗ **Maven**: Not installed (Required for backend)
2. ✗ **MySQL**: Not installed (Required for database)

---

## 📥 What You Need to Install

### 1. Apache Maven (Required for Backend)

**Download**: https://maven.apache.org/download.cgi

**Installation Steps:**
1. Download `apache-maven-3.9.x-bin.zip`
2. Extract to `C:\Program Files\Apache\maven`
3. Add to PATH:
   - Open "Environment Variables" in Windows
   - Edit "System Variables" → "Path"
   - Add: `C:\Program Files\Apache\maven\bin`
4. Restart PowerShell
5. Verify: `mvn -version`

**Quick Install Video**: https://www.youtube.com/results?search_query=install+maven+windows

---

### 2. MySQL Server (Required for Database)

**Download**: https://dev.mysql.com/downloads/mysql/

**Installation Steps:**
1. Download MySQL Installer for Windows
2. Run installer, choose "Developer Default"
3. During setup, set root password to: `root`
4. Finish installation
5. MySQL should auto-start as a service

**Alternative (Easier)**: Use **XAMPP** which includes MySQL
- Download: https://www.apachefriends.org/
- Install XAMPP
- Start MySQL from XAMPP Control Panel

**Quick Install Video**: https://www.youtube.com/results?search_query=install+mysql+windows

---

## ⚠️ Java Version Note

You have **Java 24**, but this project requires **Java 17**.

**Options:**
1. **Try running with Java 24 first** - It might work!
2. If it doesn't work, install Java 17 alongside Java 24
3. Or modify the project to use Java 24 (I can help with this)

---

## 🚀 Next Steps

### After Installing Maven and MySQL:

1. **Create the database**:
   - Open MySQL Command Line (or XAMPP phpMyAdmin)
   - Run: `CREATE DATABASE banking;`

2. **Setup Backend**:
   ```powershell
   .\setup-backend.ps1
   ```

3. **Setup Frontend**:
   ```powershell
   .\setup-frontend.ps1
   ```

4. **Run the Application**:
   - Terminal 1: `.\run-backend.ps1`
   - Terminal 2: `.\run-frontend.ps1`

5. **Access**: http://localhost:5173

---

## 🎯 Installation Priority

**Do these in order:**

1. **Install Maven** (15 minutes)
   - Critical for building backend
   - Download + extract + add to PATH

2. **Install MySQL** (20 minutes)
   - Critical for database
   - Or use XAMPP (easier)

3. **Create Database** (2 minutes)
   - Run SQL command or use setup-database.sql

4. **Try Running** (5 minutes)
   - Use the setup scripts provided

---

## 📺 Helpful Videos

- **Maven Installation**: Search "install maven windows 11"
- **MySQL Installation**: Search "install mysql windows"
- **XAMPP Setup**: Search "install xampp windows"

---

## 🆘 Quick Help

**If you get stuck:**
1. Make sure to restart PowerShell after installing Maven
2. Check that MySQL service is running in Windows Services
3. The database must be named exactly: `banking`
4. Use password `root` for MySQL root user

---

**Once Maven and MySQL are installed, you'll be ready to run the app! 🎉**
