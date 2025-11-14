# FortuneBank API Documentation

## Backend API Endpoints

### Authentication

#### Register
- **POST** `/api/auth/register`
- Body: `{ "username": "string", "password": "string" }`
- Response: `{ "token": "jwt_token", "isAdmin": false }`

#### Login
- **POST** `/api/auth/login`
- Body: `{ "username": "string", "password": "string" }`
- Response: `{ "token": "jwt_token", "isAdmin": true/false }`

---

### Dashboard

#### Get Current User Info
- **GET** `/api/dashboard/me`
- Headers: `Authorization: Bearer <token>`
- Response: 
```json
{
  "id": 1,
  "username": "john",
  "isAdmin": false,
  "accountCount": 2
}
```

#### Get All Users (Admin Only)
- **GET** `/api/dashboard/users`
- Headers: `Authorization: Bearer <token>`
- Response: Array of user objects

---

### Accounts

#### Get My Accounts
- **GET** `/api/accounts/my-accounts`
- Headers: `Authorization: Bearer <token>`
- Response:
```json
[
  {
    "id": 1,
    "accountNumber": "1234567890",
    "balance": 5000.00
  }
]
```

#### Get All Accounts (Admin Only)
- **GET** `/api/accounts/all`
- Headers: `Authorization: Bearer <token>`
- Response: Array with ownerName and ownerId

#### Create Account
- **POST** `/api/accounts/create`
- Headers: `Authorization: Bearer <token>`
- Body:
```json
{
  "accountNumber": "1234567890",  // Optional, auto-generated if empty
  "initialBalance": 1000.00       // Optional, defaults to 0
}
```

#### Get Account by Number
- **GET** `/api/accounts/{accountNumber}`
- Headers: `Authorization: Bearer <token>`
- Response: Account details

---

### Transactions

#### Transfer Money
- **POST** `/api/transactions/transfer`
- Headers: `Authorization: Bearer <token>`
- Body:
```json
{
  "fromAccount": "1234567890",
  "toAccount": "0987654321",
  "amount": 500.00,
  "note": "Payment"  // Optional
}
```

#### Deposit Money
- **POST** `/api/transactions/deposit`
- Headers: `Authorization: Bearer <token>`
- Body:
```json
{
  "accountNumber": "1234567890",
  "amount": 1000.00,
  "note": "Cash deposit"  // Optional
}
```

#### Withdraw Money
- **POST** `/api/transactions/withdraw`
- Headers: `Authorization: Bearer <token>`
- Body:
```json
{
  "accountNumber": "1234567890",
  "amount": 500.00,
  "note": "ATM withdrawal"  // Optional
}
```

#### Get Account Transactions
- **GET** `/api/transactions/account/{accountNumber}`
- Headers: `Authorization: Bearer <token>`
- Response: Array of transactions

#### Get My Transactions
- **GET** `/api/transactions/my-transactions`
- Headers: `Authorization: Bearer <token>`
- Response: All transactions for user's accounts

---

## Role-Based Access

### Admin Features
- View all accounts (`/api/accounts/all`)
- View all users (`/api/dashboard/users`)
- Can access any account's transactions
- Can perform operations on behalf of users

### User Features
- Create accounts for themselves
- View their own accounts only
- Deposit/Withdraw from their accounts
- Transfer from their accounts to any account
- View their own transactions

---

## Error Responses

All endpoints return appropriate HTTP status codes:
- `200` - Success
- `400` - Bad Request (validation errors)
- `401` - Unauthorized (invalid credentials)
- `403` - Forbidden (insufficient permissions)
- `404` - Not Found

Error body: `"Error message string"`

---

## Frontend Implementation Required

The frontend needs to:
1. Store JWT token after login
2. Include token in all API requests
3. Handle admin vs user views based on `isAdmin` flag
4. Remove localStorage banking logic
5. Connect to backend APIs for all operations
