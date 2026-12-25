# Issue Tracking and Management System

A full-stack web application built to manage, track, and update software development issues. The application provides secure user authentication, role-based access control, and issue management through a React frontend and Spring Boot REST API.

## Features

- User registration and login.
- JWT-based authentication.
- Role-based access control for Admin and Developer users.
- Create, view, update, and delete issues based on permissions.
- Search issues by title.
- Filter issues by status.
- Assign issues to users.
- Track issue status and priority.
- Responsive dashboard for desktop and mobile screens.
- REST API documentation using Swagger UI.

## Technology Stack

### Backend
- Java 17
- Spring Boot 3.5.3
- Spring Security
- Spring Data JPA
- Hibernate
- JWT Authentication
- Maven
- MySQL 8.0

### Frontend
- React
- JavaScript
- Vite
- Axios
- React Router DOM
- Lucide React
- CSS

### Development Tools
- Eclipse IDE
- MySQL Command Line Client
- Git and GitHub
- Postman
- Swagger UI

## Project Structure

### Backend

```text
issue-tracker/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/priya/issuetracker/
│       │       ├── config/
│       │       ├── controller/
│       │       ├── entity/
│       │       ├── exception/
│       │       ├── repository/
│       │       ├── security/
│       │       └── service/
│       └── resources/
│           └── application.properties
├── pom.xml
├── screenshots/
└── README.md
```

### Frontend

The React frontend is maintained separately in the `issue-tracker-frontend` project folder.

```text
issue-tracker-frontend/
├── src/
│   ├── components/
│   ├── context/
│   ├── pages/
│   ├── services/
│   ├── App.jsx
│   └── index.css
├── package.json
└── README.md
```

## User Roles

### Admin
- Create new issues.
- View all issues.
- Update existing issues.
- Delete issues.

### Developer
- View issues.
- Search and filter issues.
- Update existing issues.

## Database Configuration

1. Install MySQL 8.0.
2. Create the database:

```sql
CREATE DATABASE issue_tracker;
```

3. Configure database credentials using environment variables:

```text
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
```

4. Configure a strong Base64-encoded JWT signing secret using the `JWT_SECRET` environment variable.

Never commit database passwords or JWT secrets to GitHub.

## Backend Setup

1. Open the backend project in Eclipse or another Java IDE.
2. Ensure Java 17 and Maven are installed.
3. Configure the required environment variables:
   - `DB_USERNAME`
   - `DB_PASSWORD`
   - `JWT_SECRET`
4. Run the main Spring Boot application:

```text
IssueTrackerApplication.java
```

Backend URL:

```text
http://localhost:8080
```

Swagger API documentation:

```text
http://localhost:8080/swagger-ui/index.html
```

## Frontend Setup

1. Open the frontend project folder.
2. Open a terminal in that folder.
3. Install dependencies:

```bash
npm install
```

4. Start the React development server:

```bash
npm run dev
```

Frontend URL:

```text
http://localhost:5173
```

Ensure the backend server and MySQL database are running before using the application.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a user |
| POST | `/api/auth/login` | Authenticate a user |
| GET | `/api/issues` | Retrieve all issues |
| GET | `/api/issues/{id}` | Retrieve an issue |
| POST | `/api/issues` | Create an issue |
| PUT | `/api/issues/{id}` | Update an issue |
| DELETE | `/api/issues/{id}` | Delete an issue |

Protected endpoints require a valid JWT bearer token. Access is also controlled by user roles.

## Security

- Passwords are stored using BCrypt hashing.
- JWT tokens are used for stateless authentication.
- Spring Security protects API endpoints.
- Role-based authorization restricts administrative operations.
- CORS is configured for the local React development server.
- Sensitive credentials are supplied through environment variables.

## Future Improvements

- Issue comments and activity history.
- Email notifications.
- File attachments.
- Advanced reporting and analytics.
- Production deployment.

## Application Screenshots

### Login Page

![Login Page](screenshots/login.png)

### Issue Dashboard

![Issue Dashboard](screenshots/dashboard.png)

### Admin Dashboard

![Admin Dashboard](screenshots/admin-dashboard.png)

## Author

**Priya B A**

B.E. Artificial Intelligence and Data Science

GitHub: [priyaba-04](https://github.com/priyaba-04)
