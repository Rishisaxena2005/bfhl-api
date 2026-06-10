# BFHL API — Bajaj Finserv Health Challenge

## Quick Start

### 1. Personalise your details
Open `src/main/java/com/bajaj/bfhl/service/BfhlServiceImpl.java` and update:

```java
private static final String FULL_NAME = "john_doe";      // ← your name in lowercase_snake_case
private static final String DOB       = "17091999";      // ← ddmmyyyy
private static final String EMAIL     = "john@xyz.com";  // ← your email
private static final String ROLL_NO   = "ABCD123";       // ← your college roll number
```

### 2. Run locally
```bash
mvn clean spring-boot:run
```
API is available at `http://localhost:8080/bfhl`

### 3. Run tests
```bash
mvn test
```

### 4. Build JAR
```bash
mvn clean package -DskipTests
java -jar target/bfhl-1.0.0.jar
```

---

## Deploy on Render (Free)

1. Push this repo to GitHub.
2. Go to [render.com](https://render.com) → **New → Web Service**.
3. Connect your GitHub repo.
4. Set:
   - **Build Command:** `mvn clean package -DskipTests`
   - **Start Command:** `java -jar target/bfhl-1.0.0.jar`
   - **Environment:** Java / Nixpacks
5. Deploy → your URL will be `https://<app-name>.onrender.com/bfhl`

## Deploy on Railway (Free)

1. Push this repo to GitHub.
2. Go to [railway.app](https://railway.app) → **New Project → Deploy from GitHub repo**.
3. Railway auto-detects Java/Maven via `railway.toml`.
4. Your URL will be `https://<app-name>.up.railway.app/bfhl`

---

## API Reference

### POST /bfhl

**Request:**
```json
{ "data": ["a", "1", "334", "4", "R", "$"] }
```

**Response (200 OK):**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

**Error Response (400/500):**
```json
{ "is_success": false, "error": "..." }
```
