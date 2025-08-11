-- MySQL Compatible Schema
CREATE TABLE IF NOT EXISTS users (
    id VARCHAR(36) PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    mobile VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS account (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36),
    account_number VARCHAR(255) NOT NULL UNIQUE,
    ifsc VARCHAR(255) NOT NULL,
    type VARCHAR(255),
    balance DOUBLE NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    account_number VARCHAR(255) NOT NULL,
    bank_name VARCHAR(255) NOT NULL,
    ifsc_code VARCHAR(255) NOT NULL,
    customer_id VARCHAR(36) NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS otp (
    id VARCHAR(36) PRIMARY KEY,
    email VARCHAR(255) NOT NULL,
    otp_code VARCHAR(255) NOT NULL,
    purpose VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    used BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS inter_bank_transaction (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(36) NOT NULL,
    from_account VARCHAR(255) NOT NULL,
    to_account VARCHAR(255) NOT NULL,
    amount DOUBLE NOT NULL,
    status VARCHAR(255) NOT NULL,
    beneficiary_id VARCHAR(36) NOT NULL,
    initiated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    completed_at TIMESTAMP NULL,
    transaction_type VARCHAR(255) NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES users(id),
    FOREIGN KEY (beneficiary_id) REFERENCES beneficiary(id)
);

CREATE TABLE IF NOT EXISTS intra_bank_transaction (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(36) NOT NULL,
    from_account VARCHAR(255) NOT NULL,
    to_account VARCHAR(255) NOT NULL,
    amount DOUBLE NOT NULL,
    status VARCHAR(255) NOT NULL,
    beneficiary_id VARCHAR(36) NOT NULL,
    initiated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    completed_at TIMESTAMP NULL,
    FOREIGN KEY (customer_id) REFERENCES users(id),
    FOREIGN KEY (beneficiary_id) REFERENCES beneficiary(id)
);

-- User Profile Management Tables
CREATE TABLE IF NOT EXISTS user_profiles (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL UNIQUE,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    date_of_birth DATE,
    phone_number VARCHAR(15),
    address_line1 VARCHAR(100),
    address_line2 VARCHAR(100),
    city VARCHAR(50),
    state VARCHAR(50),
    postal_code VARCHAR(10),
    country VARCHAR(50),
    emergency_contact_name VARCHAR(100),
    emergency_contact_phone VARCHAR(15),
    occupation VARCHAR(50),
    annual_income DECIMAL(15,2),
    profile_picture_url VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Notifications Table
CREATE TABLE IF NOT EXISTS notifications (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    notification_type ENUM('LOGIN_ALERT', 'TRANSACTION_ALERT', 'SECURITY_ALERT', 'ACCOUNT_UPDATE', 'PROMOTIONAL', 'SYSTEM_MAINTENANCE', 'PASSWORD_CHANGE', 'BENEFICIARY_ADDED', 'KYC_UPDATE', 'PAYMENT_REMINDER') NOT NULL,
    title VARCHAR(100) NOT NULL,
    message VARCHAR(500) NOT NULL,
    status ENUM('SENT', 'DELIVERED', 'READ', 'FAILED', 'PENDING') NOT NULL DEFAULT 'SENT',
    reference_id VARCHAR(36),
    read_at TIMESTAMP NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_status (user_id, status),
    INDEX idx_created_at (created_at)
);

-- Security Questions Table
CREATE TABLE IF NOT EXISTS security_questions (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    question VARCHAR(200) NOT NULL,
    answer_hash VARCHAR(255) NOT NULL,
    question_order INT NOT NULL DEFAULT 1,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_active (user_id, is_active)
);

-- Alert Settings Table
CREATE TABLE IF NOT EXISTS alert_settings (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL UNIQUE,
    transaction_alerts_enabled BOOLEAN NOT NULL DEFAULT TRUE,
    transaction_alert_threshold DECIMAL(15,2) DEFAULT 1000.00,
    transaction_alert_type ENUM('EMAIL', 'SMS', 'PUSH_NOTIFICATION', 'IN_APP') DEFAULT 'EMAIL',
    login_alerts_enabled BOOLEAN NOT NULL DEFAULT TRUE,
    login_alert_type ENUM('EMAIL', 'SMS', 'PUSH_NOTIFICATION', 'IN_APP') DEFAULT 'EMAIL',
    balance_alerts_enabled BOOLEAN NOT NULL DEFAULT FALSE,
    minimum_balance_threshold DECIMAL(15,2) DEFAULT 100.00,
    security_alerts_enabled BOOLEAN NOT NULL DEFAULT TRUE,
    security_alert_type ENUM('EMAIL', 'SMS', 'PUSH_NOTIFICATION', 'IN_APP') DEFAULT 'EMAIL',
    promotional_alerts_enabled BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Login History Table
CREATE TABLE IF NOT EXISTS login_history (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    ip_address VARCHAR(45),
    user_agent VARCHAR(500),
    device_info VARCHAR(200),
    location VARCHAR(100),
    login_status VARCHAR(20) NOT NULL,
    failure_reason VARCHAR(100),
    session_duration BIGINT,
    logout_time TIMESTAMP NULL,
    login_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_login_time (user_id, login_time),
    INDEX idx_login_status (login_status)
);

-- KYC Documents Table
CREATE TABLE IF NOT EXISTS kyc_documents (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    document_type VARCHAR(50) NOT NULL,
    document_number VARCHAR(50) NOT NULL,
    document_url VARCHAR(255),
    issue_date DATE,
    expiry_date DATE,
    verification_status ENUM('PENDING', 'UNDER_REVIEW', 'APPROVED', 'REJECTED', 'EXPIRED', 'RESUBMIT_REQUIRED') NOT NULL DEFAULT 'PENDING',
    verified_by VARCHAR(36),
    verification_date TIMESTAMP NULL,
    verification_notes VARCHAR(500),
    rejection_reason VARCHAR(200),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_doc_type (user_id, document_type),
    INDEX idx_verification_status (verification_status)
);

-- Module 4: Bill Payments and Services Tables

-- Service Providers Table
CREATE TABLE IF NOT EXISTS service_providers (
    id VARCHAR(36) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    bill_type ENUM('ELECTRICITY', 'WATER', 'GAS', 'INTERNET', 'DTH', 'MOBILE', 'DATA_CARD', 'LANDLINE', 'INSURANCE', 'LOAN_EMI') NOT NULL,
    provider_code VARCHAR(20) NOT NULL UNIQUE,
    api_endpoint VARCHAR(255),
    logo_url VARCHAR(255),
    min_amount DECIMAL(10,2),
    max_amount DECIMAL(10,2),
    processing_fee DECIMAL(10,2) DEFAULT 0.00,
    status ENUM('ACTIVE', 'INACTIVE', 'MAINTENANCE', 'SUSPENDED') NOT NULL DEFAULT 'ACTIVE',
    customer_care_number VARCHAR(20),
    website_url VARCHAR(255),
    description TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_bill_type_status (bill_type, status),
    INDEX idx_provider_code (provider_code)
);

-- Bill Payments Table
CREATE TABLE IF NOT EXISTS bill_payments (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    service_provider_id VARCHAR(36) NOT NULL,
    consumer_number VARCHAR(50) NOT NULL,
    bill_amount DECIMAL(15,2) NOT NULL,
    convenience_fee DECIMAL(10,2) DEFAULT 0.00,
    total_amount DECIMAL(15,2) NOT NULL,
    status ENUM('PENDING', 'PROCESSING', 'SUCCESS', 'FAILED', 'CANCELLED', 'REFUNDED') NOT NULL DEFAULT 'PENDING',
    transaction_reference VARCHAR(50) NOT NULL UNIQUE,
    provider_reference VARCHAR(50),
    bill_due_date DATE,
    payment_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    account_debited VARCHAR(50),
    remarks VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (service_provider_id) REFERENCES service_providers(id),
    INDEX idx_user_status (user_id, status),
    INDEX idx_transaction_ref (transaction_reference),
    INDEX idx_payment_date (payment_date)
);

-- Auto Payments Table
CREATE TABLE IF NOT EXISTS auto_payments (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    service_provider_id VARCHAR(36) NOT NULL,
    consumer_number VARCHAR(50) NOT NULL,
    max_amount DECIMAL(15,2) NOT NULL,
    frequency ENUM('MONTHLY', 'QUARTERLY', 'HALF_YEARLY', 'YEARLY', 'WEEKLY', 'BI_WEEKLY') NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE,
    next_payment_date DATE NOT NULL,
    account_to_debit VARCHAR(50),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (service_provider_id) REFERENCES service_providers(id),
    INDEX idx_user_active (user_id, is_active),
    INDEX idx_next_payment (next_payment_date),
    INDEX idx_user_provider_consumer (user_id, service_provider_id, consumer_number)
);

-- Bill Due Alerts Table
CREATE TABLE IF NOT EXISTS bill_due_alerts (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    service_provider_id VARCHAR(36) NOT NULL,
    consumer_number VARCHAR(50) NOT NULL,
    due_date DATE NOT NULL,
    bill_amount DECIMAL(15,2) NOT NULL,
    title VARCHAR(100) NOT NULL,
    message VARCHAR(500),
    is_sent BOOLEAN NOT NULL DEFAULT FALSE,
    sent_at TIMESTAMP NULL,
    days_before_due INT NOT NULL DEFAULT 3,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (service_provider_id) REFERENCES service_providers(id),
    INDEX idx_user_due_date (user_id, due_date),
    INDEX idx_is_sent (is_sent),
    INDEX idx_due_date_range (due_date)
);

-- Insert Sample Service Providers
INSERT IGNORE INTO service_providers (id, name, bill_type, provider_code, min_amount, max_amount, processing_fee, description) VALUES
('sp001', 'KSEB (Kerala State Electricity Board)', 'ELECTRICITY', 'KSEB', 100.00, 50000.00, 5.00, 'Kerala State Electricity Board - Pay your electricity bills'),
('sp002', 'BSNL Broadband', 'INTERNET', 'BSNL_BB', 299.00, 5000.00, 10.00, 'BSNL Broadband Internet Bill Payment'),
('sp003', 'Jio Mobile', 'MOBILE', 'JIO', 10.00, 2000.00, 2.00, 'Jio Mobile Recharge and Bill Payment'),
('sp004', 'Airtel Mobile', 'MOBILE', 'AIRTEL', 10.00, 2000.00, 2.00, 'Airtel Mobile Recharge and Bill Payment'),
('sp005', 'Vi (Vodafone Idea)', 'MOBILE', 'VI', 10.00, 2000.00, 2.00, 'Vi Mobile Recharge and Bill Payment'),
('sp006', 'Tata Sky DTH', 'DTH', 'TATASKY', 100.00, 5000.00, 5.00, 'Tata Sky DTH Recharge'),
('sp007', 'Dish TV', 'DTH', 'DISHTV', 100.00, 5000.00, 5.00, 'Dish TV DTH Recharge'),
('sp008', 'Indane Gas', 'GAS', 'INDANE', 500.00, 2000.00, 0.00, 'Indane Gas Cylinder Booking'),
('sp009', 'Mumbai Water Board', 'WATER', 'MWB', 200.00, 10000.00, 5.00, 'Mumbai Water Bill Payment'),
('sp010', 'ACT Fibernet', 'INTERNET', 'ACT', 299.00, 3000.00, 8.00, 'ACT Fibernet Internet Bill Payment');
