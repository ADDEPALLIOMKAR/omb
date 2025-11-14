# 🏦 FortuneBank - Complete Banking Application

A full-stack banking application built with **Spring Boot** (backend) and **React** (frontend).

---

## 📦 What's Inside

- **Backend** (Java Spring Boot): REST API, JWT authentication, MySQL database
- **Frontend** (React + Vite): Modern UI for banking operations
- **Database** (MySQL): Stores users, accounts, and transactions

---

## ⚡ Quick Start (Easy Method)

### Step 1: Install Prerequisites

You need to install these first (one-time setup):

1. **Java 17**: https://adoptium.net/temurin/releases/?version=17
2. **Maven**: https://maven.apache.org/download.cgi (add to PATH)
3. **Node.js**: https://nodejs.org/ (v18 or higher)
4. **MySQL**: https://dev.mysql.com/downloads/mysql/ (use password: `root`)

### Step 2: Setup Database

1. Start MySQL Server
2. Open MySQL Command Line or Workbench
3. Run this command:
   ```sql
   CREATE DATABASE banking;
   ```
   
   Or run the provided SQL file: `setup-database.sql`

### Step 3: Setup Backend

Open PowerShell in the project folder and run:
```powershell
.\setup-backend.ps1
```

### Step 4: Setup Frontend

In the same or new PowerShell window:
```powershell
.\setup-frontend.ps1
```

### Step 5: Run the Application

**Terminal 1 - Backend:**
```powershell
.\run-backend.ps1
```

**Terminal 2 - Frontend:**
```powershell
.\run-frontend.ps1
```

### Step 6: Access the App

Open your browser and go to: **http://localhost:5173**

---

## 🔧 Manual Setup (If Scripts Don't Work)

### Backend Setup:
```powershell
cd backend
mvn clean install
mvn spring-boot:run
```

### Frontend Setup:
```powershell
cd frontend
npm install
npm run dev
```

---

## 🌐 Application URLs

- **Frontend**: http://localhost:5173
- **Backend API**: http://localhost:8080
- **Database**: localhost:3306/banking

---

## 📁 Project Structure

```
OMBANK/
├── backend/               # Spring Boot backend
│   ├── src/
│   │   └── main/
│   │       ├── java/     # Java source code
│   │       └── resources/
│   │           └── application.properties  # Database config
│   └── pom.xml           # Maven dependencies
│
├── frontend/             # React frontend
│   ├── src/
│   │   ├── components/   # React components
│   │   └── App.jsx       # Main app
│   ├── package.json      # Node dependencies
│   └── vite.config.js    # Vite config
│
├── setup-backend.ps1     # Backend setup script
├── setup-frontend.ps1    # Frontend setup script
├── run-backend.ps1       # Run backend script
├── run-frontend.ps1      # Run frontend script
├── setup-database.sql    # Database creation script
└── SETUP_GUIDE.md        # Detailed setup guide
```

---

## 🔑 Default Configuration

### Database:
- **Host**: localhost
- **Port**: 3306
- **Database**: banking
- **Username**: root
- **Password**: root

### Servers:
- **Backend**: Port 8080
- **Frontend**: Port 5173

### JWT:
- Secret key is configured in `backend/src/main/resources/application.properties`

---

## 🐛 Common Issues & Solutions

### Issue: "Java version mismatch"
**Solution**: Make sure Java 17 is installed. Check with `java -version`

### Issue: "Maven not found"
**Solution**: Download Maven and add to Windows PATH environment variable

### Issue: "Cannot connect to MySQL"
**Solution**: 
1. Start MySQL Server
2. Create database: `CREATE DATABASE banking;`
3. Check credentials in `application.properties`

### Issue: "Port 8080 already in use"
**Solution**: Stop other applications using port 8080, or change port in `application.properties`

### Issue: "npm not found"
**Solution**: Install Node.js from https://nodejs.org/

### Issue: "Frontend can't connect to backend"
**Solution**: Make sure backend is running on http://localhost:8080

---

## 📝 Features

- User authentication (Login/Signup)
- Account management
- Money transfers
- Deposits and withdrawals
- Transaction history
- Dashboard with account overview

---

## 🛠️ Technology Stack

**Backend:**
- Java 17
- Spring Boot 3.1.4
- Spring Security + JWT
- Spring Data JPA
- MySQL
- Maven

**Frontend:**
- React 18
- Vite
- React Router
- Modern JavaScript/JSX

---

## 📖 Additional Resources

- Full setup guide: See `SETUP_GUIDE.md`
- Spring Boot Docs: https://spring.io/projects/spring-boot
- React Docs: https://react.dev/
- Vite Docs: https://vitejs.dev/

---

## 🆘 Need Help?

1. Check `SETUP_GUIDE.md` for detailed instructions
2. Make sure all prerequisites are installed
3. Verify MySQL is running and database exists
4. Check that ports 8080 and 5173 are available
5. Look at console output for error messages

---

## ✅ Verification Checklist

Before running the app, ensure:

- [ ] Java 17 installed (`java -version`)
- [ ] Maven installed (`mvn -version`)
- [ ] Node.js installed (`node -v`)
- [ ] MySQL running
- [ ] Database 'banking' created
- [ ] Backend dependencies installed
- [ ] Frontend dependencies installed
- [ ] No errors in console when starting servers

---

**Enjoy using FortuneBank! 🎉**
