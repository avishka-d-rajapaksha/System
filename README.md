# OceanView Resort - Web System (Deployment Package)

The **deployment and operations package** for the OceanView Resort Hotel Management System. Contains startup scripts, database schemas, health check utilities, troubleshooting guides, and complete source code.

## Key Features

- **One-Click Deployment** — Automated startup via batch scripts
- **System Health Diagnostics** — Verifies Java, Maven, Tomcat, MySQL, and database status
- **Database Management** — SQL schema with sample data and repair scripts
- **Room Management** — Full CRUD for hotel rooms with pricing
- **Guest Management** — Registration and contact management
- **Reservation System** — Booking with check-in/check-out management
- **Billing System** — Invoice generation and checkout processing
- **Admin Dashboard** — Real-time statistics and activity monitoring
- **Role-Based Access** — Admin and staff roles

## Technologies & Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend application |
| Maven | Build automation |
| Apache Tomcat 8080 | Web server |
| MySQL (XAMPP) 3306 | Database server |
| HTML/CSS/JavaScript | Frontend UI |
| Batch Scripts (.bat) | Automation and deployment |
| SQL | Database schema and queries |

## Setup and Installation

1. **Prerequisites:** Java 17+, XAMPP 8.0+, 500MB disk space
2. Clone the repository:
   ```
   git clone https://github.com/avishka-d-rajapaksha/System.git
   ```
3. Start XAMPP services (Apache, MySQL, Tomcat)
4. Initialize the database:
   ```
   mysql -u root < resort.sql
   ```
5. Launch:
   ```
   start_resort_system.bat
   ```
6. Access at `http://localhost:8080/OceanViewResort`

## Demo Credentials

| User | Password | Role |
|------|----------|------|
| admin | admin | Administrator |
| staff | staff | Staff Member |

## Usage

- Run `check_system_health.bat` to diagnose issues
- See `QUICK_START.md` for detailed setup
- See `TROUBLESHOOTING.md` for common fixes
