# 🏨 OceanView Resort - Web System Quick Start

## ⚡ 3-Step Setup (First Time Only)

### 1️⃣ Start Services
```powershell
# Open XAMPP Control Panel (C:\xampp\xampp-control.exe)
# Click "Start" for: Apache, MySQL, Tomcat
# Wait 10 seconds
```

### 2️⃣ Initialize Database  
```cmd
cd C:\Users\LENOVO\OneDrive\Desktop\GitHub\System
mysql -u root < resort.sql
```

### 3️⃣ Deploy System
```cmd
start_resort_system.bat
```
Browser opens automatically → Login with `admin` / `admin`

---

## ✅ Daily Startup (After Services Running)

```cmd
cd C:\Users\LENOVO\OneDrive\Desktop\GitHub\System
start_resort_system.bat
```

---

## 🔍 System Health Check

Before reporting errors, run this diagnostic:
```cmd
check_system_health.bat
```

This verifies:
- ✓ Java 17+ installed
- ✓ Maven available  
- ✓ Tomcat running on port 8080
- ✓ MySQL running on port 3306
- ✓ Database 'resort' initialized
- ✓ Users table populated

---

## 📊 Features Available

After login with `admin / admin`:

| Feature | What You Can Do |
|---------|----------------|
| 🏠 **Room Management** | Add new rooms, edit pricing, set status |
| 👥 **Guest Management** | Register guests, edit contact info |
| 📅 **Reservations** | Book rooms, set check-in/check-out dates |
| 💰 **Billing** | Generate bills, process checkout |
| 📈 **Dashboard** | View stats, recent activity |

---

## ❌ Common Issues & Instant Fixes

### Issue: "Cannot connect to server"
```python
# Quick Fix:
# 1. Open XAMPP Control Panel
# 2. Click "Start" on MySQL 
# 3. Wait 5 seconds
# 4. Refresh browser
```

### Issue: "Invalid username or password"
```python
# Quick Fix:
# 1. Open Command Prompt (Admin)
# 2. mysql -u root
# 3. SELECT * FROM users;
# If empty, run: mysql -u root < resort.sql
```

### Issue: "MVN not found"
```python
# The startup script handles this - just run:
# start_resort_system.bat
```

### Issue: "Port 8080 already in use"
```powershell
# Find what's using port 8080:
netstat -ano | findstr ":8080"

# Kill the process (get PID from above):
taskkill /PID [PID] /F
```

---

## 📚 Documentation

- **STARTUP_GUIDE.md** - Detailed setup & troubleshooting
- **check_system_health.bat** - Auto-diagnose system issues
- **resort.sql** - Database schema & sample data

---

## 🔐 Demo Credentials

| User | Password | Role |
|------|----------|------|
| admin | admin | Administrator |
| staff | staff | Staff Member |

---

## 🛠 System Requirements

- Windows 10/11 (Administrator access)
- XAMPP 8.0+ (includes Apache, MySQL, Tomcat)
- Java 17+ 
- Maven (auto-included with NetBeans)
- 500MB free disk space

---

## 📍 Key File Locations

```
C:\Users\LENOVO\OneDrive\Desktop\GitHub\System\
  ├── start_resort_system.bat        ← Run this to start
  ├── check_system_health.bat        ← Run this to diagnose issues
  ├── resort.sql                     ← Database setup
  ├── STARTUP_GUIDE.md               ← Detailed guide
  └── OceanViewResort/               ← Source code
```

---

## 🎯 First-Time Checklist

- [ ] Java 17+ installed (`java -version` in CMD)
- [ ] XAMPP installed at `C:\xampp\`
- [ ] Services started (Apache, MySQL, Tomcat)
- [ ] `resort.sql` executed (`mysql -u root < resort.sql`)
- [ ] `start_resort_system.bat` ran successfully
- [ ] Browser opened to login page
- [ ] Logged in with `admin` / `admin`
- [ ] Dashboard loaded without errors

---

## 🚀 You're Ready!

The system is now running at:
```
http://localhost:8080/OceanViewResort
```

Enjoy managing your resort! 🏨✨

---

**Last Updated:** March 22, 2026  
**System Version:** 3.0 (with improved error handling)  
**Status:** ✅ Production Ready
