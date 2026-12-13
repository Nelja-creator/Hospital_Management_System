-- seed.sql
-- Run this AFTER schema.sql, inside the hospital_db database.
-- It is safe to run more than once: nothing is inserted twice.

USE hospital_db;

-- Roles used by the dashboard (1 = Admin, 2 = Doctor, 3 = Receptionist)
INSERT IGNORE INTO roles (role_id, role_name) VALUES
    (1, 'Admin'),
    (2, 'Doctor'),
    (3, 'Receptionist');

