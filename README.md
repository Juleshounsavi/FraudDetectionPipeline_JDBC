# FraudDetectionPipeline

Application Java de détection de fraudes bancaires, construite avec JDBC et MySQL — patterns DAO, Strategy & Singleton.


---

## Description

FraudDetectionPipeline est un projet Java démontrant un moteur d'analyse de transactions bancaires via JDBC. L'application scanne une base de transactions existantes, applique des règles de détection de fraude et génère un rapport CSV des opérations suspectes.

Le projet met en œuvre une architecture en couches propre et plusieurs design patterns classiques : DAO pour l'accès aux données, Singleton pour la gestion de la connexion, et Strategy pour l'application des règles de détection.

---

## Fonctionnalités

Détection automatique des transactions suspectes via 3 règles métier:
- **LargeAmountRule**: toute transaction dépassant 10 000€.
- **HighFrequencyRule**: plus de 5 transactions sur un même compte en moins de 10 minutes.
- **ForeignCountryRule**: transaction effectuée depuis un pays différent du pays d'inscription du client.
Persistance des alertes en base de données.

Export du rapport de fraude en fichier `fraud_report.csv`.

Gestion de l'héritage OOP au niveau des types de comptes `CurrentAccount` (découvert autorisé) et `SavingsAccount` (taux d'intérêt, limite de retrait).

---

## Architecture

```
FraudDetectionPipeline/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── frauddetection/
│                   ├── Main.java                       # Point d'entrée
│                   ├── config/
│                   │   └── DBConnection.java           # Singleton — gestion de la connexion MySQL
│                   ├── model/
│                   │   ├── Client.java                 # Entité client (POJO)
│                   │   ├── Account.java                # Entité compte — classe abstraite
│                   │   ├── CurrentAccount.java         # Compte courant (découvert autorisé)
│                   │   ├── SavingsAccount.java         # Compte épargne (taux d'intérêt, limite retrait)
│                   │   ├── Transaction.java            # Entité transaction (POJO)
│                   │   └── Alert.java                  # Entité alerte (POJO)
│                   ├── dao/
│                   │   ├── IAccountDAO.java            # Interface DAO compte
│                   │   ├── IAccountDAOImpl.java        # Implémentation JDBC
│                   │   ├── ITransactionDAO.java        # Interface DAO transaction
│                   │   ├── ITransactionDAOImpl.java    # Implémentation JDBC
│                   │   ├── IAlertDAO.java              # Interface DAO alerte
│                   │   └── IAlertDAOImpl.java          # Implémentation JDBC
│                   ├── rules/
│                   │   ├── FraudRule.java              # Interface Strategy
│                   │   ├── LargeAmountRule.java        # Règle montant élevé
│                   │   ├── HighFrequencyRule.java      # Règle haute fréquence
│                   │   └── ForeignCountryRule.java     # Règle pays étranger
│                   ├── service/
│                   │   └── FraudDetectionService.java  # Orchestration des règles
│                   └── report/
│                       └── ReportExporter.java         # Export CSV via OpenCSV
├── schema.sql                                          # Création de la base de données
├── seed.sql                                            # Données de test
│                                         
│                                          
└── pom.xml
```

---

## Couches applicatives

```
[ Main ]
    ↓
[ FraudDetectionService ]     ← itère sur les règles (Strategy)
    ↓
[ FraudRule implementations ] ← requêtes SQL de détection
    ↓
[ IAlertDAOImpl ]             ← persistance des alertes
    ↓
[ MySQL ]
    ↓
[ ReportExporter ]            ← génère fraud_report.csv
```

---

## Technologies

| Technologie | Version |
|-------------|---------|
| Java SE | 25.0.1 |
| JDBC | 4.3 |
| MySQL | 8.0.45 |
| MySQL Connector/J | 9.7.0 |
| OpenCSV | 5.9 |

---

## Patterns & Concepts appliqués

- **DAO Pattern**: séparation de la logique d'accès aux données de la logique métier
- **Singleton Pattern**: instance unique de connexion à la base de données
- **Strategy Pattern**: chaque règle de fraude est une classe indépendante et interchangeable
- **Héritage OOP**: `Account` abstraite mappée en deux tables SQL (`compte_courant`, `compte_epargne`)
- **PreparedStatement**: protection contre les injections SQL
- **try-with-resources**: fermeture automatique des ressources JDBC
- **Transactions ACID**: `setAutoCommit(false)` + `rollback` pour l'intégrité des données

---

## Installation & Lancement

### Prérequis

- JDK 17 ou supérieur
- MySQL 8.0.45 ou supérieur

### 1. Créer la base de données

```sql
CREATE DATABASE fraudproject;
USE fraudproject;
```

Puis exécuter dans l'ordre :

```bash
mysql -u root -p fraudproject < sql/schema.sql
mysql -u root -p fraudproject < sql/seed.sql
```

### 2. Configurer la variable d'environnement

Le mot de passe MySQL est lu depuis une variable d'environnement pour éviter tout credential en dur dans le code.

**Linux / macOS :**
```bash
export DB_PASSWORD=ton_mot_de_passe
```

**Windows (PowerShell) :**
```powershell
$env:DB_PASSWORD="ton_mot_de_passe"
```

### 3. Compiler et lancer

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.frauddetection.Main"
```

---

## Résultat

À l'exécution, le programme génère un fichier `fraud_report.csv` :

```
"id","transaction_id","reason","timestamp"
"1","12","Montant superieur a 10 000","2026-06-04T00:00:19"
"2","23","Plus de 5 transactions en moins de 10 minutes","2026-06-04T00:00:19"
"3","4","Transaction venant d'un pays etranger","2026-06-04T00:00:19"
```

---

## Schéma de base de données

```
clients
    └── compte (client_id FK)
            ├── compte_courant (compte_id FK)
            └── compte_epargne (compte_id FK)
                    └── transactions (compte_id FK)
                                └── alerts (transaction_id FK)
```
