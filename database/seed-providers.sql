USE instaaid_db;

-- Demo provider password is: password
SET @demo_password = '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy';

INSERT IGNORE INTO users (email, password, full_name, phone, role, address, city, latitude, longitude, enabled)
VALUES
    ('dr.aisha.khan@instaaid.com', @demo_password, 'Dr. Aisha Khan', '+92 300 1112233', 'DOCTOR', 'Clifton Medical Centre', 'Karachi', 24.8138, 67.0300, TRUE),
    ('dr.rajesh.mehta@instaaid.com', @demo_password, 'Dr. Rajesh Mehta', '+92 301 2223344', 'DOCTOR', 'PECHS Health Clinic', 'Karachi', 24.8740, 67.0590, TRUE),
    ('nurse.priya.nair@instaaid.com', @demo_password, 'Priya Nair', '+92 302 3334455', 'NURSE', 'Defence View', 'Karachi', 24.8300, 67.0700, TRUE),
    ('nurse.umar.khan@instaaid.com', @demo_password, 'Umar Khan', '+92 303 4445566', 'NURSE', 'North Nazimabad Care Hub', 'Karachi', 24.9500, 67.0400, TRUE);

INSERT INTO provider_profiles (user_id, service_type, specialization, qualifications, experience_years, bio, hourly_rate, rating, total_reviews, is_verified, is_available, service_radius_km, clinic_address, clinic_latitude, clinic_longitude)
SELECT u.id, 'DOCTOR', 'Cardiology', 'MBBS, FCPS Cardiology', 12, 'Experienced cardiologist providing home consultations and follow-up care.', 120.00, 4.9, 128, TRUE, TRUE, 25.0, 'Clifton Medical Centre, Karachi', 24.8138, 67.0300
FROM users u WHERE u.email = 'dr.aisha.khan@instaaid.com'
  AND NOT EXISTS (SELECT 1 FROM provider_profiles p WHERE p.user_id = u.id);

INSERT INTO provider_profiles (user_id, service_type, specialization, qualifications, experience_years, bio, hourly_rate, rating, total_reviews, is_verified, is_available, service_radius_km, clinic_address, clinic_latitude, clinic_longitude)
SELECT u.id, 'DOCTOR', 'Internal Medicine', 'MBBS, MD Medicine', 9, 'Primary care physician focused on chronic disease management and home visits.', 100.00, 4.7, 94, TRUE, TRUE, 30.0, 'PECHS Health Clinic, Karachi', 24.8740, 67.0590
FROM users u WHERE u.email = 'dr.rajesh.mehta@instaaid.com'
  AND NOT EXISTS (SELECT 1 FROM provider_profiles p WHERE p.user_id = u.id);

INSERT INTO provider_profiles (user_id, service_type, specialization, qualifications, experience_years, bio, hourly_rate, rating, total_reviews, is_verified, is_available, service_radius_km, clinic_address, clinic_latitude, clinic_longitude)
SELECT u.id, 'HOME_NURSE', 'Post-operative Care', 'BSc Nursing, Registered Nurse', 8, 'Skilled home nurse for wound care, recovery monitoring, and medication support.', 55.00, 4.8, 76, TRUE, TRUE, 20.0, 'Defence View, Karachi', 24.8300, 67.0700
FROM users u WHERE u.email = 'nurse.priya.nair@instaaid.com'
  AND NOT EXISTS (SELECT 1 FROM provider_profiles p WHERE p.user_id = u.id);

INSERT INTO provider_profiles (user_id, service_type, specialization, qualifications, experience_years, bio, hourly_rate, rating, total_reviews, is_verified, is_available, service_radius_km, clinic_address, clinic_latitude, clinic_longitude)
SELECT u.id, 'HOME_NURSE', 'Elderly Care', 'Diploma in Nursing, First Aid Certified', 6, 'Compassionate home nursing for elderly patients and long-term care routines.', 45.00, 4.6, 58, TRUE, TRUE, 25.0, 'North Nazimabad Care Hub, Karachi', 24.9500, 67.0400
FROM users u WHERE u.email = 'nurse.umar.khan@instaaid.com'
  AND NOT EXISTS (SELECT 1 FROM provider_profiles p WHERE p.user_id = u.id);

INSERT INTO provider_service_areas (provider_id, area_name, postal_code, city, latitude, longitude, max_radius_km)
SELECT p.id, 'Clifton', '75600', 'Karachi', 24.8138, 67.0300, 25.0
FROM provider_profiles p JOIN users u ON u.id = p.user_id
WHERE u.email = 'dr.aisha.khan@instaaid.com'
  AND NOT EXISTS (SELECT 1 FROM provider_service_areas a WHERE a.provider_id = p.id AND a.area_name = 'Clifton');

INSERT INTO provider_service_areas (provider_id, area_name, postal_code, city, latitude, longitude, max_radius_km)
SELECT p.id, 'PECHS', '75400', 'Karachi', 24.8740, 67.0590, 30.0
FROM provider_profiles p JOIN users u ON u.id = p.user_id
WHERE u.email = 'dr.rajesh.mehta@instaaid.com'
  AND NOT EXISTS (SELECT 1 FROM provider_service_areas a WHERE a.provider_id = p.id AND a.area_name = 'PECHS');

INSERT INTO provider_service_areas (provider_id, area_name, postal_code, city, latitude, longitude, max_radius_km)
SELECT p.id, 'Defence View', '75500', 'Karachi', 24.8300, 67.0700, 20.0
FROM provider_profiles p JOIN users u ON u.id = p.user_id
WHERE u.email = 'nurse.priya.nair@instaaid.com'
  AND NOT EXISTS (SELECT 1 FROM provider_service_areas a WHERE a.provider_id = p.id AND a.area_name = 'Defence View');

INSERT INTO provider_service_areas (provider_id, area_name, postal_code, city, latitude, longitude, max_radius_km)
SELECT p.id, 'North Nazimabad', '74600', 'Karachi', 24.9500, 67.0400, 25.0
FROM provider_profiles p JOIN users u ON u.id = p.user_id
WHERE u.email = 'nurse.umar.khan@instaaid.com'
  AND NOT EXISTS (SELECT 1 FROM provider_service_areas a WHERE a.provider_id = p.id AND a.area_name = 'North Nazimabad');

INSERT INTO provider_availabilities (provider_id, day_of_week, start_time, end_time, is_booked, is_active)
SELECT p.id, 'MONDAY', '09:00:00', '17:00:00', FALSE, TRUE
FROM provider_profiles p JOIN users u ON u.id = p.user_id
WHERE u.email IN ('dr.aisha.khan@instaaid.com', 'dr.rajesh.mehta@instaaid.com', 'nurse.priya.nair@instaaid.com', 'nurse.umar.khan@instaaid.com')
  AND NOT EXISTS (SELECT 1 FROM provider_availabilities a WHERE a.provider_id = p.id AND a.day_of_week = 'MONDAY');

SELECT p.id, u.full_name, p.service_type, p.specialization, p.rating, p.hourly_rate, u.city
FROM provider_profiles p JOIN users u ON u.id = p.user_id
ORDER BY p.service_type, p.rating DESC;
