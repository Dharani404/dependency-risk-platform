\# Day 6 – User Management and Security



\## 1. Objective

Implemented user registration, authentication, password encryption, and role-based authorization.



\## 2. Features Implemented



\- User registration using name, email, and password.

\- Email validation and password length validation.

\- Duplicate email prevention.

\- Default role assignment as DEVELOPER.

\- Password encryption using BCrypt.

\- User details stored in MySQL.

\- User authentication using Spring Security and HTTP Basic Authentication.

\- Role-based access control for ADMIN-only endpoints.



\## 3. Main Components



\- User.java – User entity mapped to the users table.

\- UserRepository.java – Database operations.

\- RegisterRequest.java – Registration request and validation.

\- UserResponse.java – Safe response without password.

\- UserService.java – Registration and business logic.

\- UserController.java – REST API endpoints.

\- CustomUserDetailsService.java – Loads users for authentication.

\- SecurityConfig.java – Security and authorization configuration.



\## 4. API Endpoints



| Method | Endpoint | Purpose |

|---|---|---|

| POST | /api/users/register | Register a new user |

| GET | /api/users/me | Get authenticated user's email |

| GET | /api/users/admin-check | Admin-only access test |



\## 5. Testing Results



\- Successful registration: Passed.

\- Invalid input validation: Passed.

\- Duplicate email: Returned 409 Conflict.

\- Password encryption: Verified BCrypt hash in database.

\- Correct login credentials: Passed.

\- Incorrect login credentials: Returned 401 Unauthorized.

\- Developer accessing admin endpoint: Returned 403 Forbidden.



\## 6. Database and Configuration



\- Database: dependency\_risk\_db

\- Table: users

\- Password configuration uses the DB\_PASSWORD environment variable.

\- Passwords are stored as BCrypt hashes, not plain text.



\## 7. GitHub



Implementation committed and pushed successfully.



Commit: 25ba1d9 – Implement user registration and security



\## 8. Learning Outcome



Understood authentication, authorization, roles, password encryption, validation, REST APIs, and the responsibilities of Controller, Service, Repository, Entity, and DTO classes.



\## 9. Next Step



Proceed to project management functionality.

