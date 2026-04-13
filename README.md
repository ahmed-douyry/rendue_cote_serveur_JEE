# Projet de Gestion de Produits

Ce projet a été réalisé dans le cadre de ma formation en **Master**. Il s'agit d'une application web de gestion de produits basée sur **Spring Boot**, **Spring Data JPA**, et **Thymeleaf**, avec une sécurisation via **Spring Security**.

## Table des Matières
- [Présentation](#présentation)
- [Technologies Utilisées](#technologies-utilisées)
- [Fonctionnalités](#fonctionnalités)
- [Prérequis](#prérequis)
- [Installation et Configuration](#installation-et-configuration)
- [Captures d'écran](#captures-décran)

## Présentation
L'application permet de gérer un catalogue de produits. Les utilisateurs peuvent visualiser la liste des produits, en ajouter de nouveaux, ou encore les modifier et les supprimer (selon leurs rôles et autorisations). Ce projet met en pratique les concepts avancés de développement web Java/Spring.

## Technologies Utilisées
- **Backend :** Java, Spring Boot, Spring MVC, Spring Data JPA
- **Sécurité :** Spring Security
- **Frontend :** Thymeleaf, HTML5, CSS3, Bootstrap 5
- **Base de données :** Base de données relationnelle configurée via JPA/Hibernate
- **Gestionnaire de dépendances :** Maven

## Fonctionnalités
- Affichage de la liste des produits
- Pagination et recherche de produits
- Ajout de nouveaux produits
- Modification des produits existants
- Suppression de produits
- Authentification et gestion des rôles (Admin / User)

## Prérequis
- [Java Development Kit (JDK) 17+](https://www.oracle.com/java/technologies/javase-downloads.html)
- [Maven](https://maven.apache.org/) installé

## Installation et Configuration
1. **Cloner le dépôt** :
   ```bash
   git clone https://github.com/ahmed-douyry/rendue_cote_serveur_JEE.git
   cd produits
   ```

2. **Configurer la base de données** :
   Assurez-vous que la configuration de la base de données dans le fichier `src/main/resources/application.properties` correspond à votre environnement local.

3. **Compiler et exécuter le projet** :
   ```bash
   ./mvnw spring-boot:run
   ```
   L'application sera accessible à l'adresse suivante : [http://localhost:8080](http://localhost:8080)

## Captures d'écran

### Page d'authentification (Login)
![Page de connexion](screenshoots/img.png)

### Liste des Produits / Dashboard
![Liste des produits](screenshoots/img_1.png)

### Formulaire d'ajout d'un nouveau produit
![Ajout produit](screenshoots/img_2.png)

### Accès Refusé (Non Autorisé)
![Accès refusé](screenshoots/img_3.png)

---
Ce projet est un excellent exemple de l'utilisation de Spring Boot pour créer une application web complète avec une gestion de produits, tout en intégrant des fonctionnalités de sécurité et de gestion des données.