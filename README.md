# Inturn Application - Spring Boot REST API

A professional Spring Boot application for managing internships, students, companies, and applications with JWT authentication.

## Features

- **JWT Authentication**: Secure token-based authentication with role-based access control
- **User Management**: Students and Companies with inheritance-based entity design
- **Internship Management**: Full CRUD operations with advanced filtering (location, work arrangement, salary)
- **Application System**: Students can apply to internships with status tracking (pending, accepted, rejected)
- **Saved Internships**: Students can bookmark internships for later
- **Industry Management**: Categorize companies by industry
- **File Upload**: Cloud-based file storage via Cloudinary for CVs and profile images
- **Pagination Support**: All list endpoints support pagination
- **Validation**: Comprehensive input validation using Bean Validation (JSR-303)
- **Exception Handling**: Global exception handler with detailed error responses
- **Password Security**: BCrypt password hashing
- **Stateless Sessions**: JWT-based stateless authentication

## Technology Stack

- **Java**: 22
- **Spring Boot**: 3.5.6
- **Spring Security**: Authentication and authorization
- **Spring Data JPA**: Database access layer
- **JWT (JJWT)**: 0.12.3 - Token generation and validation
- **MySQL**: Database
- **Cloudinary**: Cloud file storage
- **Lombok**: Reduce boilerplate code
- **Jakarta Validation**: Input validation
- **Maven**: Build tool

## Prerequisites

- JDK 22 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher
- Cloudinary account (for file uploads)

## Configuration

1. Create a MySQL database:
```sql
CREATE DATABASE inturn_project;
```

2. Update `src/main/resources/application.properties`:
```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/inturn_project
spring.datasource.username=your_username
spring.datasource.password=your_password

# Cloudinary Configuration
cloudinary.cloud-name=your_cloud_name
cloudinary.api-key=your_api_key
cloudinary.api-secret=your_api_secret

# JWT Configuration
jwt.secret=your_secret_key_at_least_256_bits
jwt.expiration=86400000
```

## Installation & Running

1. Clone the repository
2. Navigate to the project directory
3. Update database credentials in `application.properties`
4. Build the project:
```bash
mvn clean install
```

5. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Authentication
- `POST /api/auth/login` - Login and receive JWT token

### Students (6 endpoints)
- `POST /api/students` - Register a new student (returns JWT token)
- `GET /api/students/{id}` - Get student by ID
- `GET /api/students` - Get all students (paginated)
- `GET /api/students/open-to-work?openToWork=true` - Filter by availability
- `PUT /api/students/{id}` - Update student profile
- `DELETE /api/students/{id}` - Delete student

### Companies (6 endpoints)
- `POST /api/companies` - Register a new company (returns JWT token)
- `GET /api/companies/{id}` - Get company by ID
- `GET /api/companies` - Get all companies (paginated)
- `GET /api/companies/by-industry/{industryId}` - Get companies by industry
- `PUT /api/companies/{id}` - Update company
- `DELETE /api/companies/{id}` - Delete company

### Industries (6 endpoints)
- `POST /api/industries` - Create a new industry
- `GET /api/industries/{id}` - Get industry by ID
- `GET /api/industries` - Get all industries
- `GET /api/industries/paginated` - Get all industries (paginated)
- `PUT /api/industries/{id}` - Update industry
- `DELETE /api/industries/{id}` - Delete industry

### Internships (8 endpoints)
- `POST /api/internships` - Create internship (Company only)
- `GET /api/internships/{id}` - Get internship by ID
- `GET /api/internships` - Get all internships (paginated)
- `GET /api/internships/companies/{companyId}` - Get company's internships
- `GET /api/internships/by-work-arrangement?workArrangement=REMOTE` - Filter by work type
- `GET /api/internships/by-work-time?workTime=FULL_TIME` - Filter by time
- `GET /api/internships/by-location?city=Cairo&governorate=Cairo` - Filter by location
- `PUT /api/internships/{id}` - Update internship
- `DELETE /api/internships/{id}` - Delete internship

### Applications (8 endpoints)
- `POST /api/applications` - Apply to internship
- `GET /api/applications/students/{studentId}/internships/{internshipId}` - Get specific application
- `GET /api/applications` - Get all applications (paginated)
- `GET /api/applications/students/{studentId}` - Get student's applications
- `GET /api/applications/internships/{internshipId}` - Get internship applications
- `GET /api/applications/by-status?status=PENDING` - Filter by status
- `PATCH /api/applications/students/{studentId}/internships/{internshipId}` - Update application status
- `DELETE /api/applications/students/{studentId}/internships/{internshipId}` - Delete application

