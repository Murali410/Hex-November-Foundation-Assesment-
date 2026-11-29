use telehealth_hospital_management;

INSERT INTO users (id, username, password, is_active, role) VALUES
(1, 'harry', 'harry@123', 1, 'patient'),
(2, 'john', 'john@123', 1, 'patient'),
(3, 'ram', 'ram@123', 1, 'patient'),
(4, 'priya', 'priya@123', 1, 'patient'),
(5, 'dr_arun', 'arun@123', 1, 'doctor'),
(6, 'dr_meena', 'meena@123', 1, 'doctor'),
(7, 'dr_kumar', 'kumar@123', 1, 'doctor');

INSERT INTO contacts VALUES
(1, '9876543210', '9876500001', 'harry@gmail.com'),
(2, '9876543211', '9876500002', 'john@gmail.com'),
(3, '9876543212', NULL, 'ram@gmail.com'),
(4, '9876543213', NULL, 'priya@gmail.com'),
(5, '9876543214', '9876500005', 'arun@hospital.com'),
(6, '9876543215', NULL, 'meena@hospital.com'),
(7, '9876543216', NULL, 'kumar@hospital.com');

desc contacts;

INSERT INTO addresses (id, city, state, pincode) VALUES
(1, 'Chennai', 'Tamil Nadu', '600001'),
(2, 'Coimbatore', 'Tamil Nadu', '641001'),
(3, 'Madurai', 'Tamil Nadu', '625001'),
(4, 'Salem', 'Tamil Nadu', '636001'),
(5, 'Chennai', 'Tamil Nadu', '600028'),
(6, 'Bangalore', 'Karnataka', '560001'),
(7, 'Chennai', 'Tamil Nadu', '600040');


INSERT INTO spealists (id, spealist_at) VALUES
(1, 'Cardiology'),
(2, 'Dermatology'),
(3, 'General Medicine'),
(4, 'Pediatrics');


INSERT INTO medicines (id, medicine_name, is_active) VALUES
(1, 'Paracetamol', 1),
(2, 'Cetirizine', 1),
(3, 'Amoxicillin', 1),
(4, 'Vitamin D3', 1),
(5, 'Omeprazole', 1);



INSERT INTO patients
(id, name, age, date_of_birth, gender, users_id, contacts_id, addresses_id)
VALUES
(1, 'Harry', 22, '2004-03-15', 'Male', 1, 1, 1),
(2, 'John', 30, '1996-05-20', 'Male', 2, 2, 2),
(3, 'Ram', 25, '2001-08-10', 'Male', 3, 3, 3),
(4, 'Priya', 28, '1998-11-12', 'Female', 4, 4, 4);


INSERT INTO doctors
(id, name, consultation_fee, users_id, contacts_id, addresses_id)
VALUES
(1, 'Dr. Arun', 800, 5, 5, 5),
(2, 'Dr. Meena', 600, 6, 6, 6),
(3, 'Dr. Kumar', 500, 7, 7, 7);


INSERT INTO doctors_spealists (doctors_id, spealists_id) VALUES
(1, 1),
(1, 3),
(2, 2),
(3, 3),
(3, 4);


INSERT INTO appoinments
(id, appoinment_dateandtime, appoinment_time, status, patients_id, doctors_id)
VALUES
(1, '2026-11-29', '09:00 AM', 1, 1, 1),
(2, '2026-11-29', '11:00 AM', 1, 2, 2),

(3, '2026-11-30', '10:00 AM', 1, 3, 3),
(4, '2026-11-30', '02:00 PM', 1, 4, 1),

(5, '2026-12-01', '09:30 AM', 1, 1, 3),
(6, '2026-12-01', '04:00 PM', 1, 2, 1);


INSERT INTO consultations
(id, consultation_date, diagnosis, consultation_notes, appoinments_id)
VALUES
(1, '2026-11-29', 'Fever', 'Mild fever for two days', 1),
(2, '2026-11-29', 'Skin Allergy', 'Rashes on hands', 2),
(3, '2026-11-30', 'Cold', 'Cough and running nose', 3),
(4, '2026-11-30', 'Headache', 'Frequent headaches', 4),
(5, '2026-12-01', 'Vitamin Deficiency', 'Low vitamin levels', 5),
(6, '2026-12-01', 'Acidity', 'Stomach discomfort', 6);



INSERT INTO prescriptions
(id, `date`, consultations_id, appoinments_id,
 appoinments_patients_id, appoinments_doctors_id)
VALUES
(1, '2026-11-29', 1, 1, 1, 1),
(2, '2026-11-29', 2, 2, 2, 2),
(3, '2026-11-30', 3, 3, 3, 3),
(4, '2026-11-30', 4, 4, 4, 1),
(5, '2026-12-01', 5, 5, 1, 3),
(6, '2026-12-01', 6, 6, 2, 1);


