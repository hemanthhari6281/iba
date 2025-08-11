# Internet Banking Application - API Testing Guide

## Base URL
```
http://localhost:8080
```

## Test Users (Available after inserting sample data)
- **Username**: `john_doe`, **Password**: `password`, **Email**: `john.doe@email.com`
- **Username**: `jane_smith`, **Password**: `password`, **Email**: `jane.smith@email.com`
- **Username**: `bob_wilson`, **Password**: `password`, **Email**: `bob.wilson@email.com`

---

## 🔐 Authentication Flow (JWT Required)

### 1. Send OTP for Login
**POST** `/api/otp/send`
```json
{
    "email": "john.doe@email.com",
    "purpose": "LOGIN"
}
```

### 2. Login (Get JWT Token)
**POST** `/api/auth/login`
```json
{
    "username": "john_doe",
    "password": "password",
    "validateOtpRequest": {
        "otpId": "{{otpId_from_step1}}",
        "otpCode": "123456"
    }
}
```

**Response**: You'll get a JWT token. Copy this token for subsequent requests.

### 3. Use JWT Token in Headers
For all protected endpoints, add this header:
```
Authorization: Bearer {{your_jwt_token}}
```

---

## 📋 API Testing Sequence

### Phase 1: Public APIs (No JWT Required)

#### A. OTP Management
1. **Send OTP**
   - **POST** `/api/otp/send`
   ```json
   {
       "email": "john.doe@email.com",
       "purpose": "LOGIN"
   }
   ```

2. **Validate OTP**
   - **POST** `/api/otp/validate`
   ```json
   {
       "otpId": "{{otpId_from_send_response}}",
       "otpCode": "123456"
   }
   ```

#### B. User Registration
1. **Send OTP for Registration**
   - **POST** `/api/otp/send`
   ```json
   {
       "email": "newuser@email.com",
       "purpose": "REGISTER"
   }
   ```

2. **Register New User**
   - **POST** `/api/auth/register`
   ```json
   {
       "username": "new_user",
       "password": "password123",
       "email": "newuser@email.com",
       "mobile": "9876543213",
       "validateOtpRequest": {
           "otpId": "{{otpId_from_otp_send}}",
           "otpCode": "{{otp_code_received}}"
       }
   }
   ```

#### C. Password Reset
1. **Send OTP for Reset**
   - **POST** `/api/otp/send`
   ```json
   {
       "email": "john.doe@email.com",
       "purpose": "RESET"
   }
   ```

2. **Reset Password**
   - **POST** `/api/auth/reset`
   ```json
   {
       "email": "john.doe@email.com",
       "newPassword": "newpassword123",
       "validateOtpRequest": {
           "otpId": "{{otpId_from_otp_send}}",
           "otpCode": "{{otp_code_received}}"
       }
   }
   ```

### Phase 2: Protected APIs (JWT Required)

#### D. Account Management
1. **Get All Accounts**
   - **GET** `/api/accounts`
   - Headers: `Authorization: Bearer {{jwt_token}}`

2. **Get Accounts by User ID**
   - **GET** `/api/accounts/user/550e8400-e29b-41d4-a716-446655440001`
   - Headers: `Authorization: Bearer {{jwt_token}}`

3. **Get Account by ID**
   - **GET** `/api/accounts/660e8400-e29b-41d4-a716-446655440001`
   - Headers: `Authorization: Bearer {{jwt_token}}`

4. **Create New Account**
   - **POST** `/api/accounts/`
   - Headers: `Authorization: Bearer {{jwt_token}}`
   ```json
   {
       "userId": "550e8400-e29b-41d4-a716-446655440001",
       "accountType": "SAVINGS",
       "initialDeposit": 25000.0
   }
   ```

#### E. Beneficiary Management
1. **Get Beneficiaries for Customer**
   - **GET** `/api/beneficiaries/customer/550e8400-e29b-41d4-a716-446655440001`
   - Headers: `Authorization: Bearer {{jwt_token}}`

2. **Add New Beneficiary**
   - **POST** `/api/beneficiaries/`
   - Headers: `Authorization: Bearer {{jwt_token}}`
   ```json
   {
       "customerId": "550e8400-e29b-41d4-a716-446655440001",
       "name": "Test Beneficiary",
       "accountNumber": "9999888877",
       "bankName": "Test Bank",
       "ifsc": "TEST0123456"
   }
   ```

3. **Get Beneficiary by ID**
   - **GET** `/api/beneficiaries/770e8400-e29b-41d4-a716-446655440001`
   - Headers: `Authorization: Bearer {{jwt_token}}`

