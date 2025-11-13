# 🔧 Selenium Maven Project

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-blue.svg)](https://maven.apache.org/)
[![Selenium](https://img.shields.io/badge/Selenium-4.15.0-green.svg)](https://www.selenium.dev/)
[![JUnit](https://img.shields.io/badge/JUnit-5.10.0-brightgreen.svg)](https://junit.org/junit5/)

Projet Maven pour l'automatisation des tests web avec Selenium WebDriver et JUnit 5.

## 📋 Description

Ce projet fournit un framework de test automatisé pour tester l'application [nopCommerce Demo Store](https://demo.nopcommerce.com/). Il inclut des tests pour les fonctionnalités d'authentification et d'inscription des utilisateurs.

## ✨ Fonctionnalités

- ✅ Tests automatisés avec Selenium WebDriver
- ✅ Support multi-navigateurs (Chrome, Firefox, Edge)
- ✅ Gestion automatique des drivers avec WebDriverManager
- ✅ Framework de test robuste avec JUnit 5
- ✅ Configuration centralisée et réutilisable

## 📋 Prérequis

- **Java 11** ou supérieur
- **Maven 3.6** ou supérieur
- **Chrome, Firefox ou Edge** installé
- **Connexion Internet** (pour télécharger les dépendances)

## Structure du projet

```
selenium-maven-project/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── selenium/
│   │               └── BaseTest.java
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── selenium/
│       │           └── tests/
│       │               ├── LoginTest.java
│       │               └── RegisterTest.java
│       └── resources/
└── pom.xml
```

## Installation

1. Cloner ou télécharger le projet
2. Ouvrir un terminal dans le dossier du projet
3. Installer les dépendances Maven :
```bash
mvn clean install
```

## Exécution des tests

### Exécuter tous les tests
```bash
mvn test
```

### Exécuter un test spécifique
```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=RegisterTest
```

### Exécuter avec un navigateur spécifique
```bash
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

## Tests disponibles

- **LoginTest** : Test de connexion sur nopcommerce.com
- **RegisterTest** : Test d'inscription d'un nouveau compte

## Configuration

Les paramètres de test peuvent être modifiés dans les classes de test :
- URL de base : `BaseTest.BASE_URL`
- Timeout : `BaseTest.TIMEOUT`
- Identifiants : Variables dans chaque classe de test

## 🛠️ Technologies utilisées

- **Selenium WebDriver** 4.15.0 - Automatisation des navigateurs web
- **WebDriverManager** 5.6.2 - Gestion automatique des drivers
- **JUnit 5** 5.10.0 - Framework de test
- **Maven** - Gestion des dépendances et build

## 📦 Installation

1. **Cloner le dépôt**
```bash
git clone https://github.com/VOTRE_USERNAME/selenium-maven-project.git
cd selenium-maven-project
```

2. **Installer les dépendances Maven**
```bash
mvn clean install
```

## 🚀 Utilisation

### Exécuter tous les tests
```bash
mvn test
```

### Exécuter un test spécifique
```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=RegisterTest
```

### Exécuter avec un navigateur spécifique
```bash
# Chrome (par défaut)
mvn test

# Firefox
mvn test -Dbrowser=firefox

# Edge
mvn test -Dbrowser=edge
```

## 📊 Structure du projet

```
selenium-maven-project/
├── src/
│   ├── main/java/com/selenium/
│   └── test/java/com/selenium/
│       ├── BaseTest.java          # Configuration WebDriver
│       └── tests/
│           ├── LoginTest.java     # Test de connexion
│           └── RegisterTest.java  # Test d'inscription
├── pom.xml                        # Configuration Maven
└── README.md                       # Documentation
```

## 📝 Tests disponibles

- **LoginTest** : Test de connexion sur nopcommerce.com
- **RegisterTest** : Test d'inscription d'un nouveau compte

## ⚙️ Configuration

Les paramètres de test peuvent être modifiés dans les classes de test :
- URL de base : `BaseTest.BASE_URL`
- Timeout : `BaseTest.TIMEOUT`
- Identifiants : Variables dans chaque classe de test

## 📄 Rapports

Après l'exécution des tests, les rapports sont disponibles dans :
```
target/surefire-reports/
```

## 🤝 Contribution

Les contributions sont les bienvenues ! N'hésitez pas à :
1. Fork le projet
2. Créer une branche pour votre fonctionnalité (`git checkout -b feature/AmazingFeature`)
3. Commit vos changements (`git commit -m 'Add some AmazingFeature'`)
4. Push vers la branche (`git push origin feature/AmazingFeature`)
5. Ouvrir une Pull Request

## 📄 Licence

Ce projet est sous licence MIT. Voir le fichier `LICENSE` pour plus de détails.

## 👤 Auteur

Votre nom - [@votre_username](https://github.com/votre_username)

## 🙏 Remerciements

- [Selenium](https://www.selenium.dev/) pour le framework d'automatisation
- [nopCommerce](https://www.nopcommerce.com/) pour la plateforme de démonstration
- [WebDriverManager](https://github.com/bonigarcia/webdrivermanager) pour la gestion automatique des drivers