INSERT INTO invoices
(id, invoice_date, appoinments_id,
 appoinments_patients_id, appoinments_doctors_id,
 consultation_fee, total_amount, payment_status)
VALUES
(1, '2026-11-29', 1, 1, 1, 800, 800, 1),
(2, '2026-11-29', 2, 2, 2, 600, 600, 1),
(3, '2026-11-30', 3, 3, 3, 500, 500, 0),
(4, '2026-11-30', 4, 4, 1, 800, 800, 1),
(5, '2026-12-01', 5, 1, 3, 500, 500, 0),
(6, '2026-12-01', 6, 2, 1, 800, 800, 1);


INSERT INTO prescription_details
(id, dosage, medicines_id, prescriptions_id)
VALUES
(1, '1 tablet twice daily', 1, 1),
(2, '1 tablet daily', 4, 1),

(3, '1 tablet daily', 2, 2),
(4, 'Apply twice daily', 3, 2),

(5, '1 tablet twice daily', 1, 3),
(6, '1 tablet daily', 2, 3),

(7, '1 tablet daily', 5, 4),
(8, '1 tablet daily', 4, 4),

(9, '1 tablet weekly', 4, 5),
(10, '1 tablet daily', 1, 5),

(11, '1 tablet before food', 5, 6),
(12, '1 tablet daily', 1, 6);



SELECT * FROM users;
SELECT * FROM patients;
SELECT * FROM doctors;
SELECT * FROM spealists;
SELECT * FROM doctors_spealists;
SELECT * FROM appoinments;
SELECT * FROM consultations;
SELECT * FROM medicines;
SELECT * FROM prescriptions;
SELECT * FROM prescription_details;
SELECT * FROM invoices;


-- Get complete patient details
SELECT
    p.id AS patient_id,
    p.name AS patient_name,
    p.age,
    p.gender,
    u.username,
    c.primary_number,
    c.alternative_number,
    c.mailid,
    a.city,
    a.state,
    a.pincode
FROM patients p
JOIN users u ON p.users_id = u.id
JOIN contacts c ON p.contacts_id = c.id
JOIN addresses a ON p.addresses_id = a.id;

--  Get doctor details
SELECT
    d.id AS doctor_id,
    d.name AS doctor_name,
    d.consultation_fee,
    u.username,
    c.primary_number,
    c.mailid,
    a.city,
    a.state
FROM doctors d
JOIN users u ON d.users_id = u.id
JOIN contacts c ON d.contacts_id = c.id
JOIN addresses a ON d.addresses_id = a.id;

-- Get doctors with their specializations
SELECT
    d.id,
    d.name AS doctor_name,
    s.spealist_at AS specialization
FROM doctors d
JOIN doctors_spealists ds
    ON d.id = ds.doctors_id
JOIN spealists s
    ON ds.spealists_id = s.id;
    
-- Get all appointments with patient and doctor names
SELECT
    a.id AS appointment_id,
    a.appoinment_dateandtime,
    a.appoinment_time,
    a.status,
    p.name AS patient_name,
    d.name AS doctor_name,
    d.consultation_fee
FROM appoinments a
JOIN patients p
    ON a.patients_id = p.id
JOIN doctors d
    ON a.doctors_id = d.id
ORDER BY a.appoinment_dateandtime;

-- Get consultation details with patient and doctor names
SELECT
    c.id AS consultation_id,
    c.consultation_date,
    p.name AS patient_name,
    d.name AS doctor_name,
    c.diagnosis,
    c.consultation_notes
FROM consultations c
JOIN appoinments a
    ON c.appoinments_id = a.id
JOIN patients p
    ON a.patients_id = p.id
JOIN doctors d
    ON a.doctors_id = d.id;
    
-- Get prescriptions with patient and doctor details
SELECT
    pr.id AS prescription_id,
    pr.date,
    p.name AS patient_name,
    d.name AS doctor_name,
    c.diagnosis
FROM prescriptions pr
JOIN consultations c
    ON pr.consultations_id = c.id
JOIN appoinments a
    ON pr.appoinments_id = a.id
   AND pr.appoinments_patients_id = a.patients_id
   AND pr.appoinments_doctors_id = a.doctors_id
JOIN patients p
    ON a.patients_id = p.id
JOIN doctors d
    ON a.doctors_id = d.id;
    
-- Get invoices with patient and doctor details
SELECT
    i.id AS invoice_id,
    i.invoice_date,
    p.name AS patient_name,
    d.name AS doctor_name,
    i.consultation_fee,
    i.total_amount,
    i.payment_status
FROM invoices i
JOIN appoinments a
    ON i.appoinments_id = a.id
   AND i.appoinments_patients_id = a.patients_id
   AND i.appoinments_doctors_id = a.doctors_id
JOIN patients p
    ON a.patients_id = p.id
JOIN doctors d
    ON a.doctors_id = d.id;
    
    


