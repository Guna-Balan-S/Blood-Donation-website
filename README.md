Advanced Blood Donation Backend (Local Only) - Spring Boot + MySQL + JWT

What's included:
- JWT authentication (register/login)
- Role support (ROLE_ADMIN, ROLE_USER)
- Donor endpoints (add/search)
- Blood request endpoints (create/list/update)
- Passwords are encoded with BCrypt at registration

Prerequisites (local):
- Java 11+
- Maven
- MySQL server running locally

Setup steps:
1. Create database:
   - Open MySQL and run:
     CREATE DATABASE blood_db;

2. Edit application.properties (src/main/resources/application.properties)
   - Set spring.datasource.username and spring.datasource.password

3. Build and run:
   mvn clean package
   mvn spring-boot:run

4. Create an admin:
   - Option A: Call /auth/register to create a user (will be ROLE_USER). Then manually update DB to give ROLE_ADMIN, or
   - Option B: Use MySQL to insert admin role and user (password must be BCrypt encoded).
   Example to create admin via REST:
     POST /auth/register
     { "username":"admin", "password":"admin123", "name":"Admin", "phone":"000", "city":"Nowhere" }
   Then in MySQL assign ROLE_ADMIN to user in user_roles table.

API:
- POST /auth/register  => register (username, password, name, phone, city)
- POST /auth/login     => login returns { "token": "..." }
- POST /donor/add      => add donor (auth required)
- GET  /donor/search/{group} => search donors (auth required)
- POST /request/create => create blood request (auth required)
- GET  /request/all    => list requests (auth required)

Notes:
- For local testing you can disable security temporarily by modifying SecurityConfig (not recommended).
- JWT secret is in application.properties (change for production).
- This is starter code; add validation/exception handling and email notifications as needed.

If you'd like, I can:
- Add Dockerfile for local containerization
- Provide a small Postman collection to test endpoints
- Add automated SQL script to create an admin with encoded password
