# Finance Dashboard Backend

## About the Project

This project is a backend system for a finance dashboard.  
It helps manage financial records like income and expenses and provides summary data for a dashboard.

The main focus of this project is to design a clean backend with proper structure, APIs, and data handling.

---

## What this project does

- Users can register and login
- Each user has a role (Admin, Analyst, Viewer)
- Admin can manage records
- Analyst can view data and insights
- Viewer has limited access

- Users can add financial records (income or expense)
- Records can be viewed and filtered
- Dashboard shows:
  - Total income
  - Total expenses
  - Balance
  - Category-wise summary

---

## Technologies used

- Java
- Spring Boot
- MySQL
- JPA / Hibernate

---

## API examples

Authentication:
- POST /auth/register  
- POST /auth/login  

Records:
- POST /records  
- GET /records  
- GET /records/filter/category?category=Food  
- GET /records/filter/type?type=EXPENSE  

Dashboard:
- GET /dashboard/summary  
- GET /dashboard/category-summary  

---

## How to run the project

1. Clone the repository  
2. Open in Eclipse or any IDE  
3. Configure database in application.properties  

Example:

spring.datasource.url=jdbc:mysql://localhost:3306/finance_db  
spring.datasource.username=root  
spring.datasource.password=yourpassword  

4. Run the Spring Boot application  

---

## How to test

You can use Postman to test all the APIs.

---

## Note

This is a backend-only project.  
Frontend can be added later using React or any other framework.

---

## Status

Project is completed and all APIs are working.
