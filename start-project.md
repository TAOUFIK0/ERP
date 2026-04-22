# Guide de Démarrage - Système ERP

## 🚀 Démarrage Rapide avec Docker

### 1. Prérequis
- Docker et Docker Compose installés
- Port 3000, 8080, et 1521 disponibles

### 2. Lancer tout le système
```bash
# Cloner le projet (si nécessaire)
cd c:\Users\Administrator\Desktop\ERP

# Démarrer tous les services
docker-compose up -d

# Vérifier les logs
docker-compose logs -f
```

### 3. Accéder aux applications
- **Frontend React** : http://localhost:3000
- **Backend API** : http://localhost:8080/api
- **Documentation API** : http://localhost:8080/api/swagger-ui.html
- **Base de données Oracle** : localhost:1521

## 🔧 Démarrage Manuel

### Backend Spring Boot

```bash
# Aller dans le dossier backend
cd backend

# Installer les dépendances
./mvnw clean install

# Démarrer l'application
./mvnw spring-boot:run
```

### Frontend React

```bash
# Aller dans le dossier frontend
cd frontend

# Installer les dépendances
npm install

# Démarrer en mode développement
npm run dev
```

### Base de données Oracle

Vous pouvez utiliser Docker pour Oracle :
```bash
docker run -d --name oracle-xe \
  -p 1521:1521 -p 5500:5500 \
  -e ORACLE_PWD=oracle123 \
  container-registry.oracle.com/database/express:21.3.0-xe
```

## 📋 Comptes par défaut

Une fois l'application démarrée, utilisez ces comptes :

### Administrateur
- **Username**: admin
- **Password**: admin123
- **Rôle**: ADMIN (accès complet)

### Manager
- **Username**: manager  
- **Password**: manager123
- **Rôle**: MANAGER (gestion des produits et factures)

### Utilisateur
- **Username**: user
- **Password**: user123
- **Rôle**: USER (consultation uniquement)

## 🌐 URLs importantes

- **Application principale** : http://localhost:3000
- **API Backend** : http://localhost:8080/api
- **Documentation Swagger** : http://localhost:8080/api/swagger-ui.html
- **Base de données** : localhost:1521 (SID: XE)

## 📊 Fonctionnalités disponibles

### 1. Tableau de bord
- Vue d'ensemble des statistiques
- Alertes de stock bas
- Factures en retard

### 2. Gestion d'inventaire
- CRUD des produits
- Gestion des stocks
- Alertes de rupture
- Recherche et filtres

### 3. Facturation
- Gestion des clients
- Création de factures
- Suivi des paiements
- Historique

### 4. Reporting
- Rapports de ventes
- Analyse d'inventaire
- Statistiques clients
- Exports

## 🔍 Vérification du démarrage

### Backend
```bash
# Vérifier la santé de l'API
curl http://localhost:8080/api/actuator/health
```

### Frontend
Ouvrez http://localhost:3000 dans votre navigateur

### Base de données
```bash
# Se connecter à Oracle
sqlplus erp_user/erp_password@localhost:1521/XE
```

## 🐛 Dépannage

### Port déjà utilisé
```bash
# Voir qui utilise le port
netstat -ano | findstr :8080
netstat -ano | findstr :3000

# Arrêter le processus si nécessaire
taskkill /PID <PID> /F
```

### Problèmes de base de données
```bash
# Redémarrer Oracle avec Docker
docker restart oracle-xe

# Vérifier les logs
docker logs oracle-xe
```

### Problèmes de compilation
```bash
# Backend - nettoyer et recompiler
cd backend
./mvnw clean install -DskipTests

# Frontend - nettoyer et réinstaller
cd frontend
rm -rf node_modules package-lock.json
npm install
```

## 📝 Données de test

Le système inclut des données de démonstration :
- **5 produits** (ordinateurs, souris, écrans, etc.)
- **4 clients** (entreprises et particuliers)
- **3 utilisateurs** avec différents rôles

## 🔧 Configuration

### Variables d'environnement Backend
```properties
# Base de données
DB_USERNAME=erp_user
DB_PASSWORD=erp_password

# JWT
JWT_SECRET=mySecretKey123456789012345678901234567890

# Profil
SPRING_PROFILES_ACTIVE=dev
```

### Configuration Frontend
Le frontend se connecte automatiquement au backend via le proxy Vite configuré.

## 📚 Documentation

- **README.md** : Documentation générale
- **API Docs** : http://localhost:8080/api/swagger-ui.html
- **Tests** : `mvnw test` (backend) / `npm test` (frontend)

---

🎉 **Votre système ERP est maintenant prêt !**

Connectez-vous avec admin/admin123 pour commencer à explorer toutes les fonctionnalités.
