# 🌾 AI Farm Guide — Spring Boot Backend

Complete REST API backend for the AI Farm Guide application.

---

## 📁 Project Structure

```
ai-farm-guide/
├── src/main/java/com/aifarmguide/
│   ├── AiFarmGuideApplication.java       # Entry point
│   ├── config/
│   │   ├── SecurityConfig.java           # JWT + CORS security
│   │   ├── JwtUtil.java                  # JWT token helper
│   │   ├── JwtAuthFilter.java            # JWT request filter
│   │   ├── GlobalExceptionHandler.java   # Centralized error handling
│   │   └── DataSeeder.java               # Seeds market prices & news on startup
│   ├── controller/
│   │   ├── AuthController.java           # /api/auth/**
│   │   ├── ProductController.java        # /api/products/**
│   │   ├── MarketPriceController.java    # /api/market-prices/**
│   │   ├── NewsController.java           # /api/news/**
│   │   ├── AiChatController.java         # /api/ai/**
│   │   └── UserController.java           # /api/user/**
│   ├── service/
│   │   ├── AuthService.java
│   │   ├── ProductService.java
│   │   ├── MarketPriceService.java
│   │   ├── NewsService.java
│   │   ├── AiChatService.java            # Connects to Claude (Anthropic)
│   │   └── CustomUserDetailsService.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── ProductRepository.java        # Custom filter query
│   │   ├── MarketPriceRepository.java
│   │   ├── NewsRepository.java
│   │   └── AiChatRepository.java
│   ├── model/
│   │   ├── User.java
│   │   ├── Product.java
│   │   ├── MarketPrice.java
│   │   ├── News.java
│   │   └── AiChat.java
│   └── dto/
│       ├── LoginRequest.java
│       ├── RegisterRequest.java
│       ├── AuthResponse.java
│       ├── ProductRequest.java
│       ├── ProductResponse.java
│       ├── MarketPriceResponse.java
│       ├── AiChatRequest.java
│       ├── AiChatResponse.java
│       ├── NewsResponse.java
│       └── ApiResponse.java
└── src/main/resources/
    └── application.properties
```

---

## ⚙️ Prerequisites

- **Java 17+**
- **Maven 3.8+**
- **MySQL** (for production) or H2 in-memory (for development — zero setup)

---

## 🚀 Quick Start (Development with H2)

```bash
# 1. Clone / unzip the project
cd ai-farm-guide

# 2. Set your Anthropic API key in application.properties
# anthropic.api.key=YOUR_KEY_HERE

# 3. Build & run
mvn spring-boot:run
```

Server starts at **http://localhost:8080**

H2 Console available at **http://localhost:8080/h2-console**
- JDBC URL: `jdbc:h2:mem:aifarmdb`
- Username: `sa` | Password: *(empty)*

---

## 🗄️ Switch to MySQL (Production)

1. Create database:
```sql
CREATE DATABASE aifarmguide CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. In `application.properties`, comment out H2 lines and uncomment MySQL:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/aifarmguide?useSSL=false&serverTimezone=UTC
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

---

## 🔑 API Endpoints

### Auth (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new farmer |
| POST | `/api/auth/login` | Login, returns JWT token |

**Register body:**
```json
{
  "username": "kamalesh",
  "password": "pass1234",
  "email": "kamalesh@example.com",
  "fullName": "Kamalesh A P",
  "phoneNumber": "6552052061",
  "state": "Tamil Nadu",
  "city": "Chennai",
  "preferredLanguage": "en"
}
```

**Login response:**
```json
{
  "success": true,
  "data": {
    "token": "eyJhbGci...",
    "username": "kamalesh",
    "fullName": "Kamalesh A P",
    "role": "FARMER",
    "preferredLanguage": "en"
  }
}
```

---

### Market Prices (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/market-prices` | Latest prices (flat list) |
| GET | `/api/market-prices/grouped` | Grouped by category |
| GET | `/api/market-prices/category/{category}` | By category (Vegetables/Fruits/Flowers) |
| GET | `/api/market-prices/all` | All historical prices |

---

