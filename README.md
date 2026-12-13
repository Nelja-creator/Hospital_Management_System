# Hospital Management System

A desktop application for managing a small hospital's patients, doctors, appointments, medical records, prescriptions and bills. Built with Java Swing and MySQL.

> **Note:** This is a learning project. Use fictional data only, never real patient information.

## Features

- **Secure login:** passwords are stored as BCrypt hashes, and login queries use prepared statements
- **Role-based menu access:** admin, doctor and receptionist roles see different parts of the dashboard
- **Six modules:** Patients, Doctors, Appointments, Medical Records, Prescriptions and Bills
- **Full create, read, update and delete** in every module, with the table loaded from the database
- **Search** by ID or name in each module
- **Validation:** checks that patients and doctors exist before saving, and blocks double-booking a doctor at the same date and time
- **Safe deletes:** asks for confirmation and warns if other records depend on the one you're deleting
- **Configurable database settings** in a file that is not committed to Git

## Screenshots

| Login | Dashboard |
|---|---|
| ![Login](screenshots/login.jpg) | ![Dashboard](screenshots/dashboard.jpg) |

| Patients | Appointments |
|---|---|
| ![Patients](screenshots/patients1.jpg) (screenshots/patients_update.jpg)| ![Appointments](screenshots/appointments.jpg) |

| Medical Records | Bills |
|---|---|
| ![Medical Records](screenshots/medical-records.jpg) | ![Bills](screenshots/bills.jpg) |

## Tech Stack

- **Java** (JDK 24, set in `pom.xml`)
- **Maven** for dependencies and builds
- **Java Swing** with the NetBeans GUI builder
- **FlatLaf** for the modern look and feel
- **MySQL 8** through **JDBC** (MySQL Connector/J)
- **BCrypt** (`at.favre.lib:bcrypt`) for password hashing

## Getting Started

### Prerequisites

- JDK 24 (or change `maven.compiler.release` in `pom.xml` to the version you have)
- MySQL Server and MySQL Workbench
- NetBeans, or Maven on the command line

### 1. Clone

```bash
git clone https://github.com/Nelja-creator/Hospital_Management_System.git
cd Hospital_Management_System
```

### 2. Set up the database

In MySQL Workbench, create the database and run the two scripts:

```sql
CREATE DATABASE hospital_db;
USE hospital_db;
```

Then run `schema.sql` (the tables), followed by `seed.sql` (the roles and a demo admin account).

### 3. Configure the connection

Copy the example file and fill in your own MySQL details:

```bash
copy config.example.properties config.properties
```

Edit `config.properties`:

```
db.url=jdbc:mysql://localhost:3306/hospital_db?zeroDateTimeBehavior=CONVERT_TO_NULL
db.user=root
db.password=your_password_here
```

`config.properties` is listed in `.gitignore`, so your password is never committed.

### 4. Run

- **NetBeans:** open the project, then choose **Run Project**
- **Command line:** `mvn compile exec:java`

The app starts from the `Hospital_Management_System` class and opens the login window.

### Create the first admin account

`seed.sql` adds the roles but no users, so nobody can log in with a published password.

1. Run the `HashPassword` class (in NetBeans, right-click it and choose **Run File**), type the password you want, and copy the hash it prints.
2. In MySQL, create your admin:

```sql
INSERT INTO users (username, password, role_id)
VALUES ('admin', 'PASTE_THE_HASH_HERE', 1);
```

3. Log in with that username and password.

## Database

| Table | Purpose |
|---|---|
| `users`, `roles` | Logins and their roles |
| `patients` | Patient details |
| `doctors` | Doctors, linked to a user account |
| `appointments` | Patient and doctor bookings |
| `medical_records` | Diagnoses and treatments |
| `prescriptions` | Medicines linked to a medical record |
| `bills` | Charges and payment status |

![Database diagram](screenshots/erd.png)

## Project Structure

```
Hospital_Management_System/
├── pom.xml
├── schema.sql
├── seed.sql
├── config.example.properties
├── screenshots/
└── src/main/java/com/mycompany/hospital_management_system/
    ├── Hospital_Management_System.java   # entry point
    ├── LoginFrame.java
    ├── AdminDashboard.java
    ├── PatientsPanel.java, DoctorPanel.java, AppoitnmetnsPanel.java,
    │   MedicalRecords.java, PrescriptionsPanel.java, BillsPanel.java
    ├── DatabaseConnection.java
    └── DbUtil.java
```

## Security Notes

- Passwords are hashed with BCrypt, never stored in plain text
- All database queries use prepared statements, which protects against SQL injection
- Database credentials live in `config.properties`, which is not committed
- The role system controls which menu buttons appear. It does not yet enforce permissions at the data level.

## Roadmap

- [ ] Password reset and change-password screen
- [ ] Enforce role permissions at the data level
- [ ] Build a runnable JAR
- [ ] Print or export bills as PDF
- [ ] Unit tests for the database layer

## Author

**Najati Nabukenya**, Computer Engineering student, ISBAT University
[LinkedIn](https://linkedin.com/in/nabukenya-najati-b64737334/) · [GitHub](https://github.com/Nelja-creator)