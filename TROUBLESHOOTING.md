# 🔧 OceanView Resort - Troubleshooting Checklist

## Before You Start

Run this diagnostic to check your system:
```cmd
check_system_health.bat
```

This will verify all prerequisites are met.

---

## ❌ Login Issues

### Symptom: "Cannot connect to server"

**Step 1:** Verify Tomcat is running
```powershell
# Open browser and visit:
http://localhost:8080/
# Should show Tomcat home page

# If page doesn't load:
# → Open XAMPP Control Panel
# → Ensure Tomcat is running (green light)
# → Wait 30 seconds for startup
# → Refresh browser
```

**Step 2:** Verify MySQL is running
```powershell
# Open XAMPP Control Panel
# Ensure MySQL is running (green light)

# Test connection:
mysql -u root
# Should show: mysql>
# Type: EXIT
```

**Step 3:** Verify database exists
```cmd
mysql -u root -e "SHOW DATABASES;"
# Should include 'resort'

# If 'resort' is missing:
mysql -u root < resort.sql
# Wait for completion
```

**Step 4:** Refresh and retry
```
1. Close all browser tabs
2. Clear browser cache (Ctrl+Shift+Delete)
3. Visit: http://localhost:8080/OceanViewResort
4. Try login again
```

---

### Symptom: "Invalid username or password"

**Step 1:** Verify users table
```cmd
mysql -u root resort -e "SELECT * FROM users;"
# Should show admin user with password: admin
```

**Step 2:** If table is empty
```cmd
# The resort.sql script should populate it
# Run it fresh:
mysql -u root < resort.sql
# Wait for completion
```

**Step 3:** Try these credentials
```
Username: admin
Password: admin

OR

Username: staff
Password: staff
```

**Step 4:** If still failing
```cmd
# Check exact values in database:
mysql -u root resort
> SELECT username, password FROM users;
# Copy exact username/password from result
# Use them in login form
```

---

### Symptom: "Server error regarding database"

**Step 1:** Check database initialization
```cmd
mysql -u root resort -e "SHOW TABLES;"
# Should show at least 5 tables:
# - users
# - guests
# - rooms
# - reservations
# - billing
```

**Step 2:** If tables missing
```cmd
# Back up existing database (optional):
mysqldump -u root resort > resort_backup.sql

# Delete and recreate:
mysql -u root -e "DROP DATABASE resort;"
mysql -u root < resort.sql
# This creates fresh database with sample data
```

**Step 3:** Restart Tomcat
```powershell
# Open XAMPP Control Panel
# Click "Stop" on Tomcat
# Wait 5 seconds
# Click "Start" on Tomcat
# Wait 30 seconds for startup
```

**Step 4:** Clear Tomcat cache
```powershell
# Stop Tomcat in XAMPP Control Panel
# Delete: C:\xampp\tomcat\work\Catalina\localhost\*
# Delete: C:\xampp\tomcat\webapps\OceanViewResort\*
# Click "Start" Tomcat again
# Deploy fresh: start_resort_system.bat
```

---

## ❌ Build Issues

### Symptom: "mvn: The term 'mvn' is not recognized"

**Step 1:** Check if it's just a PATH issue
```
The start_resort_system.bat script handles Maven automatically.
Just run: start_resort_system.bat
```

**Step 2:** If error persists
```
Check MAVEN_HOME in start_resort_system.bat:
set "MAVEN_HOME=C:\Program Files\NetBeans-24\netbeans\java\maven"

If different, update this path to match your system.
```

**Step 3:** Check Maven is installed
```powershell
# If Maven directory doesn't exist:
# Install NetBeans 24+, which includes Maven
# OR download Maven from: maven.apache.org
# Extract to C:\Program Files\maven\
```

---

### Symptom: "Compilation error"

**Step 1:** Check Java version
```powershell
java -version
# Should show "17" or higher
```

**Step 2:** If Java version is wrong
```
Install Java 17+ from: oracle.com/java/technologies/downloads/
Update JAVA_HOME in start_resort_system.bat
```

**Step 3:** Clean and rebuild
```cmd
cd C:\Users\LENOVO\OneDrive\Desktop\GitHub\System\OceanViewResort
mvn clean
mvn compile
```

---

## ❌ Port Issues

### Symptom: "Port 8080 already in use"

**Step 1:** Find what's using the port
```powershell
netstat -ano | findstr ":8080"
# Note the PID (number at the end)
```

