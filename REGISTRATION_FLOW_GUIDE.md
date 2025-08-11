# 🚀 IBA Banking API - User Registration Flow

## 📋 REGISTRATION PROCESS

### Step 1: 📧 Send OTP for Registration
```http
POST {{base_url}}/api/otp/send
Content-Type: application/json

{
    "email": "{{test_email}}",
    "purpose": "REGISTER"
}
```

**Expected Response:**
```json
{
    "otpId": "xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx",
    "message": "OTP sent to akshith268@gmail.com"
}
```

**📝 Action Required:**
1. Copy the `otpId` from response
2. Set `otp_id` environment variable in Postman
3. Check your email for 6-digit OTP code
4. Set `otp_code` environment variable in Postman

### Step 2: 👤 Register New User
```http
POST {{base_url}}/api/auth/register
Content-Type: application/json

{
    "username": "{{test_username}}",
    "password": "{{test_password}}",
    "email": "{{test_email}}",
    "mobile": "9876543213",
    "validateOtpRequest": {
        "otpId": "{{otp_id}}",
        "otpCode": "{{otp_code}}"
    }
}
```

**Expected Response:**
```json
{
    "isSuccess": true,
    "message": "User registered successfully",
    "userId": "new-user-id-here"
}
```

### Step 3: 🔐 Login After Registration
Once registered, you can login using the same credentials:

```http
POST {{base_url}}/api/auth/login
Content-Type: application/json

{
    "username": "{{test_username}}",
    "password": "{{test_password}}",
    "validateOtpRequest": {
        "otpId": "{{otp_id}}",
        "otpCode": "{{otp_code}}"
    }
}
```

**Note:** You may need to send a new OTP for login (purpose: "LOGIN")

---

## 🔧 POSTMAN SETUP

### Environment Variables Needed:
- `base_url`: http://localhost:8080
- `test_username`: akshith
- `test_password`: password123
- `test_email`: akshith268@gmail.com
- `otp_id`: (will be set from OTP response)
- `otp_code`: (will be set manually from email)

### Postman Test Scripts:

**For Send OTP Request:**
```javascript
pm.test("OTP sent successfully", function () {
    var jsonData = pm.response.json();
    pm.expect(jsonData.otpId).to.not.be.undefined;
    
    if (jsonData.otpId) {
        pm.environment.set("otp_id", jsonData.otpId);
        console.log("OTP ID set: " + jsonData.otpId);
    }
});
```

**For Registration Request:**
```javascript
pm.test("Registration successful", function () {
    var jsonData = pm.response.json();
    pm.expect(jsonData.isSuccess).to.eql(true);
    
    if (jsonData.userId) {
        pm.environment.set("user_id", jsonData.userId);
        console.log("User ID set: " + jsonData.userId);
    }
});
```

**For Login Request:**
```javascript
pm.test("Login successful", function () {
    var jsonData = pm.response.json();
    pm.expect(jsonData.isSuccess).to.eql(true);
    
    if (jsonData.token) {
        pm.environment.set("auth_token", jsonData.token);
        console.log("Auth token set successfully");
    }
});
```

---

## 🎯 TESTING STEPS

1. **Import Environment**: Use the IBA_Corrected_Postman_Environment.json
2. **Start Application**: Ensure Spring Boot app is running on port 8080
3. **Send OTP**: POST to `/api/otp/send` with purpose "REGISTER"
4. **Get OTP ID**: Copy otpId from response and set in environment
5. **Check Email**: Get the 6-digit code and set otp_code variable
6. **Register User**: POST to `/api/auth/register` with all details
7. **Verify Registration**: Check for successful response
8. **Test Login**: Follow login flow to get JWT token

---

## 🛠️ TROUBLESHOOTING

### Common Issues:
- **OTP Expired**: OTPs expire in 5 minutes, generate new one
- **OTP Already Used**: Each OTP can only be used once
- **Invalid Email Format**: Ensure email is valid format
- **Duplicate Username**: Choose a unique username
- **Mobile Number Format**: Must be valid Indian mobile (10 digits starting with 6-9)

### Validation Requirements:
- Username: Not blank
- Password: Not blank
- Email: Valid email format
- Mobile: Indian mobile number pattern ^[6-9]\\d{9}$
- OTP: Valid UUID for otpId, 6-digit code

---

Ready to start registration! 🚀
