# Module 5: User Profile and Notification Management - Implementation Guide

## Overview
This document outlines the complete implementation of Module 5: User Profile and Notification Management for the Internet Banking Application (IBA). The module provides comprehensive user management and notification capabilities.

## Features Implemented

### 1. User Profile Management
- **View and Edit Profile Information**: Users can manage personal details including address, email, and phone
- **Personal Information**: Name, date of birth, contact details, address, occupation, annual income
- **Profile Picture**: Support for profile picture URL storage
- **Address Management**: Complete address fields including line1, line2, city, state, postal code, country

### 2. Security Management
- **Change Password**: Secure password change with current password verification
- **Security Questions**: Users can set up to 3 security questions for account recovery
- **Security Question Management**: Add, update, delete security questions with encrypted answers

### 3. Notification System
- **Notification Center**: Centralized notification management
- **Multiple Notification Types**: Login alerts, transaction alerts, security alerts, account updates, promotional messages
- **Notification Status**: Sent, delivered, read, failed, pending statuses
- **Read/Unread Management**: Mark notifications as read, get unread count
- **System Notifications**: Automated notifications for various banking activities

### 4. Alert Settings Management
- **Transaction Alerts**: Configurable transaction alerts with threshold settings
- **Login Alerts**: Notifications for new login attempts
- **Balance Alerts**: Low balance notifications with customizable thresholds
- **Security Alerts**: Security-related notifications
- **Alert Delivery Methods**: Email, SMS, Push Notification, In-App notifications
- **Promotional Alerts**: Optional marketing and promotional notifications

### 5. Login History and Audit Trail
- **Login Tracking**: Complete login history with IP address, device info, location
- **Session Management**: Track login/logout times and session duration
- **Failed Login Attempts**: Monitor and track failed login attempts
- **Security Monitoring**: IP-based login tracking for security purposes

### 6. KYC (Know Your Customer) Management
- **Document Upload**: Support for various document types (Aadhaar, PAN, Passport, Driving License)
- **Document Verification**: Mock verification process with approval/rejection workflow
- **KYC Status Tracking**: Pending, Under Review, Approved, Rejected, Expired statuses
- **Document Management**: Update documents for pending/rejected submissions
- **Admin Verification**: Admin interface for KYC document verification

## Technical Implementation

### Database Schema
```sql
-- User Profiles Table
CREATE TABLE user_profiles (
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
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Notifications Table
CREATE TABLE notifications (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    notification_type ENUM(...) NOT NULL,
    title VARCHAR(100) NOT NULL,
    message VARCHAR(500) NOT NULL,
    status ENUM('SENT', 'DELIVERED', 'READ', 'FAILED', 'PENDING') DEFAULT 'SENT',
    reference_id VARCHAR(36),
    read_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Additional tables: security_questions, alert_settings, login_history, kyc_documents
```

### Entities Created
1. **UserProfile** - User personal information
2. **Notification** - System notifications
3. **SecurityQuestion** - User security questions
4. **AlertSettings** - User notification preferences
5. **LoginHistory** - Login audit trail
6. **KYCDocument** - KYC document management

### Enums Added
1. **NotificationType** - Types of notifications
2. **NotificationStatus** - Notification statuses
3. **AlertType** - Alert delivery methods
4. **KYCStatus** - KYC verification statuses

### Services Implemented
1. **UserProfileService** - Profile management operations
2. **NotificationService** - Notification management
3. **SecurityQuestionService** - Security question management
4. **AlertSettingsService** - Alert preferences management
5. **LoginHistoryService** - Login tracking
6. **KYCService** - KYC document management

### Controllers and API Endpoints

#### User Profile APIs
- `GET /api/profile` - Get user profile
- `PUT /api/profile` - Update user profile
- `POST /api/profile/change-password` - Change password

#### Notification APIs
- `GET /api/notifications` - Get all notifications
- `GET /api/notifications/unread` - Get unread notifications
- `GET /api/notifications/unread/count` - Get unread count
- `PUT /api/notifications/{id}/read` - Mark notification as read
- `PUT /api/notifications/read-all` - Mark all as read
- `POST /api/notifications` - Create notification (admin)

