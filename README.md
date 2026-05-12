# Gestion des Stocks et Livraison 📦

Un système de gestion des stocks complet avec interface web moderne, construit avec **Spring Boot**, **Angular**, et **MySQL**.

## 📋 Table des Matières

- [Vue d'ensemble](#vue-densemble)
- [Architecture](#architecture)
- [Prérequis](#prérequis)
- [Installation](#installation)
- [Configuration](#configuration)
- [Démarrage](#démarrage)
- [Structure du Projet](#structure-du-projet)
- [Fonctionnalités](#fonctionnalités)
- [API Documentation](#api-documentation)
- [Dépannage](#dépannage)

## 🎯 Vue d'ensemble

**Gestion des Stocks et Livraison** est une application web complète pour gérer :
- 📦 **Produits** - Catalogue de produits avec catégories et tarification
- 🏭 **Entrepôts** - Gestion des emplacements de stockage
- 📊 **Stocks** - Suivi des quantités en temps réel
- 🚚 **Mouvements** - Enregistrement des entrées et sorties
- ⚠️ **Alertes** - Notifications pour stocks bas

## 🏗️ Architecture

### Frontend (Angular 21)
- **TypeScript** avec composants standalone
- **Tailwind CSS** pour les styles
- **RxJS** pour la gestion asynchrone
- **Change Detection** optimisée (OnPush strategy)

### Backend (Spring Boot 3.2)
- **REST API** complète
- **Spring Data JPA** pour la persistance
- **Spring Security** pour l'authentification
- **MySQL 8** comme base de données
- **Swagger/OpenAPI** pour la documentation API

### Base de Données
- MySQL 8.0+
- Auto-création des schémas avec Hibernate
- Migrations automatiques

## ⚙️ Prérequis

Avant de commencer, assurez-vous d'avoir installé :

- **Node.js** 18+ ([nodejs.org](https://nodejs.org))
- **Java 17+** ([oracle.com](https://www.oracle.com/java/))
- **Maven 3.6+** ([maven.apache.org](https://maven.apache.org))
- **MySQL 8.0+** ([mysql.com](https://www.mysql.com))
- **npm** 9+ (inclus avec Node.js)

## 📦 Installation

### 1. Cloner le Projet

```bash
git clone <repository-url>
cd gestionstocks-livraison
```

### 2. Installer les Dépendances Frontend

```bash
cd gestionstocks-frontend
npm install
```

### 3. Installer les Dépendances Backend

```bash
cd ../gestionstocks-backend
mvn clean install
```

### 4. Configurer MySQL

Assurez-vous que MySQL est en cours d'exécution :

```bash
# Windows
mysql -u root -p

# Linux/Mac
sudo mysql -u root -p
```

**L'application créera automatiquement la base de données `gestionstocks`**

## ⚙️ Configuration

### Backend Configuration

Modifiez `gestionstocks-backend/src/main/resources/application.properties` :

```properties
# Database
spring.datasource.url=jdbc:mysql://127.0.0.1:3306/gestionstocks?createDatabaseIfNotExist=true&serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=

# Server
server.port=8081

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.open-in-view=false
```

### Frontend Configuration

Le proxy frontend est configuré dans `gestionstocks-frontend/proxy.conf.json` :

```json
{
  "/api": {
    "target": "http://localhost:8081",
    "secure": false,
    "changeOrigin": true
  }
}
```

## 🚀 Démarrage

### Option 1 : Scripts PowerShell (Windows)

Depuis la racine du projet :

```powershell
# Démarrer le frontend
.\start-frontend.ps1

# Dans un nouveau terminal, démarrer le backend
.\start-backend.ps1
```

### Option 2 : Commandes Manuelles

#### Terminal 1 - Backend

```bash
cd gestionstocks-backend
mvn spring-boot:run
```

**Sortie attendue :**
```
Started Application in X seconds (JVM running for X seconds)
Tomcat started on port(s): 8081 (http)
```

#### Terminal 2 - Frontend

```bash
cd gestionstocks-frontend
npm start
```

**Sortie attendue :**
```
✔ Open browser to http://localhost:4200/
```

### Vérifier les Connections

- **Frontend** : http://localhost:4200 ✅
- **Backend API** : http://localhost:8081/api/produits ✅
- **Swagger API Docs** : http://localhost:8081/swagger-ui.html ✅

## 📁 Structure du Projet

```
gestionstocks-livraison/
├── gestionstocks-frontend/          # Application Angular
│   ├── src/
│   │   ├── app/
│   │   │   ├── components/         # Composants UI
│   │   │   │   ├── dashboard/
│   │   │   │   ├── produits/
│   │   │   │   ├── entrepots/
│   │   │   │   ├── stocks/
│   │   │   │   ├── mouvements/
│   │   │   │   └── alertes/
│   │   │   ├── services/           # Services API
│   │   │   ├── models/             # Modèles TypeScript
│   │   │   └── app.routes.ts       # Routes
│   │   └── assets/
│   ├── angular.json
│   ├── package.json
│   ├── proxy.conf.json
│   └── tailwind.config.js
│
├── gestionstocks-backend/           # Application Spring Boot
│   ├── src/main/
│   │   ├── java/com/gestionstocks/
│   │   │   ├── app/
│   │   │   │   ├── controller/     # REST Endpoints
│   │   │   │   ├── service/        # Logique métier
│   │   │   │   ├── entity/         # Modèles JPA
│   │   │   │   ├── repository/     # Accès données
│   │   │   │   └── security/       # Configuration sécurité
│   │   │   └── Application.java
│   │   └── resources/
│   │       └── application.properties
│   └── pom.xml
│
├── .gitignore
├── README.md
├── start-frontend.ps1              # Script démarrage frontend
└── start-backend.ps1               # Script démarrage backend
```

## ✨ Fonctionnalités

### 📊 Dashboard
- Statistiques en temps réel
- Total produits, entrepôts, stocks bas, alertes
- Navigation rapide vers les sections

### 📦 Produits
- Créer/Modifier/Supprimer produits
- Catégorisation
- Gestion des fournisseurs
- Seuils d'alerte

### 🏭 Entrepôts
- Gestion des emplacements
- Capacité de stockage
- Adressage

### 📊 Stocks
- Suivi quantités par produit/entrepôt
- Seuils d'alerte
- Indicateurs visuels (Normal/Critique)

### 🚚 Mouvements
- Enregistrement entrées/sorties
- Historique complet
- Validation automatique

### ⚠️ Alertes
- Détection stocks bas
- Liste des alertes non résolues
- Marquage résolu

## 📚 API Documentation

Une fois le backend démarré, consultez :

**Swagger UI** : http://localhost:8081/swagger-ui.html

### Endpoints Principaux

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/api/produits` | Liste tous les produits |
| POST | `/api/produits` | Créer un produit |
| PUT | `/api/produits/{id}` | Modifier un produit |
| DELETE | `/api/produits/{id}` | Supprimer un produit |
| GET | `/api/stocks` | Liste tous les stocks |
| GET | `/api/stocks/alertes` | Stocks en dessous du seuil |
| POST | `/api/mouvements` | Enregistrer un mouvement |
| GET | `/api/alertes/non-resolues` | Alertes actives |

## 🔧 Dépannage

### ❌ Erreur : "Connection refused" sur le backend

**Solution :**
```bash
# Vérifier que MySQL est en cours d'exécution
mysql -u root -p

# Vérifier le port 8081
netstat -ano | findstr :8081

# Redémarrer le backend
cd gestionstocks-backend
mvn clean spring-boot:run
```

### ❌ Erreur : "Les produits ne s'affichent pas"

**Solution :**
```bash
# Effacer le cache Angular
cd gestionstocks-frontend
npm cache clean --force

# Redémarrer le serveur
npm start
```

### ❌ Erreur : "Impossible de compiler"

**Solution :**
```bash
# Frontend
cd gestionstocks-frontend
rm -rf node_modules package-lock.json
npm install

# Backend
cd gestionstocks-backend
mvn clean install
```

### ❌ MySQL: "Access Denied"

**Solution :**
```bash
# Modifier application.properties avec les bons identifiants
spring.datasource.username=root
spring.datasource.password=votre_mot_de_passe
```

## 🛠️ Développement

### Ajouter une Nouvelle Feature

1. **Créer le modèle** : `gestionstocks-frontend/src/app/models/`
2. **Créer le service** : `gestionstocks-frontend/src/app/services/`
3. **Créer le composant** : `gestionstocks-frontend/src/app/components/`
4. **Ajouter la route** : `app.routes.ts`
5. **Backend Entity** : `gestionstocks-backend/src/main/java/.../entity/`
6. **Backend Service** : `gestionstocks-backend/src/main/java/.../service/`
7. **Backend Controller** : `gestionstocks-backend/src/main/java/.../controller/`

### Conventions de Code

- **Frontend** : camelCase pour les variables, PascalCase pour les classes
- **Backend** : camelCase pour les variables, PascalCase pour les entités
- **Noms de composants** : kebab-case pour les fichiers, PascalCase pour les classes
- **Services** : suffixe `.service.ts` pour le frontend

## 📞 Support & Documentation

- **Frontend Docs** : [Angular.io](https://angular.io)
- **Backend Docs** : [Spring Boot](https://spring.io/projects/spring-boot)
- **Database** : [MySQL Documentation](https://dev.mysql.com/doc/)

## 📝 Changelog

### Version 1.0.0 (2026-05-12)
- ✅ Gestion complète des produits
- ✅ Gestion des entrepôts
- ✅ Suivi des stocks
- ✅ Mouvements d'inventory
- ✅ Système d'alertes
- ✅ Change Detection optimisée
- ✅ Proxy API configuré

## 📄 License

Ce projet est propriétaire.

---

**Dernière mise à jour** : 2026-05-12
**Version** : 1.0.0
**Statut** : ✅ Production Ready
