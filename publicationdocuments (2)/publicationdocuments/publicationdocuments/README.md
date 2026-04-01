# 📚 Publication de Documents de Recherche

Une application web de gestion et publication de documents de recherche, développée avec **Spring Boot**, **Thymeleaf** et **MySQL**.

---

## ✨ Fonctionnalités

- 📄 **Gestion des Documents** — Créer, lire, modifier et supprimer des documents de recherche
- 👤 **Gestion des Auteurs** — Associer des auteurs à chaque document
- 🗂️ **Gestion des Catégories** — Organiser les documents par thèmes/catégories
- 🔍 **Recherche avancée** — Filtrer les documents par mot-clé, titre, auteur ou thème
- 📁 **Upload de fichiers** — Téléverser des fichiers PDF associés aux documents
- 📅 **Date de publication automatique** — Horodatage automatique à la création

---

## 🛠️ Technologies utilisées

| Technologie | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.3.5 |
| Spring Data JPA | — |
| Spring MVC | — |
| Thymeleaf | — |
| MySQL | 8.x |
| Lombok | — |
| Maven | — |

---

## 📁 Structure du projet

```
src/
└── main/
    ├── java/com/example/publicationdocuments/
    │   ├── controller/
    │   │   ├── DocumentController.java
    │   │   ├── AuteurController.java
    │   │   └── CategorieController.java
    │   ├── model/
    │   │   ├── Document.java
    │   │   ├── Auteur.java
    │   │   └── Categorie.java
    │   ├── repository/
    │   │   ├── DocumentRepository.java
    │   │   ├── AuteurRepository.java
    │   │   └── CategorieRepository.java
    │   ├── service/
    │   │   ├── DocumentService.java
    │   │   ├── AuteurService.java
    │   │   └── CategorieService.java
    │   └── PublicationdocumentsApplication.java
    └── resources/
        ├── templates/
        │   ├── documents/   (list, new, edit)
        │   ├── auteurs/     (list, new, edit)
        │   └── categorie/   (list, new)
        └── application.properties
```

---

## ⚙️ Configuration

### Prérequis

- Java 17+
- Maven 3.6+
- MySQL 8.x

### Base de données

Créez une base de données MySQL :

```sql
CREATE DATABASE db_documents;
```

### Fichier `application.properties`

Modifiez le fichier `src/main/resources/application.properties` selon votre configuration :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/db_documents
spring.datasource.username=root
spring.datasource.password=votre_mot_de_passe

spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

server.port=8000
```

> ⚠️ Ne commitez jamais votre mot de passe MySQL dans le dépôt. Utilisez des variables d'environnement en production.

---

## 🚀 Lancement

### Cloner le projet

```bash
git clone https://github.com/votre-username/publication-documents.git
cd publication-documents
```

### Compiler et lancer

```bash
./mvnw spring-boot:run
```

Ou sous Windows :

```bash
mvnw.cmd spring-boot:run
```

L'application sera disponible sur : **http://localhost:8000**

---

## 🔗 Routes principales

| Méthode | URL | Description |
|---|---|---|
| GET | `/documents` | Liste de tous les documents |
| GET | `/documents/new` | Formulaire d'ajout |
| POST | `/documents` | Sauvegarder un document |
| GET | `/documents/edit/{id}` | Formulaire de modification |
| GET | `/documents/delete/{id}` | Supprimer un document |
| GET | `/documents/search` | Rechercher des documents |
| GET | `/auteurs` | Liste des auteurs |
| GET | `/categories` | Liste des catégories |

---

## 📸 Modèle de données

```
Document
├── id
├── titre
├── contenu
├── resume
├── motCle
├── typeFichier
├── cheminFichier
├── datePublication
├── auteur (ManyToOne → Auteur)
└── categorie (ManyToOne → Categorie)

Auteur
├── id
└── nom / prénom / ...

Categorie
├── id
└── nom / ...
```

---

## 📝 Licence

Ce projet est distribué à des fins éducatives.

---

## 👩‍💻 Auteur

Développé dans le cadre d'un projet académique.
