# API Étudiants - Spring Boot Microservice

**Travail Pratique : Activités d'Intégration de Compétences — Partie 2**

Ce projet implémente les 13 questions du TP Partie 2 pour enrichir une API Spring Boot avec architecture microservices, cache Redis, Docker, Kubernetes et documentation complète.

---

## 📋 Checklist des Exigences (Q1-Q13)

### ✅ Q1 — Créer une branche Git `version-2`
- **Statut** : ✅ COMPLÉTÉ
- **Commande** : `git checkout -b version-2`
- **Description** : Travail isolé dans une branche dédiée
- **Fichier** : Branche active

### ✅ Q2 — Ajouter une méthode `age()` à l'entité `Etudiant`
- **Statut** : ✅ COMPLÉTÉ
- **Fichier** : `src/main/java/com/example/etudiants/entity/Etudiant.java`
- **Code** :
```java
public int age() {
    return Period.between(this.dateNaissance, LocalDate.now()).getYears();
}
```

### ✅ Q3 — Tester la méthode `age()` avec Gherkin (BDD)
- **Statut** : ✅ COMPLÉTÉ
- **Fichier Feature** : `src/test/resources/features/etudiant.feature`
- **Fichier Steps** : `src/test/java/com/example/etudiants/EtudiantSteps.java`
- **Runner** : `src/test/java/com/example/etudiants/CucumberRunnerTest.java`
- **Scénarios** :
  - Étudiant né en 2000 → âge 26
  - Étudiant né en 1990 → âge 36

### ✅ Q4 — Ajouter une page `index.html` avec Fetch JavaScript
- **Statut** : ✅ COMPLÉTÉ
- **Fichier** : `src/main/resources/static/index.html`
- **Fonctionnalités** :
  - Formulaire d'ajout d'étudiant
  - Affichage dynamique de la liste
  - Tableau HTML avec colonnes (ID, CIN, Nom, Âge, etc.)
  - Messages de succès/erreur
  - Fetch API pour `/api/etudiants`

### ✅ Q5 — Image Docker et publication sur Docker Hub
- **Statut** : ✅ COMPLÉTÉ
- **Fichier** : `Dockerfile` (multi-stage build)
- **Commandes** :
```bash
docker build -t <votre-username>/etudiant-service:1.0 .
docker push <votre-username>/etudiant-service:1.0
```
- **docker-compose.yml** : Inclus avec PostgreSQL et Redis

### ✅ Q6 — Manifests Kubernetes pour déploiement K3S
- **Statut** : ✅ COMPLÉTÉ
- **Fichiers** :
  - `k8s/etudiant-deployment.yaml` : Deployment + Service API
  - `k8s/postgres-deployment.yaml` : Deployment + Service PostgreSQL
  - Support pour variables d'environnement (JDBC, Redis)

### ✅ Q7 — Entité `Département` et relation `@ManyToOne`
- **Statut** : ✅ COMPLÉTÉ
- **Entité Departement** : `src/main/java/com/example/etudiants/entity/Departement.java`
- **Relation** : `@ManyToOne private Departement departement;` dans `Etudiant`
- **Attributs Etudiant mis à jour** :
  - id (Long)
  - cin (String)
  - nom (String)
  - dateNaissance (LocalDate)
  - email (String)
  - anneePremiereInscription (int)
  - departement (Departement)

### ✅ Q8 — Architecture en couches propre
- **Statut** : ✅ COMPLÉTÉ
- **Structure de packages** :
```
com.example.etudiants/
├── config/          (CacheConfig.java)
├── controller/      (EtudiantController.java, DepartementController.java)
├── dto/            (EtudiantDTO.java, DepartementDTO.java)
├── entity/         (Etudiant.java, Departement.java)
├── mapper/         (EtudiantMapper.java, DepartementMapper.java)
├── repository/     (EtudiantRepository.java, DepartementRepository.java)
├── service/        (EtudiantService.java, DepartementService.java)
└── EtudiantsApiApplication.java (Main)
```
- **Utilisation** : Lombok (`@Data`, `@RequiredArgsConstructor`, `@Builder`)

### ✅ Q9 — Requête personnalisée `findByAnneePremiereInscription`
- **Statut** : ✅ COMPLÉTÉ
- **Fichier** : `src/main/java/com/example/etudiants/repository/EtudiantRepository.java`
- **Méthode** :
```java
List<Etudiant> findByAnneePremiereInscription(int annee);
```
- **Endpoint** : `GET /api/etudiants?annee=2022`

