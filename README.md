# LeaveSphere – Employee Leave Management System

LeaveSphere is a web-based Employee Leave Management System designed to simplify and streamline the process of applying for, managing, and approving employee leave requests. It provides separate functionalities for employees and managers through a role-based system, making leave management more organized, transparent, and efficient.

##  Features

### Employee Module
- **User Registration & Login:** Secure registration and authentication.
- **Leave Application:** Submit leave requests by specifying leave type, dates, and reason.
- **Manage Leave Requests:** Edit or delete leave requests that are still pending.
- **Leave Status Tracking:** View the status of submitted requests – Pending, Approved, or Rejected.
- **Leave History:** Access a complete history of previously submitted leave applications.
- **Leave Balance:** Track available leave balances.

### Manager Module
- **Manager Authentication:** Dedicated login and access to manager functionalities.
- **View Leave Requests:** View all leave requests submitted by employees, including pending, approved, and rejected requests.
- **Approve or Reject Requests:** Review pending applications and make approval decisions.
- **Employee Leave History:** View an employee's complete leave history.
- **Dashboard Analytics:** Monitor approved, rejected, and pending leave requests through dynamic statistics.
- **Employees on Leave:** View employees who are currently on approved leave.

## Tech Stack

| Category | Technologies |
|---|---|
| Backend | Java, Spring Boot |
| Security | Spring Security, JWT |
| Database | MySQL |
| Frontend | HTML, CSS, JavaScript |
| API Communication | REST APIs, Fetch API |
| Development Tools | IntelliJ IDEA, MySQL Workbench, Postman, Git, GitHub |

## Project Architecture

LeaveSphere follows a layered architecture to maintain separation of concerns and make the application easier to maintain.

- **Controller Layer:** Handles incoming HTTP requests and exposes REST API endpoints.
- **Service Layer:** Contains business logic, including leave application and approval workflows.
- **Repository Layer:** Handles database operations using Spring Data JPA.
- **Model Layer:** Defines entities such as Users and Leave Requests.
- **Security Layer:** Handles JWT-based authentication and role-based authorization.
- **Frontend:** Provides separate interfaces for employees and managers and communicates with the backend through REST APIs.

### Application Workflow

1. Employees register and log in to the application.
2. Employees submit leave requests through the employee dashboard.
3. The submitted requests are stored in the MySQL database with a Pending status.
4. Managers view and review submitted requests through the manager dashboard.
5. Managers approve or reject pending requests.
6. Employees can track the updated status of their requests and view their leave history.

## Database Design

The application uses MySQL for persistent data storage.

**User**
- Stores user information and login credentials.
- Maintains user roles, such as Employee and Manager.

**LeaveRequest**
- Stores leave-related information, including:
  - Leave type
  - Start date and end date
  - Reason for leave
  - Request status
  - Request creation date
  - Associated employee

A user can have multiple leave requests, establishing a one-to-many relationship between the User and LeaveRequest entities.

## Security

- JWT-based authentication for securing API endpoints.
- Role-based authorization to separate employee and manager access.
- Password validation during user registration.
- Protected endpoints for authenticated operations.

## Getting Started

Follow these steps to run LeaveSphere locally.

### Prerequisites

Make sure you have the following installed:

- Java (compatible with the project configuration)
- Maven
- MySQL Server
- IntelliJ IDEA or another Java IDE
- A modern web browser

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY-NAME.git
```

### 2. Configure the Database

Create a MySQL database:

```sql
CREATE DATABASE leave_management;
```

Update the database configuration in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/leave_management
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the credentials with your local MySQL configuration.

### 3. Run the Backend

Navigate to the backend project directory and run:

```bash
mvn spring-boot:run
```

The Spring Boot application will start on:

```text
http://localhost:8080
```

### 4. Run the Frontend

Open the frontend HTML files in your browser or run them using a local development server.

Ensure that the frontend API base URL matches the backend server configuration.

## 📁 Project Structure

```text
LeaveSphere/
│
├── .mvn/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/leave_management/
│       │       ├── config/
│       │       ├── controller/
│       │       ├── dto/
│       │       ├── exception/
│       │       ├── frontend/
│       │       ├── model/
│       │       ├── repository/
│       │       ├── service/
│       │       │
│       │       └── LeaveManagementApplication.java
│       │
│       └── resources/
│
├── .gitattrributes
├── .gitignore
├── mvnw
├── mvn.cmd
├── pom.xml
└── README.md
```

### Package Description

| Package | Responsibility |
|---|---|
| `config` | Application and security configuration |
| `controller` | Handles HTTP requests and REST API endpoints |
| `dto` | Data Transfer Objects used to transfer data |
| `exception` | Handles application exceptions and error responses |
| `frontend` | Contains frontend application files |
| `model` | Defines database entities such as User and LeaveRequest |
| `repository` | Handles database operations using Spring Data JPA |
| `service` | Contains application business logic |

`LeaveManagementApplication.java` is the main entry point of the Spring Boot application.

## 🔮 Future Enhancements

- Automated email notifications for leave application updates.
- Leave calendar with visual representation of employee absences.
- Advanced leave analytics and reporting.
- Multi-level leave approval workflows.
- Mobile-friendly interface and application support.

## 👩‍💻 Contributors

Developed as a project to demonstrate full-stack web development using Java Spring Boot, REST APIs, MySQL, and frontend technologies.

---

**LeaveSphere – Making Employee Leave Management Simpler and More Efficient.**
