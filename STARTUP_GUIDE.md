# OceanView Resort - Startup & Troubleshooting Guide

## Quick Start

### 1. Prerequisites
- **Windows 10/11** with Administrator rights
- **XAMPP 8.0+** installed (includes Apache, MySQL/MariaDB, PHP, Tomcat)
- **Java 17+** installed
- **Maven** (included with NetBeans 24+)

### 2. Start Services (Administrator Command Prompt)
```batch
cd c:\xampp
xampp_start.exe
```

Or manually start:
- Open XAMPP Control Panel → Click "Start" on Apache, MySQL, Tomcat

### 3. Load Database Schema
Run ONCE to initialize the database:
```bash
mysql -u root -p < c:\Users\LENOVO\OneDrive\Desktop\GitHub\System\resort.sql
# (Press Enter if asked for password - default is empty)
```

### 4. Deploy Application
```batch
cd c:\Users\LENOVO\OneDrive\Desktop\GitHub\System
start_resort_system.bat
```

The system will:
- Build the application with Maven
- Deploy to Tomcat
- Launch browser at `http://localhost:8080/OceanViewResort`

---

## Demo Login Credentials

| Username | Password | Role |
|----------|----------|------|
| admin    | admin    | Admin |
| staff    | staff    | Staff |

> These credentials must exist in the `users` table. Run the `resort.sql` script to add them.

---

## Common Issues & Fixes

### ❌ "Cannot connect to server"
**Causes & Solutions:**

1. **MySQL/MariaDB not running**
   - Open XAMPP Control Panel
   - Click "Start" next to MySQL
   - Wait 5 seconds for startup

2. **Database not initialized**
   - Open Command Prompt (Admin)
   - Run: `mysql -u root -p < resort.sql`
   - Press Enter for empty password

3. **Wrong port or hostname**
   - Check `DatabaseConnection.java` 
   - Default: `localhost:3306/resort`
   - Change host/port if MySQL runs on different address

4. **Tomcat not running**
   - Check XAMPP Control Panel
   - Ensure Tomcat is running on port 8080
   - Check `http://localhost:8080/` - should show Tomcat home

### ❌ "Invalid username or password"
**Causes & Solutions:**

1. **User not in database**
   - Check if `users` table has your credentials
   - Query: `SELECT * FROM users;`
   - If empty, run `resort.sql` to populate demo users

2. **Wrong credentials**
   - Use: `admin` / `admin` (demo account)
   - Check your username spelling

3. **Database schema mismatch**
   - Delete the `resort` database
   - Run `resort.sql` to recreate with correct structure

### ❌ Build fails with "mvn: not found"
**Causes & Solutions:**

1. **Maven not in PATH**
   - The `start_resort_system.bat` script automatically adds Maven to PATH
   - If still failing, check `MAVEN_HOME` in the .bat file

2. **Java not installed**
   - Run `java -version` in Command Prompt
   - If not found, install Java 17+ from oracle.com
   - Update `JAVA_HOME` in the .bat file

### ❌ Port already in use
**Causes & Solutions:**

1. **Port 8080 (Tomcat)**
   - Find what's using it: `netstat -ano | findstr :8080`
   - Kill the process or change Tomcat port in `server.xml`

2. **Port 3306 (MySQL)**
   - Find what's using it: `netstat -ano | findstr :3306`
   - Change MySQL port in `my.ini` (in XAMPP folder)

3. **Port 80/443 (Apache)**
   - Same as above; these are less critical for this app

---

## Database Setup Details

### Tables Created by resort.sql:
- **users** - Login credentials and roles
- **guests** - Guest information
- **rooms** - Room inventory and pricing
- **reservations** - Booking records
- **billing** - Checkout and payment records

### Demo Data Included:
- Admin user: `admin / admin`
- Staff user: `staff / staff`
- 13 sample rooms (101-113)
- 5 sample guests
- 5 sample reservations

---

## Environment Variables (for Bat Files)

The `start_resort_system.bat` script uses these:

```batch
JAVA_HOME=C:\Program Files\Java\jdk-17
MAVEN_HOME=C:\Program Files\NetBeans-24\netbeans\java\maven
TOMCAT_HOME=C:\xampp\tomcat
```

**If you have different installation paths:**
1. Edit `start_resort_system.bat`
2. Update the paths above to match your system
3. Save and run again

---

## Verify Installation

### 1. Check Services Running
```powershell
# Open PowerShell and run:
netstat -ano | findstr LISTENING

# Look for:
#  Port 80/443 (Apache)
#  Port 3306 (MySQL)
#  Port 8080 (Tomcat)
```

### 2. Test MySQL Connection
```bash
mysql -u root
# Should show MySQL prompt: mysql>
# Type 'exit' to quit
```

### 3. Test Tomcat
Visit `http://localhost:8080` in browser
Should show Tomcat default home page

### 4. Test Application
Visit `http://localhost:8080/OceanViewResort`
Should show login page

---

## Architecture Overview

```
┌─ Frontend (index.html, dashboard.html)
│  └─ Vanilla JavaScript with Fetch API
│
├─ Backend (Java Servlets - Tomcat 8.5)
│  ├─ LoginServlet - Authentication
│  ├─ GuestServlet - Guest CRUD
│  ├─ RoomServlet - Room Management
│  ├─ ReservationServlet - Booking
│  └─ BillingServlet - Checkout
│
└─ Database (MySQL/MariaDB)
   └─ resort database with 5 tables
```

---

## Support

For detailed information, check:
- [Javadoc] in source code comments
- [README.md] in project root
- [resort.sql] for database schema

**Key Files:**
- Build script: `start_resort_system.bat`
- Database: `resort.sql`, `repair_rooms.sql`
- Source: `OceanViewResort/src/main/`
- Configuration: `DatabaseConnection.java`

---

## Notes

- This system is designed for **development & educational use**
- Passwords stored as plain-text (not production-ready)
- Session timeout: 30 minutes
- All requests require authentication (except /login, /logout)
- CORS not enabled (same-origin requests only)

---

**Last Updated:** March 22, 2026
**Version:** 3.0 (with improved error handling)
