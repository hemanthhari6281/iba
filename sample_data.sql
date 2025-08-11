-- Sample Data for Internet Banking Application (MySQL)
-- Execute these INSERT statements in your MySQL database

USE iba;

-- 1. Insert sample users (passwords are BCrypt encoded)
INSERT INTO users (id, username, password, email, mobile) VALUES
('550e8400-e29b-41d4-a716-446655440001', 'john_doe', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'john.doe@email.com', '9876543210'),
('550e8400-e29b-41d4-a716-446655440002', 'jane_smith', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'jane.smith@email.com', '9876543211'),
('550e8400-e29b-41d4-a716-446655440003', 'bob_wilson', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'bob.wilson@email.com', '9876543212'),
('550e8400-e29b-41d4-a716-446655440004', 'akshith', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'akshith268@gmail.com', '9876543213');

-- Password for all users is: "password"

-- 2. Insert sample accounts
INSERT INTO account (id, user_id, account_number, ifsc, type, balance, created_at) VALUES
('660e8400-e29b-41d4-a716-446655440001', '550e8400-e29b-41d4-a716-446655440001', '1234567890', 'CTSB0001', 'SAVINGS', 50000.00, '2025-01-01 10:00:00'),
('660e8400-e29b-41d4-a716-446655440002', '550e8400-e29b-41d4-a716-446655440002', '1234567891', 'CTSB0001', 'SAVINGS', 75000.00, '2025-01-02 10:00:00'),
('660e8400-e29b-41d4-a716-446655440003', '550e8400-e29b-41d4-a716-446655440003', '1234567892', 'CTSB0001', 'CURRENT', 100000.00, '2025-01-03 10:00:00'),
('660e8400-e29b-41d4-a716-446655440004', '550e8400-e29b-41d4-a716-446655440004', '1234567893', 'CTSB0001', 'SAVINGS', 125000.00, '2025-01-04 10:00:00');

-- 3. Insert sample beneficiaries
INSERT INTO beneficiary (id, name, account_number, bank_name, ifsc_code, customer_id) VALUES
('770e8400-e29b-41d4-a716-446655440001', 'Jane Smith', '1234567891', 'CTS Bank', 'CTSB0001', '550e8400-e29b-41d4-a716-446655440001'),
('770e8400-e29b-41d4-a716-446655440002', 'Bob Wilson', '1234567892', 'CTS Bank', 'CTSB0001', '550e8400-e29b-41d4-a716-446655440001'),
('770e8400-e29b-41d4-a716-446655440003', 'John Doe', '1234567890', 'CTS Bank', 'CTSB0001', '550e8400-e29b-41d4-a716-446655440002'),
('770e8400-e29b-41d4-a716-446655440004', 'External Bank User', '9876543210', 'HDFC Bank', 'HDFC0001234', '550e8400-e29b-41d4-a716-446655440001'),
('770e8400-e29b-41d4-a716-446655440005', 'John Doe', '1234567890', 'CTS Bank', 'CTSB0001', '550e8400-e29b-41d4-a716-446655440004'),
('770e8400-e29b-41d4-a716-446655440006', 'Jane Smith', '1234567891', 'CTS Bank', 'CTSB0001', '550e8400-e29b-41d4-a716-446655440004');

-- 4. Insert sample OTP records (for testing - normally these would be generated)
INSERT INTO otp (id, email, otp_code, purpose, created_at, used) VALUES
('880e8400-e29b-41d4-a716-446655440001', 'john.doe@email.com', '123456', 'LOGIN', '2025-08-08 10:00:00', false),
('880e8400-e29b-41d4-a716-446655440002', 'jane.smith@email.com', '654321', 'REGISTER', '2025-08-08 10:05:00', false),
('880e8400-e29b-41d4-a716-446655440003', 'bob.wilson@email.com', '111222', 'INTRA_BANK_TRANSACTION', '2025-08-08 10:10:00', false);

-- 5. Insert sample intra bank transactions
INSERT INTO intra_bank_transaction (id, customer_id, from_account, to_account, amount, status, beneficiary_id, initiated_at, completed_at) VALUES
('990e8400-e29b-41d4-a716-446655440001', '550e8400-e29b-41d4-a716-446655440001', '1234567890', '1234567891', 5000.00, 'SUCCESS', '770e8400-e29b-41d4-a716-446655440001', '2025-08-07 14:30:00', '2025-08-07 14:30:15');

-- 6. Insert sample inter bank transactions
INSERT INTO inter_bank_transaction (id, customer_id, from_account, to_account, amount, status, beneficiary_id, initiated_at, completed_at, transaction_type) VALUES
('aa0e8400-e29b-41d4-a716-446655440001', '550e8400-e29b-41d4-a716-446655440001', '1234567890', '9876543210', 10000.00, 'PENDING', '770e8400-e29b-41d4-a716-446655440004', '2025-08-07 15:30:00', NULL, 'NEFT');
