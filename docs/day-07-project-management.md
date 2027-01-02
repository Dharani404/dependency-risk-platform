# Day 7 – Project Management Module

## 1. Objective

The objective of Day 7 was to develop a Project Management Module that allows authenticated developers to create, view, update and delete their own projects.

## 2. Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Spring Security
- Postman
- Maven

## 3. Implementation

Created the following Java classes inside the `com.dependencyrisk.platform.project` package:

1. **Project.java** – Entity class representing a project.
2. **ProjectRepository.java** – Handles database operations.
3. **ProjectRequest.java** – Receives project input and validates the project name.
4. **ProjectResponse.java** – Returns project details without exposing user information.
5. **ProjectService.java** – Contains project management business logic.
6. **ProjectController.java** – Exposes REST API endpoints.

## 4. Database Design

Created the `projects` table in MySQL.

Columns:

- `id` – Primary key.
- `name` – Project name.
- `description` – Project description.
- `user_id` – Foreign key referencing the users table.
- `created_at` – Project creation timestamp.

Relationship:

One user can have multiple projects.

Each project belongs to one user.

## 5. REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/projects` | Create a project |
| GET | `/api/projects` | View my projects |
| GET | `/api/projects/{id}` | View a specific project |
| PUT | `/api/projects/{id}` | Update a project |
| DELETE | `/api/projects/{id}` | Delete a project |

All project endpoints require authentication.

## 6. Security and Ownership

Implemented project ownership using the authenticated user's email.

- Developers can create their own projects.
- Developers can view only their own projects.
- Developers can update only their own projects.
- Developers can delete only their own projects.
- Developers cannot access projects belonging to other users.

The repository uses `findByIdAndUser()` to verify project ownership.

## 7. Testing Using Postman

The following operations were tested successfully:

1. Created a project named Banking Application.
2. Retrieved the project list.
3. Retrieved a specific project.
4. Updated the project details.
5. Deleted the project.
6. Verified that the deleted project no longer appeared in the list.
7. Tested access using a second developer account.

### Ownership Testing Results

**Test 1:** Second developer attempted to access another developer's project.

Expected result: 404 Not Found.

Actual result: 404 Not Found – Project not found.

**Test 2:** Second developer requested their project list.

Expected result: Empty list.

Actual result: `[]`

Both ownership tests passed.

## 8. Outcome

Successfully implemented and tested the Project Management Module with CRUD operations, database integration, authentication and user-level project ownership.

