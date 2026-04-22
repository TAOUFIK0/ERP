# Système ERP Simplifié

Un système de gestion d'entreprise (ERP) moderne avec Spring Boot backend et React frontend.

## Architecture

### Backend (Spring Boot)
- **Framework**: Spring Boot 3.x
- **Base de données**: Oracle Database
- **Sécurité**: JWT Authentication
- **API**: REST APIs
- **Tests**: JUnit 5 + Mockito

### Frontend (React)
- **Framework**: React 18
- **État**: Redux Toolkit
- **UI**: Material-UI
- **Build**: Vite

## Fonctionnalités

### 1. Gestion d'Inventaire
- Gestion des produits
- Suivi des stocks
- Alertes de stock bas
- Mouvements de stock

### 2. Facturation
- Création de factures
- Gestion des clients
- Calculs automatiques
- Historique des paiements

### 3. Reporting
- Tableaux de bord
- Rapports de ventes
- Analyses de stock
- Exports PDF/Excel

### 4. Authentification
- Authentification JWT
- Gestion des utilisateurs
- Contrôle d'accès basé sur les rôles

## Structure du Projet

```
ERP/
├── backend/          # API Spring Boot
├── frontend/         # Application React
├── docs/            # Documentation
└── docker/          # Configuration Docker
```

## Démarrage Rapide

### Prérequis
- Java 17+
- Node.js 18+
- Oracle Database
- Maven 3.6+

### Installation

1. **Backend**
   ```bash
   cd backend
   mvn clean install
   mvn spring-boot:run
   ```

2. **Frontend**
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

### Configuration

1. Configurez la base de données Oracle dans `backend/src/main/resources/application.yml`
2. Ajustez les variables d'environnement si nécessaire

## API Endpoints

### Authentification
- `POST /api/auth/login` - Connexion
- `POST /api/auth/register` - Inscription
- `POST /api/auth/refresh` - Actualiser le token

### Inventaire
- `GET /api/inventory/products` - Liste des produits
- `POST /api/inventory/products` - Créer un produit
- `PUT /api/inventory/products/{id}` - Modifier un produit
- `DELETE /api/inventory/products/{id}` - Supprimer un produit

### Facturation
- `GET /api/billing/invoices` - Liste des factures
- `POST /api/billing/invoices` - Créer une facture
- `GET /api/billing/invoices/{id}` - Détails d'une facture

### Reporting
- `GET /api/reports/sales` - Rapport de ventes
- `GET /api/reports/inventory` - Rapport d'inventaire
- `GET /api/reports/dashboard` - Données du tableau de bord

## Tests

### Backend
```bash
cd backend
mvn test
```

### Frontend
```bash
cd frontend
npm test
```

## Déploiement

### Docker
```bash
docker-compose up -d
```

## Contribuer

1. Fork le projet
2. Créez une branche pour votre fonctionnalité
3. Committez vos changements
4. Poussez vers la branche
5. Ouvrez une Pull Request

## Licence

Ce projet est sous licence MIT.
