# Quick Setup - No Maven Installation Needed!

## Option 1: Use Maven Wrapper (Fastest - Recommended)

I'll download Maven automatically for you. Just run:

```powershell
cd backend
Invoke-WebRequest -Uri https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar -OutFile .mvn/wrapper/maven-wrapper.jar
```

Then create the wrapper files and use `mvnw.cmd` instead of `mvn`.

## Option 2: Direct Links (Manual Download)

### Maven:
Direct download: https://dlcdn.apache.org/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip

1. Download the zip file
2. Extract to: `C:\maven`
3. Add to PATH: `C:\maven\bin`
4. Restart PowerShell

### MySQL (Choose ONE):

**XAMPP (Easier):**
Direct download: https://sourceforge.net/projects/xampp/files/XAMPP%20Windows/8.2.12/xampp-windows-x64-8.2.12-0-VS16-installer.exe

**MySQL:**
Direct download: https://dev.mysql.com/get/Downloads/MySQLInstaller/mysql-installer-community-8.0.35.0.msi

## Option 3: Let me set it up for you

I can create a setup that downloads Maven automatically. Reply with "auto setup" and I'll do it.
