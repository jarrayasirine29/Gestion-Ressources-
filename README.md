
# Gestion des employés

A web-based Human Resources Management System developed with **Spring Boot**, **Thymeleaf**, and **Microsoft SQL Server**.

The application simplifies employee record management by providing tools to register employees, manage their personal information, track professional experience, validate employee records, and visualize HR statistics through an interactive dashboard.

## Features

### 1. Authentication and Security
- Secure login system using Spring Security.
- Password encryption with BCrypt.
- User accounts stored in the `UTILISATEUR` database table.
- Role-based access management.

### 2. Main Dashboard
- Centralized navigation to the application's main modules.
- Access to employee management and statistical information.

### 3. Pending Employee Records
- Display of employees awaiting validation.
- Pagination and filtering by department, qualification, hiring date, and status.
- Search functionality using employee first and last names.

### 4. Employee Registration
- Complete employee registration form.
- Personal and contact information management.
- Addition of children and professional experiences.
- Automatic employee ID generation (`EMP0001`, `EMP0002`, etc.).

### 5. Employee Details and Management
- View complete employee records.
- Edit personal and professional information.
- Manage associated children and professional experiences.
- Validate employee records or delete them when necessary.

### 6. Statistical Dashboard
Interactive dashboard featuring:
- Total employee statistics.
- Male and female employee distribution.
- Employee distribution by department.
- Employee distribution by qualification.
- Statistics based on the number of children.

Charts are implemented using **Chart.js**.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3.3 | Backend framework |
| Spring MVC | Web application architecture |
| Spring Data JPA | Database interaction |
| Spring Security | Authentication and authorization |
| Thymeleaf | Server-side HTML rendering |
| Hibernate | ORM framework |
| Microsoft SQL Server | Relational database |
| Maven | Dependency and project management |
| Chart.js | Statistical visualization |
| JUnit 5 | Unit testing |

## Project Architecture

The application follows a layered MVC architecture, separating presentation, business logic, and data access.

```text
Browser
   |
   v
Controller Layer
   |
   v
Service Layer
   |
   v
Repository Layer
   |
   v
SQL Server Database
```

The application is organized into the following layers:

- **Controller:** Handles HTTP requests, communicates with services, and returns the appropriate views.
- **Service:** Implements business logic, validation rules, transactions, and statistical operations.
- **Repository:** Handles database operations through Spring Data JPA.
- **Model:** Contains JPA entities representing the database tables.
- **DTO:** Transfers structured data between application layers and the views.
- **Mapper:** Converts form data into application objects.
- **Exception:** Provides centralized exception handling.

## Project Structure

```text
projet-gestion-employes/
│
├── pom.xml
├── README.md
│
└── src/
    ├── main/
    │   ├── java/com/noura/gestion_employes/
    │   │   │
    │   │   ├── GestionEmployesApplication.java
    │   │   │
    │   │   ├── config/
    │   │   │   ├── SecurityConfig.java
    │   │   │   └── DataInitializer.java
    │   │   │
    │   │   ├── controller/
    │   │   │   ├── LoginController.java
    │   │   │   ├── DashboardController.java
    │   │   │   └── EmployeController.java
    │   │   │
    │   │   ├── service/
    │   │   │   ├── EmployeService.java
    │   │   │   ├── EnfantService.java
    │   │   │   ├── ExperienceService.java
    │   │   │   ├── StatistiqueService.java
    │   │   │   └── CustomUserDetailsService.java
    │   │   │
    │   │   ├── repository/
    │   │   │   ├── EmployeRepository.java
    │   │   │   ├── EnfantRepository.java
    │   │   │   ├── ExperienceRepository.java
    │   │   │   └── UtilisateurRepository.java
    │   │   │
    │   │   ├── model/
    │   │   │   ├── Employe.java
    │   │   │   ├── Enfant.java
    │   │   │   ├── Experience.java
    │   │   │   ├── Utilisateur.java
    │   │   │   └── StatutEmploye.java
    │   │   │
    │   │   ├── dto/
    │   │   │   └── SerieDonnees.java
    │   │   │
    │   │   ├── mapper/
    │   │   │   └── FormulaireEmployeMapper.java
    │   │   │
    │   │   └── exception/
    │   │       ├── RessourceIntrouvableException.java
    │   │       └── GlobalExceptionHandler.java
    │   │
    │   └── resources/
    │       ├── application.properties
    │       ├── templates/
    │       └── static/
    │
    └── test/
        └── java/com/noura/gestion_employes/
```

