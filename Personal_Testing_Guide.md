# 🎯 **Personalized API Testing Guide for Akshith**

## 🔑 **Your Test Account Details**
- **Username**: `akshith`
- **Password**: `password`
- **Email**: `akshith268@gmail.com` ✅ (You'll receive real OTP emails!)
- **Mobile**: `9876543213`
- **User ID**: `550e8400-e29b-41d4-a716-446655440004`
- **Account Number**: `1234567893`
- **Balance**: ₹1,25,000

---

## 🚀 **Step-by-Step Testing with Real OTP**

### **Step 1: Test OTP Generation (You'll get real emails!)**

**Send OTP for Login**
- **Method**: POST
- **URL**: `http://localhost:8080/api/otp/send`
- **Body** (JSON):
```json
{
    "email": "akshith268@gmail.com",
    "purpose": "LOGIN"
}
```
**✅ Expected**: You'll receive an OTP email at akshith268@gmail.com and get an `otpId` in response.

### **Step 2: Login with Real OTP**

**Login to Get JWT Token**
- **Method**: POST
- **URL**: `http://localhost:8080/api/auth/login`
- **Body** (JSON):
```json
{
    "username": "akshith",
    "password": "password",
    "validateOtpRequest": {
        "otpId": "{{use_otpId_from_step1}}",
        "otpCode": "{{use_otp_from_email}}"
    }
}
```
**✅ Expected**: You'll get a JWT token. **COPY THIS TOKEN!**

---

## 🔐 **Protected API Tests (Add JWT Header)**

**For all APIs below, add header:**
```
Authorization: Bearer {{your_jwt_token}}
```

### **Step 3: Check Your Account**

**Get Your Account Details**
- **Method**: GET
- **URL**: `http://localhost:8080/api/accounts/user/550e8400-e29b-41d4-a716-446655440004`
- **Expected**: See your account with ₹1,25,000 balance

### **Step 4: Check Your Beneficiaries**

**Get Your Beneficiaries**
- **Method**: GET
- **URL**: `http://localhost:8080/api/beneficiaries/customer/550e8400-e29b-41d4-a716-446655440004`
- **Expected**: See John Doe and Jane Smith as beneficiaries

### **Step 5: Add New Beneficiary**

**Add a New Beneficiary**
- **Method**: POST
- **URL**: `http://localhost:8080/api/beneficiaries/`
- **Body** (JSON):
```json
{
    "customerId": "550e8400-e29b-41d4-a716-446655440004",
    "name": "Test Friend",
    "accountNumber": "9988776655",
    "bankName": "State Bank",
    "ifsc": "SBIN0123456"
}
```

### **Step 6: Real Transaction with OTP Email**

**6a. Send OTP for Transaction**
- **Method**: POST
- **URL**: `http://localhost:8080/api/otp/send`
- **Body** (JSON):
```json
{
    "email": "akshith268@gmail.com",
    "purpose": "INTRA_BANK_TRANSACTION"
}
```
**✅ You'll get OTP email for transaction!**

**6b. Make Intra-Bank Transfer**
- **Method**: POST
- **URL**: `http://localhost:8080/api/transactions/intra-bank/`
- **Body** (JSON):
```json
{
    "customerId": "550e8400-e29b-41d4-a716-446655440004",
    "beneficiaryId": "770e8400-e29b-41d4-a716-446655440005",
    "amount": 5000.0,
    "validateOtpRequest": {
        "otpId": "{{otpId_from_transaction_otp}}",
        "otpCode": "{{otp_from_email}}"
    }
}
```
**✅ Expected**: Transfer ₹5,000 to John Doe

### **Step 7: Check Transaction History**

**Get Your Transactions**
- **Method**: GET
- **URL**: `http://localhost:8080/api/transactions/intra-bank/customer/550e8400-e29b-41d4-a716-446655440004`
- **Expected**: See your completed transaction

---

## 📧 **Email Configuration Test**

### **Test Different OTP Purposes**

1. **Registration OTP**
```json
{
    "email": "akshith268@gmail.com",
    "purpose": "REGISTER"
}
```

2. **Password Reset OTP**
```json
{
    "email": "akshith268@gmail.com",
    "purpose": "RESET"
}
```

3. **Transaction OTP**
```json
{
    "email": "akshith268@gmail.com",
    "purpose": "INTRA_BANK_TRANSACTION"
}
```

4. **Inter-Bank Transaction OTP**
```json
{
    "email": "akshith268@gmail.com",
    "purpose": "INTER_BANK_TRANSACTION"
}
```

---

## 🎯 **Quick Test Data for Your Account**

### **Your Beneficiaries (for testing transfers)**
- **John Doe**: ID `770e8400-e29b-41d4-a716-446655440005`, Account `1234567890`
- **Jane Smith**: ID `770e8400-e29b-41d4-a716-446655440006`, Account `1234567891`

### **Other Test Users (if you want to test with them)**
- **john_doe**: Email `john.doe@email.com`, ID `550e8400-e29b-41d4-a716-446655440001`
- **jane_smith**: Email `jane.smith@email.com`, ID `550e8400-e29b-41d4-a716-446655440002`
- **bob_wilson**: Email `bob.wilson@email.com`, ID `550e8400-e29b-41d4-a716-446655440003`

---

## 🔍 **Testing Checklist**

- [ ] ✅ Receive OTP email for login
- [ ] ✅ Successfully login and get JWT token
- [ ] ✅ Access protected endpoints with JWT
- [ ] ✅ Check account balance (₹1,25,000)
- [ ] ✅ View beneficiaries
- [ ] ✅ Add new beneficiary
- [ ] ✅ Receive OTP email for transaction
- [ ] ✅ Complete intra-bank transfer
- [ ] ✅ View transaction history
- [ ] ✅ Test error cases (invalid OTP, insufficient balance, etc.)

---

## 🎉 **You're All Set!**

Your personal account is ready with:
- ✅ **Real email OTP** delivery to akshith268@gmail.com
- ✅ **₹1,25,000** balance for testing
- ✅ **2 beneficiaries** for transfer testing
- ✅ **Full banking functionality**

**Start testing and you'll receive real OTP emails!** 📧
