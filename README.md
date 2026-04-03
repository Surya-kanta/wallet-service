# 💰 Wallet Service API

A production-ready Wallet Service built using **Java 17, Spring Boot 3, PostgreSQL, Liquibase, and Docker**.

This application supports high-concurrency wallet operations such as deposit, withdraw, and balance retrieval.

---

# 🚀 Features

- Deposit money into wallet
- Withdraw money from wallet
- Get wallet balance
- High concurrency handling (1000 RPS per wallet)
- Optimistic locking with retry mechanism
- Global exception handling
- Dockerized application & database
- Liquibase database migrations
- Unit & integration tests

---

# 🧱 Tech Stack

- Java 17
- Spring Boot 3
- Spring Data JPA
- PostgreSQL
- Liquibase
- Docker & Docker Compose
- JUnit & Mockito

---

# 📁 Project Structure

```
wallet-service/
│── src/main/java/com/example/wallet
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── entity/
│   ├── dto/
│   ├── exception/
│   ├── config/
│
│── src/main/resources/
│   ├── db/changelog/
│   ├── application.yml
│
│── Dockerfile
│── docker-compose.yml
│── pom.xml
```

---

# 🗄️ Database Schema

### Wallet Table

| Column   | Type            | Description |
|----------|-----------------|-------------|
| id       | UUID (PK)       | Wallet ID   |
| balance  | NUMERIC(19,2)   | Balance     |
| version  | BIGINT          | For locking |

---

# 🔄 API Endpoints

## 1️⃣ Update Wallet (Deposit / Withdraw)

**POST** `/api/v1/wallet`

### Request
```json
{
  "walletId": "uuid",
  "operationType": "DEPOSIT",
  "amount": 1000
}
```

### Response
```
200 OK
```

---

## 2️⃣ Get Wallet Balance

**GET** `/api/v1/wallets/{walletId}`

### Response
```json
1000.00
```

---

# ⚡ Concurrency Handling

This project uses:

- **Optimistic Locking (@Version)**
- **Retry Mechanism** (Spring Retry)

This ensures:
- No data inconsistency
- High throughput under heavy load
- Safe concurrent transactions

---

# ❌ Error Handling

Standard error response format:

```json
{
  "error": "Insufficient funds"
}
```

### Cases handled:

- Wallet not found
- Invalid JSON
- Negative amount
- Insufficient balance

---

# 🐳 Running with Docker

## Step 1: Build Project

```
mvn clean package
```

## Step 2: Run Docker Compose

```
docker-compose up --build
```

---

# ⚙️ Configuration

You can override configs using environment variables:

```
DB_USER=user
DB_PASS=password
```

---

# 🧪 Running Tests

```
mvn test
```

---

# 📊 Performance Considerations

- Handles ~1000 requests per second per wallet
- Retry logic avoids transaction failure
- Database locking prevents race conditions

---

# 🔥 Future Improvements

- Redis caching
- Kafka for event-driven transactions
- Transaction history tracking
- Rate limiting
- Swagger/OpenAPI documentation

---

# 📌 Author

**Surya Kanta**

---

# ⭐ How to Use

1. Clone the repository
2. Run using Docker Compose
3. Test APIs using Postman

---

# 📎 Sample cURL

### Deposit

```
curl -X POST http://localhost:8080/api/v1/wallet \
-H "Content-Type: application/json" \
-d '{
  "walletId": "your-uuid",
  "operationType": "DEPOSIT",
  "amount": 1000
}'
```

---

# 🎯 Notes

- Designed for real-world production scenarios
- Focus on scalability & reliability
- Clean architecture and modular design

---

⭐ If you like this project, give it a star!