#### Security APIs
- `GET /api/security/questions` - Get security questions
- `POST /api/security/questions` - Add security question
- `PUT /api/security/questions/{id}` - Update security question
- `DELETE /api/security/questions/{id}` - Delete security question
- `GET /api/security/alert-settings` - Get alert settings
- `PUT /api/security/alert-settings` - Update alert settings

#### Login History APIs
- `GET /api/login-history` - Get login history
- `GET /api/login-history/range` - Get history by date range
- `GET /api/login-history/ip/{ipAddress}` - Get logins by IP

#### KYC APIs
- `GET /api/kyc/documents` - Get user KYC documents
- `POST /api/kyc/documents` - Submit KYC document
- `PUT /api/kyc/documents/{id}` - Update KYC document
- `POST /api/kyc/documents/{id}/approve` - Approve document (admin)
- `POST /api/kyc/documents/{id}/reject` - Reject document (admin)
- `GET /api/kyc/pending` - Get pending documents (admin)

### DTOs Created
1. **Profile DTOs**: UpdateProfileRequest, ProfileResponse, ChangePasswordRequest
2. **Notification DTOs**: NotificationResponse, CreateNotificationRequest
3. **Security DTOs**: SecurityQuestionRequest, AlertSettingsRequest
4. **KYC DTOs**: KYCDocumentRequest, KYCDocumentResponse

### Exception Handling
- **ResourceNotFoundException** - For missing resources
- **ValidationException** - For validation errors
- Enhanced **GlobalExceptionHandler** with new exception types

### Security Features
- JWT-based authentication for all endpoints
- User ownership validation for all user-specific operations
- Encrypted storage of security question answers
- Audit trail for all login attempts
- Role-based access for admin operations

## Integration Points

### With Existing Banking Features
1. **Transaction Notifications**: Automatic notifications for all transactions
2. **Login Alerts**: Notifications when users log in from new devices/IPs
3. **Account Updates**: Notifications for account changes
4. **Security Alerts**: Notifications for security-related events

### Authentication Integration
- Uses existing JWT authentication system
- Integrates with current user management
- Maintains session tracking and security

### Database Integration
- Uses existing MySQL database
- Maintains referential integrity with existing tables
- Supports the existing UUID-as-String architecture

## Testing and Usage

### Postman Testing
All APIs can be tested using Postman with the existing authentication setup:
1. Login to get JWT token
2. Use Bearer token authorization for all Module 5 APIs
3. Test profile management, notifications, security settings, and KYC workflows

### Example Usage Flow
1. **Profile Setup**: User updates profile information after registration
2. **Security Setup**: User sets up security questions and alert preferences  
3. **KYC Process**: User uploads KYC documents for verification
4. **Notification Management**: User receives and manages various notifications
5. **Audit Tracking**: System tracks all login activities and security events

## Benefits
1. **Enhanced Security**: Multi-layered security with questions, alerts, and audit trails
2. **Better User Experience**: Comprehensive profile management and notification system
3. **Compliance Ready**: KYC management supports regulatory requirements
4. **Audit Trail**: Complete tracking of user activities for security and compliance
5. **Configurable Alerts**: Users can customize their notification preferences
6. **Scalable Design**: Microservices-ready architecture with clean separation of concerns

## Future Enhancements
1. **File Upload**: Actual file upload for KYC documents and profile pictures
2. **SMS Integration**: Real SMS sending capability
3. **Push Notifications**: Mobile app push notification support
4. **Advanced Analytics**: User behavior analytics and reporting
5. **Biometric Authentication**: Integration with biometric authentication methods
6. **Two-Factor Authentication**: Enhanced 2FA with mobile apps
7. **Geo-location Tracking**: Enhanced location-based security features

This implementation provides a solid foundation for user profile and notification management, supporting both current banking operations and future enhancements.
