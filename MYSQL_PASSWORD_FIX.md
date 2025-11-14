# MySQL Password Fix

## The Issue

MySQL is installed and running, but the password in `application.properties` doesn't match your actual MySQL password.

**Error**: `Access denied for user 'root'@'localhost' (using password: YES)`

## Solutions

### Option 1: Update application.properties with your MySQL password

1. Find your MySQL password (the one you set during installation)
2. Open: `backend\src\main\resources\application.properties`
3. Change this line:
   ```
   spring.datasource.password=root
   ```
   To:
   ```
   spring.datasource.password=YOUR_ACTUAL_PASSWORD
   ```

### Option 2: Change MySQL root password to 'root'

Run this in MySQL Command Line:

```sql
ALTER USER 'root'@'localhost' IDENTIFIED BY 'root';
FLUSH PRIVILEGES;
```

### Option 3: Use XAMPP (No password)

If you're using XAMPP, the default MySQL has NO password.

Change `application.properties`:
```
spring.datasource.password=
```
(Leave it empty)

---

## Quick Fix

**Tell me your MySQL root password and I'll update the file for you!**

Or if you don't remember, I can help you reset it.
