# 🎯 START HERE - FortuneBank Setup

**Welcome!** This guide will help you run the FortuneBank application on your system.

---

## 📋 Current Status

I've analyzed your system and here's what you have:

✅ **Java 24** - Installed  
✅ **Node.js 23.4** - Installed  
✅ **npm** - Installed  
❌ **Maven** - Need to install  
❌ **MySQL** - Need to install  

---

## 🚀 3-Step Setup Process

### STEP 1: Install Missing Software (30 minutes)

#### A. Install Apache Maven

1. **Download**: Go to https://maven.apache.org/download.cgi
2. Download `apache-maven-3.9.x-bin.zip` (Binary zip archive)
3. **Extract** to: `C:\Program Files\Apache\maven`
4. **Add to PATH**:
   - Press `Windows + X`, select "System"
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Under "System variables", find and edit "Path"
   - Click "New" and add: `C:\Program Files\Apache\maven\bin`
   - Click OK on all windows
5. **Restart PowerShell** and verify: `mvn -version`

📺 **Video Help**: YouTube → "install maven windows 11"

#### B. Install MySQL (or XAMPP)

**Option 1 - MySQL (Traditional):**
1. Download: https://dev.mysql.com/downloads/mysql/
2. Choose "MySQL Installer for Windows"
3. Run installer, select "Developer Default"
4. Set root password to: `root`
5. Complete installation

**Option 2 - XAMPP (Easier):**
1. Download: https://www.apachefriends.org/
2. Install XAMPP
3. Open XAMPP Control Panel
4. Start "MySQL" service

📺 **Video Help**: YouTube → "install mysql windows" or "install xampp windows"

---

### STEP 2: Setup Database (2 minutes)

**If using MySQL:**
1. Open "MySQL Command Line Client"
2. Enter password: `root`
3. Run: `CREATE DATABASE banking;`
4. Type: `exit`

**If using XAMPP:**
1. Start MySQL in XAMPP Control Panel
2. Click "Admin" button next to MySQL (opens phpMyAdmin)
3. Click "New" on left side
4. Database name: `banking`
5. Click "Create"

---

### STEP 3: Run the Application (5 minutes)

Open PowerShell in the `OMBANK` folder and run:

#### A. Setup Backend (one-time)
```powershell
.\setup-backend.ps1
```

#### B. Setup Frontend (one-time)
```powershell
.\setup-frontend.ps1
```

#### C. Start Both Servers

**Terminal 1 - Backend:**
```powershell
.\run-backend.ps1
```

**Terminal 2 - Frontend (open NEW PowerShell):**
```powershell
.\run-frontend.ps1
```

#### D. Open the App

Open browser and go to: **http://localhost:5173**

---

## 📂 Files I Created for You

I've created these helper files in your project:

- **README.md** - Complete project documentation
- **SETUP_GUIDE.md** - Detailed setup instructions
- **INSTALLATION_STATUS.md** - What you need to install
- **setup-backend.ps1** - Backend setup script
- **setup-frontend.ps1** - Frontend setup script
- **run-backend.ps1** - Start backend server
- **run-frontend.ps1** - Start frontend server
- **setup-database.sql** - Database creation script
- **START_HERE.md** - This file!

---

## 🎯 Quick Checklist

Complete these in order:

- [ ] 1. Install Maven
- [ ] 2. Add Maven to PATH
- [ ] 3. Restart PowerShell
- [ ] 4. Verify Maven: `mvn -version`
- [ ] 5. Install MySQL (or XAMPP)
- [ ] 6. Start MySQL service
- [ ] 7. Create database 'banking'
- [ ] 8. Run `.\setup-backend.ps1`
- [ ] 9. Run `.\setup-frontend.ps1`
- [ ] 10. Run `.\run-backend.ps1` (keep running)
- [ ] 11. Open new terminal, run `.\run-frontend.ps1` (keep running)
- [ ] 12. Open http://localhost:5173 in browser

---

## 🐛 Common Issues

**"mvn not recognized"**
→ Restart PowerShell after adding Maven to PATH

**"Cannot connect to database"**
→ Make sure MySQL is running and database 'banking' exists

**"Port 8080 in use"**
→ Close other applications or restart your computer

**"Backend won't start"**
→ Check that MySQL is running and accessible

---

## 🆘 Need Help?

1. Check the error message in PowerShell
2. Read **SETUP_GUIDE.md** for more details
3. Make sure all prerequisites are installed
4. Try restarting PowerShell
5. Verify MySQL is running

---

## 📱 What This App Does

FortuneBank is a banking application with:
- User login/signup
- Create accounts
- Make transfers
- Deposit/withdraw money
- View transaction history
- Account dashboard

---

## 🎉 Once Running

- **Frontend**: http://localhost:5173 (User Interface)
- **Backend**: http://localhost:8080 (API Server)

Keep both terminal windows open while using the app!

---

**You're almost there! Just install Maven and MySQL, then run the scripts. Good luck! 🚀**
