# 👟 Shoe Store - Application de Vente de Chaussures

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen?logo=springboot)
![Maven](https://img.shields.io/badge/Maven-3.9-red?logo=apachemaven)
![License](https://img.shields.io/badge/License-MIT-blue)

Application web moderne de vente de chaussures développée avec **Spring Boot** et **Thymeleaf**.

## 🚀 Fonctionnalités

### Pour les clients :
- ✅ Catalogue de produits avec filtres par catégorie
- ✅ Recherche de produits
- ✅ Page de détails pour chaque produit
- ✅ Panier d'achat fonctionnel
- ✅ Gestion des quantités
- ✅ Page de paiement (checkout)
- ✅ Interface moderne et responsive

### Pour les administrateurs :
- ✅ Gestion complète des produits (CRUD)
- ✅ Ajout/Modification/Suppression de produits
- ✅ Gestion du stock
- ✅ Interface d'administration intuitive

## 🛠️ Technologies Utilisées

- **Backend** : Spring Boot 3.2.0
- **Frontend** : Thymeleaf, HTML5, CSS3
- **Base de données** : H2 (en mémoire)
- **ORM** : Spring Data JPA
- **Validation** : Bean Validation
- **Build** : Maven
- **Java** : 17

## 📋 Prérequis

- Java 17 ou supérieur
- Maven 3.6 ou supérieur

## 🔧 Installation et Lancement

1. **Cloner ou naviguer vers le projet** :
   ```powershell
   cd "c:\Users\Vostro 15 3000\Downloads\test\shoe-store"
   ```

2. **Compiler le projet** :
   ```powershell
   mvn clean install
   ```

3. **Lancer l'application** :
   ```powershell
   mvn spring-boot:run
   ```

4. **Accéder à l'application** :
   - Application : http://localhost:8080
   - Console H2 : http://localhost:8080/h2-console
     - JDBC URL : `jdbc:h2:mem:shoestore`
     - Username : `sa`
     - Password : (laisser vide)

## 📁 Structure du Projet

```
shoe-store/
├── src/
│   ├── main/
│   │   ├── java/com/shoestore/
│   │   │   ├── model/          # Entités JPA
│   │   │   ├── repository/     # Repositories Spring Data
│   │   │   ├── service/        # Services métier
│   │   │   ├── controller/     # Contrôleurs Spring MVC
│   │   │   ├── DataInitializer.java  # Données de test
│   │   │   └── ShoeStoreApplication.java
│   │   └── resources/
│   │       ├── templates/      # Templates Thymeleaf
│   │       │   ├── admin/      # Pages d'administration
│   │       │   ├── index.html
│   │       │   ├── shoes.html
│   │       │   ├── shoe-detail.html
│   │       │   ├── cart.html
│   │       │   └── checkout.html
│   │       ├── static/
│   │       │   └── css/
│   │       │       └── style.css
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## 🎨 Catégories de Produits

- 👨 **HOMME** : Chaussures pour hommes
- 👩 **FEMME** : Chaussures pour femmes
- 👶 **ENFANT** : Chaussures pour enfants
- ⚽ **SPORT** : Chaussures de sport
- 👟 **CASUAL** : Baskets décontractées
- 👔 **FORMAL** : Chaussures formelles

## 📱 Pages Disponibles

### Client
- `/` - Page d'accueil
- `/shoes` - Catalogue complet
- `/shoes?category=HOMME` - Filtrer par catégorie
- `/shoes?search=Nike` - Rechercher des produits
- `/shoes/{id}` - Détails d'un produit
- `/cart` - Panier d'achat
- `/cart/checkout` - Page de paiement

### Administration
- `/admin/shoes` - Liste des produits (admin)
- `/admin/shoes/new` - Ajouter un nouveau produit
- `/admin/shoes/edit/{id}` - Modifier un produit
- `/admin/shoes/delete/{id}` - Supprimer un produit

## 💾 Base de Données

L'application utilise une base de données H2 en mémoire qui est automatiquement initialisée avec des données de test au démarrage.

### Données de test incluses :
- 15 produits variés (Nike, Adidas, Puma, etc.)
- Différentes catégories et tailles
- Stock variable pour tester les fonctionnalités

## 🎯 Fonctionnalités Principales

### Gestion du Panier
- Ajouter des produits au panier
- Modifier les quantités
- Supprimer des articles
- Calcul automatique du total
- Vider le panier

### Gestion des Produits (Admin)
- Créer un nouveau produit avec validation
- Modifier les informations d'un produit
- Supprimer un produit
- Gérer le stock
- Visualiser tous les produits dans un tableau

### Recherche et Filtres
- Recherche par nom de produit
- Filtrage par catégorie
- Indication du stock disponible
- Badges pour les produits en rupture ou stock limité

## 🎨 Design

L'application dispose d'une interface moderne avec :
- Gradient coloré (violet/bleu)
- Design responsive pour mobile et tablette
- Animations et transitions fluides
- Icônes Font Awesome
- Navigation intuitive
- Formulaires validés

## 🔐 Sécurité

⚠️ **Note** : Cette application est une démonstration. Pour un usage en production, il faudrait ajouter :
- Authentification et autorisation (Spring Security)
- Protection CSRF
- Validation côté serveur renforcée
- Gestion sécurisée des paiements
- Base de données persistante

## 📝 API REST (Future Extension)

Le projet peut être facilement étendu pour inclure une API REST en ajoutant des `@RestController` pour :
- Gestion des produits (GET, POST, PUT, DELETE)
- Gestion du panier
- Gestion des commandes

## 🤝 Contribution

Ce projet est un exemple éducatif. N'hésitez pas à :
- Ajouter l'authentification
- Implémenter un système de commandes
- Ajouter des images réelles pour les produits
- Créer une API REST
- Ajouter des tests unitaires et d'intégration

## 📄 Licence

Ce projet est libre d'utilisation à des fins éducatives.

## 👨‍💻 Auteur

Créé avec ❤️ pour démontrer les capacités de Spring Boot

---

**Bon développement ! 🚀**
