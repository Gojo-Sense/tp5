# TP5 - Application de Gestion de Produits avec Hibernate et Spring

## 📝 Description
Ce projet est une application Java qui démontre l'utilisation de **Hibernate** avec **Spring Framework** pour gérer la persistance des données. L'application implémente un système CRUD (Create, Read, Update, Delete) pour gérer des produits dans une base de données MySQL.

## 🎯 Objectifs du Projet
- Comprendre l'intégration de Hibernate avec Spring
- Maîtriser le pattern DAO (Data Access Object)
- Implémenter les opérations CRUD
- Gérer les transactions avec Spring
- Configurer une base de données MySQL

## 🛠️ Technologies Utilisées
- **Java 17**
- **Spring Framework** (Context, ORM, TX)
- **Hibernate ORM** 5.6.12
- **MySQL** 8.0.29
- **Maven** - Gestion des dépendances
- **JPA** (Java Persistence API)

## 📂 Structure du Projet
```
tp5/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── dao/           # Interfaces DAO
│   │   │   ├── entities/      # Entités JPA
│   │   │   ├── metier/        # Implémentations métier
│   │   │   └── util/          # Configuration Hibernate
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/              # Classes de test
└── pom.xml
```

## ⚙️ Configuration

### Base de Données
Assurez-vous d'avoir MySQL installé et configuré. Les paramètres de connexion sont dans `application.properties`.

### Installation
1. Cloner le projet
2. Configurer les paramètres de connexion MySQL dans `src/main/resources/application.properties`
3. Compiler avec Maven :
   ```bash
   mvn clean install
   ```

## 🚀 Exécution

### Test de la Configuration
Exécuter `TestHibernate.java` pour vérifier que la configuration Hibernate est correcte.

### Test CRUD
Exécuter `Presentation2.java` pour tester la création d'un produit.

## 📚 Fonctionnalités
- ✅ Création de produits
- ✅ Lecture de produits (par ID ou tous)
- ✅ Mise à jour de produits
- ✅ Suppression de produits
- ✅ Gestion automatique des transactions

## 👨‍💻 Auteur
**Mohamed Fatihe**

## 📄 Notes
Ce projet utilise le pattern DAO pour séparer la logique métier de la couche de persistance, ce qui rend le code plus maintenable et testable.
