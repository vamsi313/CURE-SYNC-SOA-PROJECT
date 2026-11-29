-- Automated PostgreSQL Initialization for CureSync Microservices
CREATE DATABASE curesync_auth;
CREATE DATABASE curesync_doctor;
CREATE DATABASE curesync_appointment;
CREATE DATABASE curesync_billing;

-- Seed data for Doctor Service in curesync_doctor
\c curesync_doctor;

CREATE TABLE IF NOT EXISTS doctors (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    specialization VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone VARCHAR(50),
    facility VARCHAR(255),
    consultation_fee NUMERIC(10, 2),
    user_id BIGINT
);

CREATE TABLE IF NOT EXISTS doctor_schedules (
    id BIGSERIAL PRIMARY KEY,
    doctor_id BIGINT NOT NULL,
    date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    available BOOLEAN NOT NULL DEFAULT true
);

INSERT INTO doctors (id, name, specialization, email, phone, facility, consultation_fee, user_id)
VALUES 
(7, 'Dr. Venkateswara Rao', 'General Physician', 'venkat.genmed@cityhospitalvja.com', '9848078901', 'Capital Hospital, Suryaraopeta, Vijayawada', 400.00, 7),
(12, 'Dr. Ananya Sen', 'General Physician', 'ananya.genphysician@cityhospital.com', '9876543211', 'Apollo Clinic', 500.00, 15)
ON CONFLICT (id) DO NOTHING;

INSERT INTO doctor_schedules (doctor_id, date, start_time, end_time, available)
VALUES
(7, '2026-12-01', '09:00:00', '09:30:00', true),
(7, '2026-12-01', '10:00:00', '10:30:00', true),
(7, '2026-12-02', '11:00:00', '11:30:00', true),
(12, '2026-12-01', '14:00:00', '14:30:00', true),
(12, '2026-12-01', '15:00:00', '15:30:00', true),
(12, '2026-12-02', '16:00:00', '16:30:00', true)
ON CONFLICT DO NOTHING;
