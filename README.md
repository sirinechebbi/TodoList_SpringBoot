# 📝 Todo API — Spring Boot + PostgreSQL

API REST simple pour gérer des tâches, construite avec Spring Boot 3 et PostgreSQL.

---

## 🛠️ Technologies

| Technologie | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring Data JPA | inclus |
| PostgreSQL | 15+ |
| Lombok | inclus |
| Maven | 3.8+ |

---

## 🚀 Démarrage rapide

### 1. Créer la base de données PostgreSQL

```sql
CREATE DATABASE todo_db;
```

### 2. Configurer `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/todo_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### 3. Lancer l'application

```bash
./mvnw spring-boot:run
```

L'API sera disponible sur : `http://localhost:8080`

---

## 📁 Structure du projet

```
src/
└── main/
    └── java/com/example/todo/
        ├── TodoApiApplication.java     ← Point d'entrée
        ├── controller/
        │   └── TodoController.java     ← Endpoints REST
        ├── service/
        │   └── TodoService.java        ← Logique métier
        ├── repository/
        │   └── TodoRepository.java     ← Accès base de données
        ├── model/
        │   └── Todo.java               ← Entité JPA
        ├── dto/
        │   ├── TodoRequest.java        ← Données d'entrée
        │   └── TodoResponse.java       ← Données de sortie
        └── exception/
            ├── TodoNotFoundException.java
            └── GlobalExceptionHandler.java
```

---

## 🌐 Endpoints API

### Récupérer toutes les tâches
```
GET /api/todos
```

### Récupérer une tâche
```
GET /api/todos/{id}
```

### Filtrer par statut
```
GET /api/todos/statut?termine=false
GET /api/todos/statut?termine=true
```

### Filtrer par priorité
```
GET /api/todos/priorite?niveau=HAUTE
GET /api/todos/priorite?niveau=NORMALE
GET /api/todos/priorite?niveau=BASSE
```

### Créer une tâche
```
POST /api/todos
Content-Type: application/json

{
  "titre": "Apprendre Spring Boot",
  "description": "Suivre le tutoriel officiel",
  "priorite": "HAUTE",
  "termine": false
}
```

### Mettre à jour une tâche
```
PUT /api/todos/{id}
Content-Type: application/json

{
  "titre": "Apprendre Spring Boot",
  "description": "Tutoriel terminé !",
  "priorite": "HAUTE",
  "termine": true
}
```

### Marquer comme terminée
```
PATCH /api/todos/{id}/terminer
```

### Supprimer une tâche
```
DELETE /api/todos/{id}
```

---

## 📦 Exemple de réponse JSON

```json
{
  "id": 1,
  "titre": "Apprendre Spring Boot",
  "description": "Suivre le tutoriel officiel",
  "termine": false,
  "priorite": "HAUTE",
  "creeLe": "2024-01-15T10:30:00",
  "modifieLe": "2024-01-15T10:30:00"
}
```

---

## ❌ Gestion des erreurs

**404 - Tâche introuvable :**
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "erreur": "Tâche introuvable avec l'id : 99"
}
```

**400 - Validation échouée :**
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "erreurs": {
    "titre": "Le titre est obligatoire"
  }
}
```

---

## 🧪 Tester avec curl

```bash
# Créer une tâche
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"titre":"Ma première tâche","priorite":"HAUTE"}'

# Lister toutes les tâches
curl http://localhost:8080/api/todos

# Marquer comme terminée
curl -X PATCH http://localhost:8080/api/todos/1/terminer

# Supprimer
curl -X DELETE http://localhost:8080/api/todos/1
```
