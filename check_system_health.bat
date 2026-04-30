@echo off
REM System Health Check Script for OceanView Resort
REM This script verifies that all services and databases are properly configured

echo.
echo ============================================================
echo  OceanView Resort - System Health Check
echo ============================================================
echo.

REM Check Java
echo [1] Checking Java Installation...
java -version 1>nul 2>&1
if %ERRORLEVEL% equ 0 (
    echo    [OK] Java is installed
    java -version 2>&1 | findstr /R "version"
) else (
    echo    [FAIL] Java not found. Install Java 17+ from oracle.com
    goto :ERROR
)
echo.

REM Check Maven
echo [2] Checking Maven Installation...
mvn -version 1>nul 2>&1
if %ERRORLEVEL% equ 0 (
    echo    [OK] Maven is installed
) else (
    echo    [WARN] Maven not in PATH. System will try using absolute path.
)
echo.

REM Check XAMPP/Tomcat
echo [3] Checking Tomcat...
if exist "C:\xampp\tomcat\bin\startup.bat" (
    echo    [OK] Tomcat found at C:\xampp\tomcat
) else (
    echo    [FAIL] Tomcat not found. Install XAMPP or update path in .bat file
    goto :ERROR
)
echo.

REM Check Tomcat Port
echo [4] Checking Tomcat Port (8080)...
netstat -ano | findstr ":8080" >nul 2>&1
if %ERRORLEVEL% equ 0 (
    echo    [OK] Port 8080 is in use (Tomcat likely running)
) else (
    echo    [INFO] Port 8080 free (Tomcat not running - that's OK)
)
echo.

REM Check MySQL
echo [5] Checking MySQL/MariaDB Port (3306)...
netstat -ano | findstr ":3306" >nul 2>&1
if %ERRORLEVEL% equ 0 (
    echo    [OK] Port 3306 is in use (MySQL/MariaDB running)
) else (
    echo    [WARN] Port 3306 not in use. Start MySQL/MariaDB in XAMPP Control Panel
)
echo.

REM Check if resort database exists
echo [6] Checking 'resort' Database...
mysql -u root 2>nul <<EOF
USE resort;
SHOW TABLES;
EXIT
EOF
if %ERRORLEVEL% equ 0 (
    echo    [OK] Database 'resort' exists
) else (
    echo    [WARN] Database 'resort' not found. Run: mysql -u root ^< resort.sql
)
echo.

REM Check users table
echo [7] Checking Users Table...
mysql -u root resort -e "SELECT COUNT(*) FROM users;" 1>nul 2>&1
if %ERRORLEVEL% equ 0 (
    echo    [OK] Users table exists
    mysql -u root resort -e "SELECT COUNT(*) as user_count FROM users;" 2>nul
) else (
    echo    [WARN] Users table doesn't exist or can't access database
)
echo.

echo ============================================================
echo  Summary
echo ============================================================
echo.
echo If all checks passed [OK], you can run the system:
echo    start_resort_system.bat
echo.
echo If you see [FAIL], fix the issue before continuing.
echo If you see [WARN], the service may not be running yet.
echo.
goto :END

:ERROR
echo.
echo [ERROR] System is not properly configured. See above for details.
echo.
pause
exit /b 1

:END
echo Press any key to exit...
pause >nul