4. **Delete Beneficiary**
   - **DELETE** `/api/beneficiaries/770e8400-e29b-41d4-a716-446655440001`
   - Headers: `Authorization: Bearer {{jwt_token}}`

#### F. Intra-Bank Transactions
1. **Send OTP for Transaction**
   - **POST** `/api/otp/send`
   ```json
   {
       "email": "john.doe@email.com",
       "purpose": "INTRA_BANK_TRANSACTION"
   }
   ```

2. **Make Intra-Bank Transfer**
   - **POST** `/api/transactions/intra-bank/`
   - Headers: `Authorization: Bearer {{jwt_token}}`
   ```json
   {
       "customerId": "550e8400-e29b-41d4-a716-446655440001",
       "beneficiaryId": "770e8400-e29b-41d4-a716-446655440001",
       "amount": 1000.0,
       "validateOtpRequest": {
           "otpId": "{{otpId_from_otp_send}}",
           "otpCode": "{{otp_code_received}}"
       }
   }
   ```

3. **Get Transactions by Customer**
   - **GET** `/api/transactions/intra-bank/customer/550e8400-e29b-41d4-a716-446655440001`
   - Headers: `Authorization: Bearer {{jwt_token}}`

#### G. Inter-Bank Transactions
1. **Send OTP for Inter-Bank Transaction**
   - **POST** `/api/otp/send`
   ```json
   {
       "email": "john.doe@email.com",
       "purpose": "INTER_BANK_TRANSACTION"
   }
   ```

2. **Initiate Inter-Bank Transfer**
   - **POST** `/api/transactions/inter-bank`
   - Headers: `Authorization: Bearer {{jwt_token}}`
   ```json
   {
       "customerId": "550e8400-e29b-41d4-a716-446655440001",
       "beneficiaryId": "770e8400-e29b-41d4-a716-446655440004",
       "amount": 5000.0,
       "type": "NEFT",
       "validateOtpRequest": {
           "otpId": "{{otpId_from_otp_send}}",
           "otpCode": "{{otp_code_received}}"
       }
   }
   ```

3. **Get All Inter-Bank Transactions**
   - **GET** `/api/transactions/inter-bank`
   - Headers: `Authorization: Bearer {{jwt_token}}`

4. **Get Transaction by ID**
   - **GET** `/api/transactions/inter-bank/aa0e8400-e29b-41d4-a716-446655440001`
   - Headers: `Authorization: Bearer {{jwt_token}}`

5. **Complete Transaction**
   - **POST** `/api/transactions/inter-bank/aa0e8400-e29b-41d4-a716-446655440001/complete`
   - Headers: `Authorization: Bearer {{jwt_token}}`

---

## 🚨 Important Notes

### Security
- **JWT Tokens**: All protected endpoints require `Authorization: Bearer {token}` header
- **OTP Validation**: Most operations require OTP validation
- **Password Encoding**: Passwords are BCrypt encoded

### OTP Testing
- For testing purposes, you can use the OTP codes from the sample data (123456, 654321, 111222)
- In production, OTP would be sent via email

### Transaction Limits
- Intra-bank transfers: Maximum ₹2,00,000
- Minimum amount: > 0
- Sufficient balance validation is enforced

### Data Relationships
- Users → Accounts (One user can have multiple accounts)
- Users → Beneficiaries (One user can have multiple beneficiaries)
- Transactions reference Users and Beneficiaries

---

## 🔧 Testing Tips

1. **Start with Authentication**: Always get JWT token first
2. **Follow the Flow**: OTP → Validate → Action
3. **Check Balances**: Verify account balances before/after transactions
4. **Error Handling**: Test with invalid data to see error responses
5. **UUIDs**: Use the provided UUIDs from sample data

## 📊 Sample Data Overview

### Users
- john_doe (ID: 550e8400-e29b-41d4-a716-446655440001)
- jane_smith (ID: 550e8400-e29b-41d4-a716-446655440002)
- bob_wilson (ID: 550e8400-e29b-41d4-a716-446655440003)

### Accounts
- john_doe: Account 1234567890, Balance: ₹50,000
- jane_smith: Account 1234567891, Balance: ₹75,000
- bob_wilson: Account 1234567892, Balance: ₹1,00,000

### Test Transaction Types
- **IMPS**: Immediate Payment Service
- **NEFT**: National Electronic Funds Transfer
- **RTGS**: Real Time Gross Settlement