DELIMITER $$
CREATE PROCEDURE login(
    IN p_username VARCHAR(255),
    IN p_password VARCHAR(255),
    OUT p_role VARCHAR(255)
)
BEGIN
    DECLARE v_password VARCHAR(255);
    DECLARE v_role VARCHAR(255);
    DECLARE v_isactive BOOLEAN;

    -- Check whether username exists
    IF NOT EXISTS (
        SELECT 1
        FROM users
        WHERE username = p_username
    ) THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid credentials';
    END IF;

    -- Retrieve user details
    SELECT password, role, is_active
    INTO v_password, v_role, v_isactive
    FROM users
    WHERE username = p_username;

    -- Check password
    IF v_password <> p_password THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid credentials';
    END IF;

    -- Check account status
    IF v_isactive = FALSE THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'User is not active';
    END IF;

    -- Return role
    SET p_role = v_role;

END $$

SET @role = '';

CALL login('harry', 'harry@123', @role);

SELECT @role;

-- signup for doctor

DELIMITER $$

CREATE PROCEDURE patient_signup(
    IN p_name VARCHAR(45),
    IN p_age INT,
    IN p_dob DATE,
    IN p_gender VARCHAR(45),
    IN p_username VARCHAR(45),
    IN p_password VARCHAR(45),
    IN p_primary_number VARCHAR(45),
    IN p_alternative_number VARCHAR(45),
    IN p_mailid VARCHAR(45),
    IN p_city VARCHAR(45),
    IN p_state VARCHAR(45),
    IN p_pincode VARCHAR(45),
    OUT p_result VARCHAR(20)
)
BEGIN
    DECLARE v_user_id INT;
    DECLARE v_contact_id INT;
    DECLARE v_address_id INT;

    IF EXISTS (
        SELECT 1 FROM users
        WHERE username = p_username
    ) THEN

        SET p_result = 'failure';

    ELSE

        INSERT INTO users(username, password, is_active, role)
        VALUES(p_username, p_password, 1, 'patient');

        SET v_user_id = LAST_INSERT_ID();

        INSERT INTO contacts(primary_number, alternative_number, mailid)
        VALUES(p_primary_number, p_alternative_number, p_mailid);

        SET v_contact_id = LAST_INSERT_ID();

        INSERT INTO addresses(city, state, pincode)
        VALUES(p_city, p_state, p_pincode);

        SET v_address_id = LAST_INSERT_ID();

        INSERT INTO patients(name, age, date_of_birth, gender,
                             users_id, contacts_id, addresses_id)
        VALUES(p_name, p_age, p_dob, p_gender,
               v_user_id, v_contact_id, v_address_id);

        SET p_result = 'success';

    END IF;

END $$

SET @result = '';

CALL patient_signup(
    'John',
    21,
    '2005-11-23',
    'Male',
    'joe123',
    'joe@123',
    '9876543210',
    '9876501234',
    'joe@gmail.com',
    'Chennai',
    'Tamil Nadu',
    '600001',
    @result
);

SELECT @result;


-- doctor signup

DELIMITER $$

CREATE PROCEDURE doctor_signup(
    IN p_name VARCHAR(45),
    IN p_consultation_fee DOUBLE,
    IN p_username VARCHAR(45),
    IN p_password VARCHAR(45),
    IN p_primary_number VARCHAR(45),
    IN p_alternative_number VARCHAR(45),
    IN p_mailid VARCHAR(45),
    IN p_city VARCHAR(45),
    IN p_state VARCHAR(45),
    IN p_pincode VARCHAR(45),
    OUT p_result VARCHAR(20)
)
BEGIN
    DECLARE v_user_id INT;
    DECLARE v_contact_id INT;
    DECLARE v_address_id INT;

    IF EXISTS (
        SELECT 1 FROM users
        WHERE username = p_username
    ) THEN

        SET p_result = 'failure';

    ELSE

        INSERT INTO users(username, password, is_active, role)
        VALUES(p_username, p_password, 1, 'doctor');

        SET v_user_id = LAST_INSERT_ID();

        INSERT INTO contacts(primary_number, alternative_number, mailid)
        VALUES(p_primary_number, p_alternative_number, p_mailid);

        SET v_contact_id = LAST_INSERT_ID();

        INSERT INTO addresses(city, state, pincode)
        VALUES(p_city, p_state, p_pincode);

        SET v_address_id = LAST_INSERT_ID();

        INSERT INTO doctors(name, consultation_fee,
                            users_id, contacts_id, addresses_id)
        VALUES(p_name, p_consultation_fee,
               v_user_id, v_contact_id, v_address_id);

        SET p_result = 'success';

    END IF;

END $$


SET @result = '';

CALL doctor_signup(
    'Dr. John Smith',
    500,
    'john_doctor',
    'doctor@123',
    '9876543210',
    '9876501234',
    'john@gmail.com',
    'Chennai',
    'Tamil Nadu',
    '600002',
    @result
);

SELECT @result;