-- =====================================================================
-- InstaAid Healthcare Coordination Platform Database Schema
-- MySQL 8.0 DDL Script
-- =====================================================================

CREATE DATABASE IF NOT EXISTS instaaid_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE instaaid_db;

-- 1. Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    role VARCHAR(20) NOT NULL,
    address VARCHAR(255),
    city VARCHAR(100),
    latitude DOUBLE,
    longitude DOUBLE,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_user_email (email),
    INDEX idx_user_role (role)
) ENGINE=InnoDB;

-- 2. Provider Profiles Table
CREATE TABLE IF NOT EXISTS provider_profiles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    service_type VARCHAR(50) NOT NULL, -- DOCTOR, HOME_NURSE, AMBULANCE, PHARMACY
    specialization VARCHAR(150),
    qualifications VARCHAR(255),
    experience_years INT DEFAULT 0,
    bio TEXT,
    hourly_rate DECIMAL(10,2) DEFAULT 0.00,
    rating DOUBLE DEFAULT 5.0,
    total_reviews INT DEFAULT 0,
    is_verified BOOLEAN DEFAULT TRUE,
    is_available BOOLEAN DEFAULT TRUE,
    service_radius_km DOUBLE DEFAULT 25.0,
    clinic_address VARCHAR(255),
    clinic_latitude DOUBLE,
    clinic_longitude DOUBLE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_provider_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_service_type (service_type),
    INDEX idx_provider_rating (rating)
) ENGINE=InnoDB;

-- 3. Provider Skills Table
CREATE TABLE IF NOT EXISTS provider_skills (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    provider_id BIGINT NOT NULL,
    skill_name VARCHAR(100) NOT NULL,
    proficiency_level VARCHAR(50) DEFAULT 'ADVANCED',
    certified BOOLEAN DEFAULT TRUE,
    CONSTRAINT fk_skill_provider FOREIGN KEY (provider_id) REFERENCES provider_profiles(id) ON DELETE CASCADE,
    INDEX idx_skill_name (skill_name)
) ENGINE=InnoDB;

-- 4. Provider Service Areas Table
CREATE TABLE IF NOT EXISTS provider_service_areas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    provider_id BIGINT NOT NULL,
    area_name VARCHAR(100) NOT NULL,
    postal_code VARCHAR(20),
    city VARCHAR(100),
    latitude DOUBLE,
    longitude DOUBLE,
    max_radius_km DOUBLE DEFAULT 20.0,
    CONSTRAINT fk_area_provider FOREIGN KEY (provider_id) REFERENCES provider_profiles(id) ON DELETE CASCADE,
    INDEX idx_area_name (area_name)
) ENGINE=InnoDB;

-- 5. Provider Availability Schedule Table
CREATE TABLE IF NOT EXISTS provider_availabilities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    provider_id BIGINT NOT NULL,
    day_of_week VARCHAR(20), -- MONDAY, TUESDAY, etc.
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    specific_date DATE,
    is_booked BOOLEAN DEFAULT FALSE,
    is_active BOOLEAN DEFAULT TRUE,
    CONSTRAINT fk_avail_provider FOREIGN KEY (provider_id) REFERENCES provider_profiles(id) ON DELETE CASCADE,
    INDEX idx_avail_day_time (provider_id, day_of_week, start_time, end_time)
) ENGINE=InnoDB;

-- 6. Bookings Table
CREATE TABLE IF NOT EXISTS bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_reference VARCHAR(50) NOT NULL UNIQUE,
    patient_id BIGINT NOT NULL,
    provider_id BIGINT NOT NULL,
    service_type VARCHAR(50) NOT NULL,
    service_name VARCHAR(100),
    scheduled_date DATE NOT NULL,
    scheduled_time TIME NOT NULL,
    duration_hours DOUBLE DEFAULT 1.0,
    status VARCHAR(50) NOT NULL DEFAULT 'CONFIRMED', -- PENDING, CONFIRMED, COMPLETED, CANCELLED, REASSIGNMENT_REQUIRED
    notes TEXT,
    total_fee DECIMAL(10,2) DEFAULT 0.00,
    patient_address VARCHAR(255),
    patient_latitude DOUBLE,
    patient_longitude DOUBLE,
    cancelled_by VARCHAR(50),
    cancellation_reason VARCHAR(255),
    reassignment_status VARCHAR(50), -- NONE, PENDING_SELECTION, REASSIGNED
    previous_provider_id BIGINT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_booking_patient FOREIGN KEY (patient_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_booking_provider FOREIGN KEY (provider_id) REFERENCES provider_profiles(id) ON DELETE CASCADE,
    INDEX idx_booking_patient (patient_id),
    INDEX idx_booking_provider (provider_id),
    INDEX idx_booking_date (scheduled_date)
) ENGINE=InnoDB;

