# ⚡ Electric Hazard Service Management Backend System

A scalable **microservices-based backend system** for managing electrician service requests, real-time tracking, intelligent matching, booking workflow, and payment processing using **Kafka-based event-driven architecture**.

---

## 🏗️ Architecture Overview


Customer → Booking Service → Matching Service → Realtime Service
↓
Electrician Assigned
↓
Payment Service (Razorpay)
↓
Work Completed Event
↓
Payment Success / Refund Flow


---

## 🧩 Microservices

- 👤 User Service
- 📦 Booking Service
- ⚙️ Matching Service
- 📍 Realtime Tracking Service
- 💰 Pricing Service
- 💳 Payment Service

---

## ⚙️ Tech Stack

- Java 21
- Spring Boot 3+
- Spring Cloud (Eureka + Config Server)
- Spring Data JPA
- MySQL
- Apache Kafka
- OpenFeign
- Redis GEO (Location tracking)
- Razorpay Payment Gateway
- REST APIs

---

# 🚀 Service Details & APIs

---

# 👤 USER-SERVICE
**Base URL:** `http://localhost:8081`

### APIs

Create User

POST /users


Get User

GET /users/{userId}


Get All Users

GET /users


---

# 📦 BOOKING-SERVICE
**Base URL:** `http://localhost:8084`

### APIs

Create Booking

POST /bookings


```json
{
  "customerId": 101,
  "description": "AC repair and wiring work",
  "customerLatitude": 23.25,
  "customerLongitude": 77.41
}

Get Booking

GET /bookings/{bookingId}

Get All Bookings

GET /bookings
⚙️ MATCHING-SERVICE

Base URL: http://localhost:8085

APIs

Assign Electrician

POST /assign
{
  "bookingId": 4
}

Retry Assignment

POST /assign/retry
{
  "bookingId": 4,
  "rejectedElectricianId": 101
}
📍 REALTIME-SERVICE

Base URL: http://localhost:8082

APIs

Update Location

POST /location/update
{
  "electricianId": 101,
  "latitude": 23.2599,
  "longitude": 77.4126
}

Find Nearby Electricians

GET /tracking/nearby?latitude=23.25&longitude=77.41&radius=5
💰 PRICING-SERVICE

Base URL: http://localhost:8083

APIs

Get Estimate

GET /pricing/estimate/{bookingId}

Create Pricing

POST /pricing/create
💳 PAYMENT-SERVICE

Base URL: http://localhost:8086

APIs

Create Payment

POST /payments/create/{bookingId}

Get Payment

GET /payments/{bookingId}

Create Razorpay Order

POST /payments/create-order
{
  "bookingId": 4
}

Refund Payment

POST /refund
{
  "paymentId": 1,
  "refundAmount": 1200,
  "reason": "Service not completed"
}
🔄 Kafka Event Flow
Booking Created
     ↓
Matching Service
     ↓
Electrician Assigned
     ↓
Work Completed Event
     ↓
Payment Service (Kafka Listener)
     ↓
Payment Success / Failure
     ↓
Refund (if required)
🔥 Key Features
Microservices architecture
Event-driven communication using Kafka
Real-time electrician tracking (Redis GEO)
Intelligent matching system
Retry mechanism for assignment
Razorpay payment integration
Refund system
Feign client communication
Scalable backend design
🚀 How to Run
1. Start infrastructure
Eureka Server
Config Server
Kafka
MySQL
Redis
2. Run services in order
User Service
Booking Service
Realtime Service
Pricing Service
Matching Service
Payment Service
📌 Future Improvements
API Gateway (Spring Cloud Gateway)
JWT Authentication
Docker & Kubernetes deployment
Circuit Breaker (Resilience4j)
Centralized logging (ELK Stack)
Payment webhook verification
👨‍💻 Author

Himanshu Raj

Backend Developer | Java | Spring Boot | Microservices | Kafka
