# 📢 Sale Campaign Management System (Spring Boot)

A backend system built using **Spring Boot** to manage and automate **sales campaigns**, including products, discounts, and campaign tracking.

This project demonstrates how real-world systems handle promotional campaigns, pricing logic, and product management.

---

## 🚀 Features

### 📢 Campaign Management

* Create sale campaigns
* Define discount percentage
* Set campaign duration
* Activate / deactivate campaigns

### 🛍️ Product Management

* Add products
* View products
* Update product details
* Delete products

### 💸 Discount Handling

* Apply discounts to products
* Automatic price calculation
* Track discounted products

---

## 🏗️ Tech Stack

### Backend

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* Maven

### Database

* MySQL / H2 (configurable)

---

## 📁 Project Structure

Sale-Campaign-Management-System/
│
├── src/
│   ├── main/
│   │   ├── java/com/campaign/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── repository/
│   │   │   ├── model/
│   │   │   └── config/
│   │   └── resources/
│   │       ├── application.properties
│
├── pom.xml
└── README.md
```

---

## ⚙️ Setup & Installation

### 1️⃣ Clone Repository

git clone https://github.com/Vaidik-7474/campaign-pricing-api.git
```

---

### 2️⃣ Configure Database

Update `application.properties`:

spring.datasource.url=jdbc:mysql://localhost:3306/campaigndb
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3️⃣ Run Application

./mvnw spring-boot:run
```

---

## 🔌 API Endpoints

### 📢 Campaign APIs

| Method | Endpoint            | Description       |
| ------ | ------------------- | ----------------- |
| GET    | /api/campaigns      | Get all campaigns |
| POST   | /api/campaigns      | Create campaign   |
| PUT    | /api/campaigns/{id} | Update campaign   |
| DELETE | /api/campaigns/{id} | Delete campaign   |

---

### 🛍️ Product APIs

| Method | Endpoint           | Description      |
| ------ | ------------------ | ---------------- |
| GET    | /api/products      | Get all products |
| POST   | /api/products      | Add product      |
| PUT    | /api/products/{id} | Update product   |
| DELETE | /api/products/{id} | Delete product   |

---

## 🔄 Application Flow

1. Admin creates campaign
2. Admin sets discount & duration
3. Products are linked to campaign
4. Discount applied automatically
5. Campaign ends → prices revert
```

---

## 🧪 Testing APIs

Use:

* Postman
* Thunder Client (VS Code)

---

## 📌 Future Improvements

* Scheduled campaign activation (cron jobs)
* Multiple discount types (flat / percentage)
* Admin dashboard UI
* Analytics & reporting

---

## 👨‍💻 Author

Vaidik Lathiya