### Saved Internships (3 endpoints)
- `POST /api/saved-internships` - Save/bookmark an internship
- `GET /api/saved-internships/students/{studentId}` - Get student's saved internships
- `DELETE /api/saved-internships/students/{studentId}/internships/{internshipId}` - Remove saved internship

### File Upload
- `POST /api/upload` - Upload file to Cloudinary (multipart/form-data)

## Pagination

All paginated endpoints support the following query parameters:
- `page` - Page number (default: 0)
- `size` - Page size (default: 20)
- `sort` - Sort field and direction (e.g., `name,asc` or `createdAt,desc`)

Example:
```
GET /api/students?page=0&size=10&sort=name,asc
```

## Authentication Flow

1. **Register** as a student or company (returns JWT token)
2. **Login** to get JWT token
3. Include token in `Authorization` header: `Bearer <token>`

## Request/Response Examples

### Register Student
```json
POST /api/students
{
  "password": "securePassword123",
  "email": "student@example.com",
  "name": "John Doe",
  "about": "Computer Science student",
  "city": "Cairo",
  "governorate": "Cairo",
  "openToWork": true
}

Response:
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "email": "student@example.com",
  "role": "STUDENT"
}
```

### Login
```json
POST /api/auth/login
{
  "email": "student@example.com",
  "password": "securePassword123"
}

Response:
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "email": "student@example.com",
  "role": "STUDENT"
}
```

### Create Internship (Requires Company JWT)
```json
POST /api/internships
Headers: Authorization: Bearer <company_jwt_token>

{
  "companyId": 1,
  "title": "Software Engineering Intern",
  "description": "Work on exciting projects",
  "workArrangement": "HYBRID",
  "workTime": "FULL_TIME",
  "startDate": "2025-06-01",
  "endDate": "2025-08-31",
  "isPaid": true,
  "minExpectedSalary": 3000.00,
  "maxExpectedSalary": 5000.00,
  "city": "Cairo",
  "governorate": "Cairo",
  "responsibilities": [
    "Develop features",
    "Write tests",
    "Code reviews"
  ]
}
```

### Apply to Internship (Requires Student JWT)
```json
POST /api/applications
Headers: Authorization: Bearer <student_jwt_token>

{
  "studentId": 1,
  "internshipId": 1,
  "applicationDate": "2025-05-01"
}
```

## Error Handling

The API returns consistent error responses:

```json
{
  "timestamp": "2025-10-09T13:45:00",
  "status": 404,
  "error": "Not Found",
  "message": "Student not found with id: '999'",
  "path": "/api/students/999"
}
```

Validation errors include field-specific messages:
```json
{
  "timestamp": "2025-10-09T13:45:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "Input validation failed",
  "path": "/api/students",
  "validationErrors": {
    "email": "Email must be valid",
    "password": "Password must be between 6 and 255 characters"
  }
}
```

## Database Schema

The application uses JPA/Hibernate with the following entities:

- **User** (parent entity - table-per-subclass inheritance)
- **Student** (extends User)
- **Company** (extends User)
- **Industry**
- **Skill** (composite key: studentId + skillName)
- **Education** (composite key: studentId + educationId)
- **Experience** (composite key: studentId + experienceId)
- **Internship**
- **InternshipResponsibility**
- **Application** (composite key: studentId + internshipId)
- **SavedInternship** (composite key: studentId + internshipId)
- **CompanyBenefit**

## Security Implementation

✅ **JWT Authentication**: Token-based stateless authentication  
✅ **BCrypt Password Hashing**: All passwords encrypted before storage  
✅ **Role-Based Access Control (RBAC)**: Separate permissions for STUDENT and COMPANY roles  
✅ **Custom Security Filter**: JwtAuthenticationFilter validates tokens on every request  
✅ **Endpoint Protection**: 
  - Public: Registration, Login, View internships
  - Student Only: Apply to internships, Update student profile
  - Company Only: Create/Update/Delete internships

**Security Headers Required:**
```
Authorization: Bearer <jwt_token>
```

## License

This project is for educational purposes.

---