-- 7. Care Continuity Plans Table
CREATE TABLE IF NOT EXISTS care_plans (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    doctor_id BIGINT NOT NULL,
    booking_id BIGINT,
    title VARCHAR(150) NOT NULL,
    diagnosis_summary TEXT,
    clinical_instructions TEXT,
    dietary_advice TEXT,
    exercise_advice TEXT,
    follow_up_date DATE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_care_patient FOREIGN KEY (patient_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_care_doctor FOREIGN KEY (doctor_id) REFERENCES provider_profiles(id) ON DELETE CASCADE,
    CONSTRAINT fk_care_booking FOREIGN KEY (booking_id) REFERENCES bookings(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 8. Care Tasks Table
CREATE TABLE IF NOT EXISTS care_tasks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    care_plan_id BIGINT NOT NULL,
    patient_id BIGINT NOT NULL,
    nurse_id BIGINT,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    task_type VARCHAR(50) DEFAULT 'NURSING_CARE', -- NURSING_CARE, VITALS_CHECK, MEDICATION, PHYSICAL_THERAPY
    due_date DATE,
    due_time TIME,
    is_completed BOOLEAN DEFAULT FALSE,
    completed_at DATETIME,
    handover_notes TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_plan FOREIGN KEY (care_plan_id) REFERENCES care_plans(id) ON DELETE CASCADE,
    CONSTRAINT fk_task_patient FOREIGN KEY (patient_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_task_nurse FOREIGN KEY (nurse_id) REFERENCES provider_profiles(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 9. Care Reminders Table
CREATE TABLE IF NOT EXISTS care_reminders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    care_plan_id BIGINT,
    patient_id BIGINT NOT NULL,
    reminder_type VARCHAR(50) DEFAULT 'MEDICATION', -- MEDICATION, HYDRATION, EXERCISE, APPOINTMENT
    title VARCHAR(150) NOT NULL,
    message VARCHAR(255),
    reminder_time TIME NOT NULL,
    frequency VARCHAR(50) DEFAULT 'DAILY', -- DAILY, TWICE_DAILY, WEEKLY
    is_active BOOLEAN DEFAULT TRUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_reminder_patient FOREIGN KEY (patient_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- 10. Family Caregiver Authorizations Table
CREATE TABLE IF NOT EXISTS caregiver_authorizations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    caregiver_id BIGINT NOT NULL,
    relationship VARCHAR(50) DEFAULT 'FAMILY_MEMBER', -- SPOUSE, CHILD, PARENT, SIBLING, GUARDIAN
    permission_level VARCHAR(50) DEFAULT 'FULL_CARE', -- VIEW_ONLY, FULL_CARE
    is_active BOOLEAN DEFAULT TRUE,
    authorized_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_auth_patient FOREIGN KEY (patient_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_auth_caregiver FOREIGN KEY (caregiver_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY uk_patient_caregiver (patient_id, caregiver_id)
) ENGINE=InnoDB;

-- 11. Pharmacies Table
CREATE TABLE IF NOT EXISTS pharmacies (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    pharmacy_name VARCHAR(150) NOT NULL,
    license_number VARCHAR(100) NOT NULL,
    address VARCHAR(255) NOT NULL,
    city VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100),
    is_verified BOOLEAN DEFAULT TRUE,
    rating DOUBLE DEFAULT 4.9,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_pharmacy_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- 12. Medicines Table
CREATE TABLE IF NOT EXISTS medicines (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pharmacy_id BIGINT NOT NULL,
    name VARCHAR(150) NOT NULL,
    generic_name VARCHAR(150),
    category VARCHAR(100),
    dosage_form VARCHAR(50), -- TABLET, SYRUP, INJECTION, CAPSULE
    strength VARCHAR(50),
    manufacturer VARCHAR(100),
    unit_price DECIMAL(10,2) NOT NULL,
    stock_quantity INT NOT NULL DEFAULT 100,
    requires_prescription BOOLEAN DEFAULT FALSE,
    description TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_med_pharmacy FOREIGN KEY (pharmacy_id) REFERENCES pharmacies(id) ON DELETE CASCADE,
    INDEX idx_med_name (name),
    INDEX idx_med_category (category)
) ENGINE=InnoDB;

-- 13. Prescriptions Table
CREATE TABLE IF NOT EXISTS prescriptions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    doctor_id BIGINT,
    doctor_name VARCHAR(100),
    image_url TEXT,
    notes TEXT,
    status VARCHAR(50) DEFAULT 'PENDING_VERIFICATION', -- PENDING_VERIFICATION, VERIFIED, REJECTED
    verification_notes VARCHAR(255),
    verified_by_pharmacy_id BIGINT,
    uploaded_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    verified_at DATETIME,
    CONSTRAINT fk_rx_patient FOREIGN KEY (patient_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_rx_doctor FOREIGN KEY (doctor_id) REFERENCES provider_profiles(id) ON DELETE SET NULL,
    CONSTRAINT fk_rx_pharmacy FOREIGN KEY (verified_by_pharmacy_id) REFERENCES pharmacies(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 14. Medicine Orders Table
CREATE TABLE IF NOT EXISTS medicine_orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_reference VARCHAR(50) NOT NULL UNIQUE,
    patient_id BIGINT NOT NULL,
    pharmacy_id BIGINT NOT NULL,
    prescription_id BIGINT,
    total_amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(50) DEFAULT 'PENDING_VERIFICATION', -- PENDING_VERIFICATION, VERIFIED, CONFIRMED, PREPARING, OUT_FOR_DELIVERY, DELIVERED, CANCELLED
    delivery_address VARCHAR(255) NOT NULL,
    delivery_city VARCHAR(100),
    contact_phone VARCHAR(20),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_order_patient FOREIGN KEY (patient_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_order_pharmacy FOREIGN KEY (pharmacy_id) REFERENCES pharmacies(id) ON DELETE CASCADE,
    CONSTRAINT fk_order_rx FOREIGN KEY (prescription_id) REFERENCES prescriptions(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 15. Order Items Table
CREATE TABLE IF NOT EXISTS order_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    medicine_id BIGINT NOT NULL,
    medicine_name VARCHAR(150) NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    CONSTRAINT fk_item_order FOREIGN KEY (order_id) REFERENCES medicine_orders(id) ON DELETE CASCADE,
    CONSTRAINT fk_item_medicine FOREIGN KEY (medicine_id) REFERENCES medicines(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- 16. Ambulance Requests Table
CREATE TABLE IF NOT EXISTS ambulance_requests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    request_reference VARCHAR(50) NOT NULL UNIQUE,
    patient_id BIGINT NOT NULL,
    ambulance_provider_id BIGINT,
    request_type VARCHAR(50) DEFAULT 'STANDARD_TRANSFER', -- EMERGENCY_ASSISTANCE, STANDARD_TRANSFER, ICU_SUPPORT
    pickup_address VARCHAR(255) NOT NULL,
    pickup_city VARCHAR(100),
    pickup_latitude DOUBLE,
    pickup_longitude DOUBLE,
    dropoff_address VARCHAR(255),
    patient_condition VARCHAR(255),
    status VARCHAR(50) DEFAULT 'REQUESTED', -- REQUESTED, ACCEPTED, EN_ROUTE, ARRIVED, COMPLETED, CANCELLED
    estimated_eta_minutes INT DEFAULT 15,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_amb_patient FOREIGN KEY (patient_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_amb_provider FOREIGN KEY (ambulance_provider_id) REFERENCES provider_profiles(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 17. Subscription Plans Table
CREATE TABLE IF NOT EXISTS subscription_plans (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    code VARCHAR(50) NOT NULL UNIQUE,
    tier VARCHAR(50) NOT NULL, -- BASIC, FAMILY, PREMIUM
    monthly_price DECIMAL(10,2) NOT NULL,
    annual_price DECIMAL(10,2) NOT NULL,
    features_json TEXT,
    max_family_members INT DEFAULT 1,
    discount_percentage DOUBLE DEFAULT 0.0,
    is_active BOOLEAN DEFAULT TRUE
) ENGINE=InnoDB;

-- 18. Patient Subscriptions Table
CREATE TABLE IF NOT EXISTS patient_subscriptions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    plan_id BIGINT NOT NULL,
    status VARCHAR(50) DEFAULT 'ACTIVE', -- ACTIVE, CANCELLED, EXPIRED
    billing_cycle VARCHAR(50) DEFAULT 'MONTHLY',
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    auto_renew BOOLEAN DEFAULT TRUE,
    payment_status VARCHAR(50) DEFAULT 'SIMULATED_PAID',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_sub_patient FOREIGN KEY (patient_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_sub_plan FOREIGN KEY (plan_id) REFERENCES subscription_plans(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- 19. Notifications Table
CREATE TABLE IF NOT EXISTS notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(150) NOT NULL,
    message TEXT NOT NULL,
    type VARCHAR(50) DEFAULT 'GENERAL', -- BOOKING, REASSIGNMENT, CARE_PLAN, MEDICATION, PHARMACY
    is_read BOOLEAN DEFAULT FALSE,
    reference_id BIGINT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_notif_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_unread (user_id, is_read)
) ENGINE=InnoDB;

-- 20. Audit Logs Table
CREATE TABLE IF NOT EXISTS audit_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    action_type VARCHAR(100) NOT NULL,
    entity_name VARCHAR(100) NOT NULL,
    entity_id BIGINT,
    performed_by_user_id BIGINT,
    details_json TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_audit_action (action_type)
) ENGINE=InnoDB;