### Products (Public GET, Auth required for POST/PUT/DELETE)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/products` | List / filter products |
| GET | `/api/products/{id}` | Product detail |
| POST | `/api/products` | Add product 🔒 |
| PUT | `/api/products/{id}` | Update product 🔒 |
| DELETE | `/api/products/{id}` | Delete product 🔒 |
| GET | `/api/products/my` | Current user's products 🔒 |
| GET | `/api/products/meta` | States, cities, categories for filters |

**Filter query params:** `?category=Flowers&state=Goa&city=South Goa&minPrice=100&maxPrice=5000&minQty=1&maxQty=1000&search=lotus&sortBy=price_asc`

**sortBy values:** `price_asc`, `price_desc`, `qty_asc`, `qty_desc`, `newest`

**Add product body:**
```json
{
  "farmerName": "Kamalesh A P",
  "state": "Goa",
  "city": "South Goa",
  "category": "Flowers",
  "productName": "Lotus",
  "farmerPhone": "6552052061",
  "price": 1200,
  "quantity": 1
}
```

---

### News (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/news?lang=en` | Latest 10 news articles |
| GET | `/api/news/all?lang=ta` | All news in Tamil |
| GET | `/api/news/category/PEST_CONTROL?lang=en` | By category |
| GET | `/api/news/{id}` | Single article |

**Categories:** `WEATHER_AND_FARMING`, `GOVERNMENT_POLICY`, `PEST_CONTROL`, `MARKET_NEWS`

---

### AI Chat (Auth required 🔒)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/ai/chat` | Send message to AI farming assistant |
| GET | `/api/ai/history` | Get chat history |

**Chat body:**
```json
{
  "message": "What pesticide should I use for tomato leaf curl virus?",
  "language": "en",
  "history": [
    { "role": "user", "content": "I grow tomatoes" },
    { "role": "assistant", "content": "Great! Tomatoes are wonderful..." }
  ]
}
```

**Tamil:**
```json
{
  "message": "தக்காளியில் பூச்சி தாக்குதல் இருக்கிறது. என்ன செய்வது?",
  "language": "ta"
}
```

---

### User (Auth required 🔒)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/user/profile` | Get profile |
| PATCH | `/api/user/profile` | Update name, phone, state, city |
| PATCH | `/api/user/language` | Switch language (`en` or `ta`) |

---

## 🔐 Using JWT in Frontend

After login, store the token and attach it to every protected request:

```javascript
// Login
const res = await fetch('http://localhost:8080/api/auth/login', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({ username: 'kamalesh', password: 'pass1234' })
});
const { data } = await res.json();
localStorage.setItem('token', data.token);

// Authenticated request
const products = await fetch('http://localhost:8080/api/products', {
  headers: { 'Authorization': `Bearer ${localStorage.getItem('token')}` }
});
```

---

## 🤖 AI Chat Setup

1. Get your API key from [https://console.anthropic.com/](https://console.anthropic.com/)
2. Set it in `application.properties`:
```properties
anthropic.api.key=sk-ant-api03-...
```

The AI is pre-configured with a farming-specific system prompt in both **English and Tamil**.

---

## 📦 Build for Production

```bash
mvn clean package -DskipTests
java -jar target/ai-farm-guide-1.0.0.jar
```

---

## 🌐 CORS Configuration

By default, the backend allows requests from:
- `http://localhost:3001` (your React frontend)
- `http://localhost:3000`

To add more origins, update `application.properties`:
```properties
app.cors.allowed-origins=http://localhost:3001,https://yourdomain.com
```

---

## 📋 Auto-Seeded Data

On first startup, the following data is automatically inserted:
- **15 market prices** (Vegetables, Fruits, Flowers) matching the UI
- **8 news articles** (5 English + 3 Tamil) covering Weather, Government Policy, Pest Control

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Framework | Spring Boot 3.2 |
| Security | Spring Security + JWT |
| Database | MySQL / H2 |
| ORM | Spring Data JPA (Hibernate) |
| AI | Anthropic Claude API |
| Build | Maven |
| Java | 17 |
