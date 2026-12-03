
# TP Spring – Spring Shop JPA

## Présentation du projet

Projet réalisé dans le cadre de la formation Concepteur Développeur d'Applications (CDA).

L'objectif de ce TP est de découvrir Spring Boot, Spring Data JPA et la gestion des données persistantes dans une base de données relationnelle.

Le projet comprend deux parties :

- La mise en pratique des notions du cours et les exercices complémentaires.
- La réalisation d'une application console d'administration d'une boutique.

## Technologies utilisées

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MariaDB
- Maven
- IntelliJ IDEA
- Git et GitHub
- phpMyAdmin

## 1. Cours et exercices complémentaires

Les différentes étapes du cours et les exercices ont permis d'aborder les notions suivantes :

- Création et configuration d'un projet Spring Boot.
- Connexion à une base de données MariaDB.
- Création des entités JPA.
- Injection de dépendances.
- Utilisation de JpaRepository.
- Opérations CRUD.
- Création de méthodes de recherche dérivées.
- Création de requêtes personnalisées en HQL.
- Gestion des relations entre entités avec @ManyToOne et @OneToMany.
- Utilisation d'Optional.
- Tri des résultats.

### Exercices réalisés

| Exercice | Description |
| --- | --- |
| 1.1 | Mise en pratique des huit étapes du cours |
| 1.2 | Recherche d'articles par identifiant, par nom partiel et affichage de tous les articles |
| 1.3 | Recherche d'articles par nom et marque |
| 1.4 | Suppression d'un article par identifiant |
| 1.5 | Modification d'un article par identifiant |
| 1.6 | Tri des catégories par ordre croissant et décroissant |
| 1.7 | Recherche d'articles dans un intervalle de prix |

Les essais réalisés pendant le cours et les exercices sont regroupés dans la classe `ShopTest.java`.

## 2. TP Shop – Application console

L'application permet d'administrer les articles et les catégories d'une boutique à partir d'un menu interactif.

### Fonctionnalités

#### Gestion des articles

- Affichage de tous les articles sans pagination.
- Affichage des articles avec pagination.
- Ajout d'un article.
- Recherche et affichage d'un article par identifiant.
- Suppression d'un article après confirmation.
- Modification d'un article après confirmation.

#### Gestion des catégories

- Ajout d'une catégorie.
- Recherche et affichage d'une catégorie par identifiant.
- Suppression d'une catégorie après confirmation.
- Modification d'une catégorie après confirmation.
- Affichage des articles associés à une catégorie.

#### Pagination

- Affichage de cinq articles par page par défaut.
- Navigation vers la page suivante ou précédente.
- Modification du nombre d'articles par page.
- Retour au menu principal.

#### Règle métier

Une catégorie ne peut pas être supprimée tant qu'elle contient des articles.

## 3. Architecture du projet

Le projet repose sur une architecture multicouche permettant de séparer les responsabilités.

```text
fr.fms.spring_shop_jpa
│
├── application
│   ├── ShopConsole.java
│   └── ShopTest.java
│
├── business
│   └── ShopService.java
│
├── dao
│   ├── ArticleRepository.java
│   └── CategoryRepository.java
│
├── entities
│   ├── Article.java
│   └── Category.java
│
└── SpringShopJpaApplication.java
```

### Responsabilités des couches

| Couche | Responsabilité |
| --- | --- |
| application | Interaction avec l'utilisateur, saisies, affichage et essais du cours |
| business | Traitements et règles métier |
| dao | Accès aux données avec Spring Data JPA |
| entities | Représentation des données persistantes |

L'injection des dépendances est réalisée par les constructeurs.

## 4. Modèle de données

Le projet comporte deux entités : Article et Category.

La relation entre les deux entités est bidirectionnelle :

- `@ManyToOne` dans Article.
- `@OneToMany(mappedBy = "category")` dans Category.

L'entité Article est propriétaire de la relation.

## 5. Installation et configuration

### Prérequis

- JDK 17
- Serveur MariaDB
- IntelliJ IDEA ou un autre environnement de développement Java

Le projet utilise Maven Wrapper. Une installation indépendante de Maven n'est donc pas nécessaire.

### Base de données

Créer une base de données MariaDB nommée `shop` et un utilisateur disposant des droits nécessaires.

Configurer la connexion dans le fichier :

`src/main/resources/application.properties`

Le mot de passe de la base de données est transmis par la variable d'environnement `DB_PASSWORD` afin de ne pas enregistrer d'information sensible dans le dépôt Git.

### Lancement de l'application

#### Depuis IntelliJ IDEA

Configurer la variable d'environnement `DB_PASSWORD` dans la configuration
de lancement, puis exécuter la classe `SpringShopJpaApplication.java`.

#### Depuis PowerShell

Se placer à la racine du projet.

Configurer la variable d'environnement avec le mot de passe de l'utilisateur MariaDB :

```powershell
$env:DB_PASSWORD = 'mot_de_passe_choisi'
```

Lancer l'application à l'aide de Maven Wrapper :

```powershell
.\mvnw.cmd spring-boot:run
```

La variable d'environnement est valable uniquement pour la session PowerShell actuelle.

## 6. Exécution des essais du cours

Les essais du cours et des exercices complémentaires sont conservés dans la méthode `runTests()` de la classe `ShopTest`.

Par défaut, seule l'application console est exécutée.

Pour lancer les anciens essais, modifier temporairement la méthode `run()` de `SpringShopJpaApplication` :

```java
shopTest.runTests();
// shopConsole.start();
```

Attention : certains essais comportent des opérations d'insertion, de modification et de suppression dans la base de données.
