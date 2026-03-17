# 🥦 VeggieMart Backend API

A Spring Boot REST API backend for the VeggieMart online vegetable ordering platform.

---

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot 3.2**
- **Spring Security**
- **MySQL** (Database)
- **Hibernate / JPA**
- **Twilio** (OTP Verification)
- **JavaMailSender** (Email Notifications)
- **Razorpay** (Payment Gateway)
- **Maven** (Build Tool)

---

## ✨ Features

- ✅ User Registration with Phone OTP verification (Twilio)
- ✅ User Login with JWT Authentication
- ✅ Admin Panel APIs (Orders, Vegetables, Dashboard)
- ✅ Vegetable listing with price and availability management
- ✅ Cart Management (Add, Remove, Clear)
- ✅ Order Placement and Order History
- ✅ COD and Online Payment (Razorpay)
- ✅ Email Notification to Admin on new order
- ✅ Order Status Update by Admin

---

## 📁 Project Structure

```
src/
├── controller/
│   ├── AuthController.java
│   ├── AdminController.java
│   ├── OrderController.java
│   ├── CartController.java
│   ├── OtpController.java
│   └── RazorpayController.java
├── service/
│   ├── UserService.java
│   ├── OrderService.java
│   ├── EmailService.java
│   ├── NotificationService.java
│   ├── OtpService.java
│   └── RazorpayService.java
├── entity/
│   ├── User.java
│   ├── Order.java
│   ├── CartItem.java
│   └── Vegetable.java
├── repository/
│   ├── UserRepository.java
│   ├── OrderRepository.java
│   ├── CartItemRepository.java
│   └── VegetableRepository.java
└── dto/
    ├── LoginRequest.java
    ├── LoginResponse.java
    └── PaymentDto.java
```

---

## ⚙️ Setup Instructions

### 1. Clone the repository
```bash
git clone https://github.com/samathachiruthani-dotcom/veggimart-backend-api.git
cd veggimart-backend-api
```

### 2. Create `application.properties`
Create this file at `src/main/resources/application.properties`:

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/your_db_name
spring.datasource.username=your_db_username
spring.datasource.password=your_db_password
spring.jpa.hibernate.ddl-auto=update

# Mail
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
admin.email=your_email@gmail.com

# Twilio (OTP)
twilio.account.sid=your_twilio_sid
twilio.auth.token=your_twilio_token
twilio.verify.service.sid=your_verify_sid

# Razorpay
razorpay.key.id=your_razorpay_key
razorpay.key.secret=your_razorpay_secret

# Admin
admin.password=your_admin_password
```

### 3. Run the project
```bash
mvn spring-boot:run
```

Server runs on → `http://localhost:8080`

---

## 🔗 API Endpoints

### Auth
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login user |

### OTP
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/otp/send` | Send OTP to phone |
| POST | `/api/otp/verify` | Verify OTP |

### Vegetables
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/vegetables` | Get all vegetables |

### Cart
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/cart/{userId}` | Get cart items |
| POST | `/api/cart/add` | Add to cart |
| DELETE | `/api/cart/remove/{id}` | Remove from cart |

### Orders
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/orders/checkout` | Place order |
| GET | `/api/orders/user/{userId}` | Get user orders |

### Admin
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/admin/login` | Admin login |
| GET | `/api/admin/orders` | Get all orders |
| PUT | `/api/admin/update-order-status` | Update order status |
| GET | `/api/admin/vegetables` | Get all vegetables |
| PUT | `/api/admin/update-vegetable/{id}` | Update vegetable price |

---

## 🔐 Security Notes

- `application.properties` is excluded from version control
- Never share your Twilio, Razorpay, or database credentials
- Admin routes are protected with JWT token

---

## 📱 Frontend Repository

Frontend (React) repo → [veggimart-frontend](https://github.com/samathachiruthani-dotcom/veggimart-frontend)

---

## 👩‍💻 Developer

**Samatha Chiruthani**
- GitHub: [@samathachiruthani-dotcom](https://github.com/samathachiruthani-dotcom)
- Email: samathachiruthani@gmail.com