**Step 2:** Stop the process
```powershell
# Replace [PID] with actual number from above:
taskkill /PID [PID] /F
```

**Step 3:** Start Tomcat fresh
```powershell
# Open XAMPP Control Panel
# Click "Start" Tomcat
# Wait 30 seconds
```

### Symptom: "Port 3306 already in use"

**Step 1:** Find what's using the port
```powershell
netstat -ano | findstr ":3306"
```

**Step 2:** Either:
- Option A: Kill the process (see above)
- Option B: Use different MySQL port in resort.sql

**Step 3:** Restart MySQL in XAMPP Control Panel

---

## ❌ Browser Issues

### Symptom: "Error 404 - OceanViewResort not found"

**Step 1:** Verify WAR file deployed
```powershell
# Check if WAR exists:
Test-Path C:\xampp\tomcat\webapps\OceanViewResort
# Should show: True

# If False, redeploy:
\xampp\tomcat\webapps delete the folder
Then run: start_resort_system.bat
```

**Step 2:** Check Tomcat logs
```powershell
# Open file:
C:\xampp\tomcat\logs\catalina.out
# Look for errors related to OceanViewResort
```

### Symptom: "Page keeps redirecting to login"

**Step 1:** Clear browser session storage
```powershell
# In browser console (F12), run:
sessionStorage.clear()
location.reload()
```

**Step 2:** Log out manually
```
1. Close browser completely
2. Reopen browser
3. Visit: http://localhost:8080/OceanViewResort
4. Try login again
```

---

## ✅ Verification Steps

Run these to confirm everything is working:

### 1. Services Running
```powershell
# All should be accessible:
netstat -ano | findstr ":80 :3306 :8080"

# Visit in browser:
# http://localhost      (Apache - Tomcat welcome page)
# http://localhost:8080 (Tomcat)
```

### 2. Database Working
```cmd
# Should list 5 tables:
mysql -u root resort -e "SHOW TABLES;"

# Should list users:
mysql -u root resort -e "SELECT * FROM users;"
```

### 3. API Responding
```powershell
# Try from PowerShell:
# (Without login - should get "Unauthorized"):
Invoke-WebRequest http://localhost:8080/OceanViewResort/api/guests
```

### 4. Login Working
```
1. Open: http://localhost:8080/OceanViewResort
2. Enter: admin / admin
3. Should reach dashboard with stats
```

---

## 📋 Complete Reset Procedure

If you've tried everything and need a fresh start:

```cmd
REM 1. Stop all services
cd C:\xampp
xampp_stop.exe

REM 2. Delete old database
mysql -u root -e "DROP DATABASE resort;"

REM 3. Delete Tomcat cache
rmdir /s /q C:\xampp\tomcat\work\Catalina
rmdir /s /q C:\xampp\tomcat\webapps\OceanViewResort

REM 4. Start services fresh
xampp_start.exe
REM Wait 30 seconds

REM 5. Initialize database
mysql -u root < resort.sql

REM 6. Rebuild and deploy
cd C:\Users\LENOVO\OneDrive\Desktop\GitHub\System
start_resort_system.bat
```

---

## 🆘 Still Having Issues?

### Gather Diagnostic Info

When asking for help, provide:

1. **What you're trying to do**
   - Example: "Trying to login with admin/admin"

2. **What error you see**
   - Include exact error message

3. **System check output**
   - Run: `check_system_health.bat`
   - Paste output

4. **Relevant logs**
   - `C:\xampp\tomcat\logs\catalina.out`
   - `C:\xampp\mysql\data\` errors

5. **What you've tried**
   - "I've restarted MySQL"
   - "I've run resort.sql"
   - etc.

### Key Logs to Check

```
Tomcat:  C:\xampp\tomcat\logs\catalina.out
MySQL:   C:\xampp\mysql\data\*.err
XAMPP:   C:\xampp\logs\
```

---

## 📞 Quick Support Links

- Java Download: https://www.oracle.com/java/technologies/downloads/
- XAMPP: https://www.apachefriends.org/download.html
- MySQL Doc: https://dev.mysql.com/doc/
- Tomcat Doc: https://tomcat.apache.org/

---

**Last Updated:** March 22, 2026

Remember: Most issues are caused by:
1. Services not running (MySQL/Tomcat)
2. Database not initialized (resort.sql not run)
3. Port conflicts (8080 or 3306 in use)

Run `check_system_health.bat` first! 🔍