## Database Design

The application uses a Microsoft SQL Server database named **`Stage`**.

### Main Database Tables

| Table | Entity | Primary Key | Description |
|---|---|---|---|
| `EMPLOYER_UNITE` | Employe | MATEMP | Employee personal and professional information |
| `ENFANT_UNITE` | Enfant | MATEMP + NOMENF | Employee's children |
| `EXPERIENCE_UNITE` | Experience | ID_EXP | Previous professional experiences |
| `UTILISATEUR` | Utilisateur | id | Application user accounts and roles |

The `ENFANT_UNITE` and `EXPERIENCE_UNITE` tables are associated with employees through the `MATEMP` column.

### Employee Record Status

Employee records can have different statuses:

- `NOUVEAU`
- `EN_COURS`
- `EN_ATTENTE`
- `VALIDE`
- `REJETE`

## Installation and Configuration

### Prerequisites

Make sure the following tools are installed:

- JDK 17 or later.
- Maven 3.8 or later.
- Microsoft SQL Server.
- An IDE such as IntelliJ IDEA, Eclipse, or NetBeans.

### 1. Clone the Repository

```bash
git clone https://github.com/USERNAME/REPOSITORY.git
cd REPOSITORY
```

Replace `USERNAME` and `REPOSITORY` with your GitHub repository information.

### 2. Create the Database

Create a SQL Server database named:

```sql
CREATE DATABASE Stage;
```

### 3. Configure Database Connection

Open:

```text
src/main/resources/application.properties
```

Configure the database connection using your SQL Server credentials:

```properties
DB_URL=jdbc:sqlserver://localhost:1433;databaseName=Stage;encrypt=true;trustServerCertificate=true
DB_USERNAME=sa
DB_PASSWORD=your_password
```

Alternatively, configure these values through environment variables.

### 4. Run the Application

From the project directory, execute:

```bash
mvn spring-boot:run
```

Once the application starts, open your browser and navigate to:

http://localhost:8080/

### 5. Default Administrator Account

During the first startup, the application automatically creates an administrator account if no users exist in the database.

| Field | Default Value |
|---|---|
| Username | `admin` |
| Password | `admin123` |

The credentials can be modified in `application.properties`:

```properties
app.admin.username=admin
app.admin.password=admin123
```

**Security Note:** Change the default administrator password before deploying the application in a production environment.

## Main Application Routes

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/login` | Login page |
| GET | `/` | Main menu |
| GET | `/menu` | Main navigation |
| GET | `/tableau-de-bord` | Statistical dashboard |
| GET | `/employes-en-attente` | Pending employee list |
| GET / POST | `/employes-en-attente/ajouter` | Register a new employee |
| GET / POST | `/employes-en-attente/{matEmp}` | View or update an employee |
| POST | `/employes-en-attente/{matEmp}/valider` | Validate an employee record |
| POST | `/employes-en-attente/{matEmp}/supprimer` | Delete an employee record |
| POST | `/logout` | Log out |

## Testing

The project uses JUnit 5 for unit testing.

To execute the test suite, run:

```bash
mvn test
```

## Future Improvements

Potential extensions include:

- Advanced employee search and filtering.
- Exporting employee records and statistics.
- Improved role-based permissions.
- Additional HR reporting features.
- Enhanced dashboard visualizations.

---

**Developed with Java, Spring Boot, Thymeleaf, and Microsoft SQL Server.**

