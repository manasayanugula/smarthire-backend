# SmartHire Backend

A Spring Boot backend application for managing job applications.

---

## 🚀 Features
- User management APIs (Create, Fetch)
- Job application CRUD operations
- Update job application status
- Input validation using Jakarta Validation
- Global exception handling
- Custom exception handling (JobNotFound)
- Clean layered architecture (Controller, Repository, DTO)

---

## 🛠 Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA (Hibernate)
- H2 In-Memory Database
- Maven
- Lombok

---

## 📌 API Endpoints

### Users
- POST `/users` → Create user  
- GET `/users` → Get all users  

### Jobs
- POST `/jobs` → Create job application  
- GET `/jobs` → Get all jobs  
- PUT `/jobs/{id}/status` → Update job status  
- DELETE `/jobs/{id}` → Delete job  

---

## ▶️ How to Run
1. Clone the repository  
2. Open in IntelliJ / any IDE  
3. Run `SmarthireApplication.java`  

Open:
- http://localhost:8080/users  
- http://localhost:8080/jobs  

---

## 🗄 H2 Database Console
- URL: http://localhost:8080/h2-console  
- JDBC URL: jdbc:h2:mem:testdb  
- Username: `sa`  
- Password: *(leave empty)*  

---

## 📖 Notes
- Uses in-memory database (data resets on restart)  
- Designed as backend-only application (can be extended with frontend)  

---

## 🚧 Future Improvements
- Add authentication using Spring Security (JWT)  
- Deploy application on AWS (EC2 / Docker)  
- Integrate frontend (React)  
