
# Internal Company Portal

A full-stack internal company portal built with Spring Boot and React that supports user authentication, role-based access control, PTO request management, and admin user management.

This project simulates a real internal tool used by companies to manage employees and workflows.


## Features

#### Authentication and Security 
* JWT-based login system
* Secure API endpoints using Spring Security
* Role-based access control:
    * EMPLOYEE
    * MANAGER
    * ADMIN

#### Employee
* Submit PTO requests
* View personal PTO request history
* Form validation and error handling

#### Manager 
* View all PTO requests
* Approve or deny requests
* Only actionable when status is PENDING

#### Admin 
* View all users
* Create new users
* Update user roles
* Delete users (with safeguards)
* Prevent duplicate emails
* Full validation and error handling

#### Validation and UX
* Backend validation using annotations like @Valid, @NotBlank, @Size, etc.
* Global exception handling for clean error messages
* Frontend validation (disabled buttons, error feedback)
* Dynamic status badges (Pending / Approved / Denied)
## Tech Stack

#### Backend
* Java
* Spring Boot
* Spring Security
* JWT Authentication
* Spring Data JPA
* H2 Database

#### Frontend
* React (Vite)
* JavaScript
* Fetch API
* Custom CSS

## Project Structure
* company-portal/
    * ├── backend/ # Spring Boot API
    * ├── frontend/ # React app
    * └── README.md
## How To Run
1. Clone the repo  
`git clone https://github.com/sebastian-kline/company-portal.git`
2. Run the backend:  
`Open the backend/ folder in IntelliJ (or your preferred IDE)`  
`Locate CompanyPortalApplication.java inside the ./src/main/java/com/sebastiankline/company_portal directory`  
`Click run`
* Backend runs on http://localhost:8080
3. Run the frontend:  
`cd frontend`  
`npm install`  
`npm run dev`  
* Frontend runs on: http://localhost:5173

#### Default Admin Login
##### A default admin user is created on startup:
* Email: admin@company.com
* Password: test123
## API Overview

POST /auth/login → Login (Public)  
GET /users/me → Current user (Authenticated)  
POST /users → Create user (Admin)  
PUT /users/{id}/role → Update role (Admin)  
DELETE /users/{id} → Delete user (Admin)  

POST /pto/{userId} → Create PTO request (Employee)  
GET /pto/{userId} → View own PTO (Employee)  
GET /pto/all → View all PTO (Manager/Admin)  
PUT /pto/{id}/approve → Approve PTO (Manager/Admin)  
PUT /pto/{id}/deny → Deny PTO (Manager/Admin)
## Notes

* H2 database is file-based and not committed to Git
* `.gitignore` excludes database and build files
* App auto-initializes with a default admin user
## Future Improvements

* Password hashing (BCrypt)
* Improved UI (component library or Tailwind)
* DTO-based request handling
## Author

[@sebastian-kline](https://github.com/sebastian-kline)