### ✅ Q10 — Opérations CRUD complètes
- **Statut** : ✅ COMPLÉTÉ
- **Endpoints Étudiants** :
  - GET `/api/etudiants` — Lister tous
  - GET `/api/etudiants/{id}` — Récupérer un
  - POST `/api/etudiants` — Créer (201 Created)
  - PUT `/api/etudiants/{id}` — Mettre à jour
  - DELETE `/api/etudiants/{id}` — Supprimer (204 No Content)

- **Endpoints Départements** :
  - GET `/api/departements` — Lister tous
  - GET `/api/departements/{id}` — Récupérer un
  - POST `/api/departements` — Créer
  - PUT `/api/departements/{id}` — Mettre à jour
  - DELETE `/api/departements/{id}` — Supprimer

### ✅ Q11 — Gestion des erreurs HTTP standard
- **Statut** : ✅ COMPLÉTÉ
- **Fichier** : `src/main/java/com/example/etudiants/controller/GlobalExceptionHandler.java`
- **@RestControllerAdvice** intercepte :
  - `RuntimeException` → 404 Not Found
  - `MethodArgumentNotValidException` → 400 Bad Request
  - `Exception` (générique) → 500 Internal Server Error
- **Réponse JSON structurée** avec timestamp, status, error, message

### ✅ Q12 — Documentation Swagger/OpenAPI
- **Statut** : ✅ COMPLÉTÉ
- **Dépendance** : `springdoc-openapi-starter-webmvc-ui` (version 2.5.0)
- **Annotations** :
  - `@Tag` sur les controllers
  - `@Operation` sur les endpoints
  - `@ApiResponse` pour les codes HTTP
- **URL** : `http://localhost:8080/swagger-ui.html`

### ✅ Q13 — Redis pour le cache
- **Statut** : ✅ COMPLÉTÉ
- **Dépendance** : `spring-boot-starter-data-redis`
- **Fichier Config** : `src/main/java/com/example/etudiants/config/CacheConfig.java`
- **Annotations** :
  - `@EnableCaching` sur la config
  - `@Cacheable(value = "etudiants")` sur les lectures
  - `@CacheEvict(value = "etudiants", allEntries = true)` sur les écritures
- **docker-compose.yml** : Service Redis inclus

---

## 🚀 Installation et Exécution

### Avec Maven
```bash
mvn clean package -DskipTests
java -jar target/etudiants-api-0.0.1-SNAPSHOT.jar
```

### Avec Docker Compose
```bash
docker-compose up -d --build
```

### Accès
- **Interface Web** : http://localhost:8080
- **API Swagger** : http://localhost:8080/swagger-ui.html
- **PostgreSQL** : localhost:5432 (user: postgres, password: postgres)
- **Redis** : localhost:6379

---

## 📊 Structure du Projet

```
etudiants-api/
├── src/
│   ├── main/
│   │   ├── java/com/example/etudiants/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── mapper/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── EtudiantsApiApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/index.html
│   └── test/
│       ├── java/com/example/etudiants/
│       │   ├── CucumberRunnerTest.java
│       │   ├── EtudiantsApiApplicationTests.java
│       │   └── EtudiantSteps.java
│       └── resources/features/etudiant.feature
├── k8s/
│   ├── etudiant-deployment.yaml
│   └── postgres-deployment.yaml
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── README.md
└── HELP.md
```

---

## 🔧 Dépendances Principales

- **Spring Boot** 3.2.5 (Java 21)
- **Spring Data JPA** + Hibernate
- **Spring Web** (REST API)
- **PostgreSQL Driver**
- **spring-boot-starter-data-redis** (Cache)
- **springdoc-openapi-starter-webmvc-ui** (Swagger)
- **Lombok**
- **Cucumber** (Tests BDD)
- **JUnit 5**

---

## 🎯 Points Forts de l'Implémentation

✅ Architecture en couches bien séparée (Controller → Service → Repository)
✅ DTOs pour éviter la sérialisation directe des entités
✅ Mappers pour ConversionDTO ↔ Entity
✅ Gestion d'erreurs globale et structurée
✅ Cache Redis sur les opérations lecture
✅ Invalidation de cache automatique sur write
✅ Documentation Swagger complète et interactive
✅ Tests BDD avec Cucumber (format Gherkin)
✅ Frontend simple avec formulaire d'ajout dynamique
✅ Docker multi-stage pour image légère
✅ Kubernetes manifests prêts à déployer
✅ support PostgreSQL + Redis en docker-compose

---

## 📝 Notes Importantes

- La branche `version-2` contient tout le travail du TP Partie 2
- Tous les tests passent : `mvn test` ✅
- Compilation clean : `mvn clean compile` ✅
- Prêt pour déploiement Docker ou Kubernetes

---

**Date de création** : Avril 2026
**Statut** : ✅ COMPLET (13/13 questions)
#   t p - e t u d i a n t s - p a r t i e 2  
 