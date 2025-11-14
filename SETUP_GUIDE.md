# FortuneBank Application - Complete Setup Guide

## 📋 Project Overview
This is a full-stack banking application with:
- **Backend**: Java Spring Boot (REST API on port 8080)
- **Frontend**: React + Vite (UI on port 5173)
- **Database**: MySQL (port 3306)

---

## 🔧 Prerequisites to Install

### 1. **Java Development Kit (JDK) 17**
- Download: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
- Or use: https://adoptium.net/temurin/releases/?version=17
- Verify installation: `java -version` (should show version 17)

### 2. **Apache Maven**
- Download: https://maven.apache.org/download.cgi
- Add to PATH environment variable
- Verify: `mvn -version`

### 3. **Node.js (v18 or higher)**
- Download: https://nodejs.org/
- Verify: `node -v` and `npm -v`

### 4. **MySQL Server (v8.0+)**
- Download: https://dev.mysql.com/downloads/mysql/
- During installation, set root password to: `root` (or update application.properties)
- Verify: MySQL is running on port 3306

---

## 🗄️ Database Setup

1. **Start MySQL Server** (if not running)

2. **Create Database**:
   Open MySQL Command Line or MySQL Workbench and run:
   ```sql
   CREATE DATABASE banking;
   ```

3. **Verify Connection**:
   - Host: localhost
   - Port: 3306
   - Database: banking
   - Username: root
   - Password: root

---

## 🚀 Running the Backend

1. **Navigate to backend folder**:
   ```powershell
   cd C:\Users\OMKAR\Desktop\OMBANK\backend
   ```

2. **Install dependencies**:
   ```powershell
   mvn clean install
   ```

3. **Run the application**:
   ```powershell
   mvn spring-boot:run
   ```

4. **Verify**: Backend should be running at `http://localhost:8080`

---

## 🎨 Running the Frontend

1. **Open a NEW terminal** and navigate to frontend:
   ```powershell
   cd C:\Users\OMKAR\Desktop\OMBANK\frontend
   ```

2. **Install dependencies**:
   ```powershell
   npm install
   ```

3. **Start development server**:
   ```powershell
   npm run dev
   ```

4. **Verify**: Frontend should be running at `http://localhost:5173`

---

## 🌐 Accessing the Application

- **Frontend UI**: http://localhost:5173
- **Backend API**: http://localhost:8080

---

## ⚙️ Configuration Files

### Backend Configuration
- File: `backend/src/main/resources/application.properties`
- Database settings, server port, JWT configuration

### Frontend Configuration  
- File: `frontend/vite.config.js`
- Development server settings

---

## 🐛 Troubleshooting

### Backend Issues:
- **"Could not connect to MySQL"**: Check if MySQL is running and database 'banking' exists
- **"Wrong Java version"**: Ensure Java 17 is installed and set in PATH
- **Port 8080 in use**: Change `server.port` in application.properties

### Frontend Issues:
- **"npm not found"**: Install Node.js
- **Port 5173 in use**: Vite will automatically use next available port
- **"Cannot connect to API"**: Ensure backend is running on port 8080

---

## 📝 Notes

- The backend will automatically create database tables on first run
- Default database credentials: username=`root`, password=`root`
- JWT secret key is configured in application.properties
- Make sure both backend AND frontend are running to use the application

---

## 🎯 Quick Start Checklist

- [ ] Java 17 installed
- [ ] Maven installed
- [ ] Node.js installed
- [ ] MySQL installed and running
- [ ] Database 'banking' created
- [ ] Backend dependencies installed (`mvn clean install`)
- [ ] Frontend dependencies installed (`npm install`)
- [ ] Backend running (`mvn spring-boot:run`)
- [ ] Frontend running (`npm run dev`)
- [ ] Access application at http://localhost:5173
