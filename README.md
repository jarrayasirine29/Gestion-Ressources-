# Gestion des employés

A web-based Human Resources Management System developed with **Java, Spring Boot, Thymeleaf, SQL Server, and Python**.

The application allows HR administrators to manage employee records, track professional experiences, validate applications, and monitor HR statistics. It also integrates a machine learning module for employee rejection prediction.

## Features

- **Authentication:** Secure login using Spring Security and BCrypt password encryption.
- **Employee Management:** Add, view, update, validate, and delete employee records.
- **Employee Information:** Manage personal details, contact information, children, and professional experiences.
- **Search & Filtering:** Search employees by name and filter records by department, qualification, hiring date, and status.
- **Dashboard:** Visualize employee statistics using Chart.js.
- **AI Prediction:** Predict potential employee application rejection using a Python machine learning model.

## Technologies

- **Backend:** Java 17, Spring Boot 3.3, Spring MVC, Spring Data JPA, Hibernate.
- **Frontend:** Thymeleaf, HTML, CSS, JavaScript, Chart.js.
- **Database:** Microsoft SQL Server.
- **Artificial Intelligence:** Python, Machine Learning, Scikit-learn.
- **Tools:** Maven, JUnit 5.

## Project Structure

```text
projet-gestion-employes/
│
├── src/
│   └── main/
│       ├── java/com/maintenance/
│       │   ├── controller/
│       │   ├── model/
│       │   └── repository/
│       │
│       └── resources/
│           ├── static/
│           │   ├── css/
│           │   └── js/
│           ├── templates/
│           └── application.properties.example
│
├── ia/
│   ├── donnees/
│   ├── modele/
│   ├── api.py
│   ├── entrainer.py
│   ├── comparer_modeles.py
│   ├── features.py
│   ├── explication.py
│   ├── generer_donnees.py
│   └── requirements.txt
│
├── sql/
│   ├── 01_ajout_ia.sql
│   ├── 02_donnees_synthetiques.sql
│   └── 03_supprimer_donnees_synthetiques.sql
│
├── .gitignore
├── README.md
└── pom.xml
```

## Architecture

The project is organized into three main components:

- **Spring Boot:** Handles application logic, employee management, authentication, and communication with the database.
- **Thymeleaf:** Provides the web interface and displays application data.
- **Python AI Module:** Handles data preparation, model training, evaluation, and rejection predictions through an API.

SQL scripts are provided to configure the database and manage synthetic data.

## Database

The application uses a Microsoft SQL Server database named `Stage`.

Main tables:

| Table | Description |
|---|---|
| `EMPLOYER_UNITE` | Employee information |
| `ENFANT_UNITE` | Employee's children |
| `EXPERIENCE_UNITE` | Professional experiences |
| `UTILISATEUR` | Application accounts |
| AI prediction table | Stores AI prediction records |

## Installation and Execution

### Prerequisites

- JDK 17 or later
- Maven 3.8+
- Microsoft SQL Server
- Python 3.10 or later

### 1. Clone the repository

```bash
git clone https://github.com/USERNAME/REPOSITORY.git
cd REPOSITORY
```

### 2. Configure the database

Create the `Stage` database in SQL Server and configure the connection in `src/main/resources/application.properties`.

Use `application.properties.example` as a reference.

### 3. Run the Spring Boot application

```bash
mvn spring-boot:run
```

Open your browser at:

http://localhost:8080/

### 4. Set up the AI module

```bash
cd ia
pip install -r requirements.txt
```

Use the provided scripts to generate data, train the model, and launch the AI API.

### 5. Run tests

From the project root:

```bash
mvn test
```

## AI Module

The AI component provides an employee rejection prediction system.

Its main operations include:

- Data preparation and feature engineering.
- Machine learning model training.
- Model comparison and evaluation.
- Prediction API integration.
- Model explanation and reporting.

The trained model and its evaluation results are stored in the `ia/modele/` directory.

---

**Developed with Java, Spring Boot, Thymeleaf, SQL Server, and Python.**

