# Card Advisor

A Spring Boot-based credit card recommendation engine that helps users identify the most suitable credit cards based on their spending patterns, income, reward preferences, forex usage, annual fees, and lounge benefits.

## Features

- Personalized credit card recommendations
- Income-based eligibility filtering
- Reward calculation across multiple spending categories
- Forex cost analysis
- Airport lounge benefit valuation
- Annual fee and fee waiver consideration
- Weighted recommendation scoring
- Ranked recommendations with explanations
- RESTful API with Swagger documentation
- MySQL database integration
- Docker containerization

---

## Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate

### Database
- MySQL

### Build & Deployment
- Maven
- Docker

### API Documentation
- OpenAPI / Swagger

---

## Recommendation Logic

The recommendation engine evaluates credit cards based on:

### Spending Categories
- Online Shopping
- Fuel
- Dining
- Travel
- Groceries
- Other Spending

### Additional Factors
- Annual Income Eligibility
- Forex Transaction Costs
- Annual Fees
- Fee Waiver Conditions
- Airport Lounge Access

### Weighted Scoring

Users can customize the importance of:

- Cashback / Rewards
- Lounge Benefits
- Annual Fees
- Forex Costs

A composite score and net value are calculated for every eligible card, and cards are ranked accordingly.

---

## API Endpoints

### Recommend Cards

```http
POST /recommend
```

#### Sample Request

```json
{
  "annualIncome": 700000,
  "online": 10000,
  "fuel": 3000,
  "dining": 5000,
  "travel": 2000,
  "groceries": 4000,
  "other": 3000,
  "monthlyForeign": 1000,
  "weightCashback": 0.6,
  "weightLounge": 0.2,
  "weightFee": 0.15,
  "weightForex": 0.05
}
```

#### Sample Response

```json
[
  {
    "rank": 1,
    "cardName": "HSBC Live+ Credit Card",
    "issuer": "HSBC",
    "totalRewards": 11340.0,
    "loungeValue": 0.0,
    "forexCost": 420.0,
    "effectiveFee": 0.0,
    "netValue": 10920.0,
    "compositeScore": 0.89,
    "finalScore": 0.93,
    "explanation": "Excellent rewards for your spending pattern"
  }
]
```

### Get All Cards

```http
GET /cards
```

### Get Card By ID

```http
GET /cards/{id}
```

### Health Check

```http
GET /health
```

---

## Running Locally

### Clone Repository

```bash
git clone <repository-url>
cd cardadvisor
```

### Create Database

```sql
CREATE DATABASE cardadvisor;
```

### Configure Database

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cardadvisor
spring.datasource.username=root
spring.datasource.password=your_password
```

### Run Application

```bash
mvn spring-boot:run
```

Application starts on:

```text
http://localhost:8080
```

---

## Swagger Documentation

After starting the application:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## Docker

Build image:

```bash
docker build -t cardadvisor .
```

Run container:

```bash
docker run -p 8080:8080 \
-e DB_URL=jdbc:mysql://<host>:3306/cardadvisor \
-e DB_USERNAME=<username> \
-e DB_PASSWORD=<password> \
cardadvisor
```

---

## Project Structure

```text
src
├── controller
├── dto
├── entity
├── repository
├── service
└── CardadvisorApplication.java
```

---


