# 📝 Blog Platform API (Spring Boot)

## 📌 Overview
This is a secure Blog Platform REST API built using Spring Boot. It supports user authentication, role-based authorization, and full CRUD operations for posts and comments. It also integrates Cloudinary for image uploads.

---

## 🚀 Features
- 🔐 JWT-based Authentication & Authorization
- 👤 User Registration & Login
- 📝 CRUD Operations for Posts
- 💬 Comment System
- ☁️ Image Upload using Cloudinary
- 🔄 RESTful APIs
- 🗄️ MySQL Database Integration

---

## 🛠️ Tech Stack
- Java
- Spring Boot
- Spring Security (JWT)
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Cloudinary

---

## 📂 Project Structure
src/
└── main/
├── java/com/hardik/blogplatformapi/
│ ├── controller/
│ ├── service/
│ ├── repository/
│ ├── model/
│ ├── configuration/
│ └── security/
└── resources/


## ⚙️ Setup & Run

### 1. Clone Repository

git clone https://github.com/hardik-kaushik07/blogplatform-app.git

### 2. Navigate to Project

cd your-repo-name


### 3. Configure Environment
Create `application.properties` and add:


spring.datasource.url=jdbc:mysql://localhost:3306/your_db
spring.datasource.username=your_username
spring.datasource.password=your_password

cloudinary.cloud_name=your_cloud_name
cloudinary.api_key=your_api_key
cloudinary.api_secret=your_api_secret

### 4. Run Application

mvn spring-boot:run


---

## 🔑 Authentication
- Uses JWT Token
- Roles: `USER`, `ADMIN`
- Secure endpoints using Spring Security

---

## 📬 API Endpoints (Sample)

| Method | Endpoint | Description |
|--------|---------|------------|
| POST | /register | Register user |
| POST | /login | Login & get token |
| POST | /api/upload/upload | Upload image |
| GET | /posts | Get all posts |
| POST | /posts | Create post |
| POST | /comments | Add comment |

---

## 📸 Image Upload
- Uses Cloudinary for storing images
- Returns image URL after upload

---

## 🔐 Security Note
Sensitive data like API keys and database credentials are excluded using `.gitignore`.

---

## 📈 Future Improvements
- Pagination & Sorting
- Like/Dislike System
- Frontend Integration
- Docker Deployment

---

## 👨‍💻 Author
**Hardik Kaushik**

---

## ⭐ Support
If you like this project, give it a ⭐ on GitHub!
