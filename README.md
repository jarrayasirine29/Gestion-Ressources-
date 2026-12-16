# Gestion-Ressources-

A web application for managing human resources, allowing HR teams to manage employee information, track employee records, and simplify administrative tasks.

src/main/

├── java/com/maintenance/

│   ├── controller/   Contrôleurs web (Login, Dashboard, Employe)

│   ├── model/        Entités JPA (Employe, Enfant, Experience, Utilisateur, PredictionIA, StatutEmploye)

│   ├── repository/   Interfaces Spring Data JPA (5 repositories)

│   ├── service/      Logique métier

│   ├── dto/          Objets de transfert

│   └── mapper/       Conversion formulaire ↔ entité

└── resources/

&#x20;   ├── templates/    Vues Thymeleaf (login, menu, employé, tableau de bord)

&#x20;   ├── static/       css/style.css, js/app.js

&#x20;   └── application.properties.example

