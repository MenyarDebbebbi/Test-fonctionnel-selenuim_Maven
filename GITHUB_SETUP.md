# Guide pour publier sur GitHub

## Étapes pour publier le projet sur GitHub

### 1. Créer un nouveau dépôt sur GitHub

1. Allez sur [GitHub](https://github.com)
2. Cliquez sur le bouton **"New"** ou **"+"** en haut à droite
3. Remplissez les informations :
   - **Repository name** : `selenium-maven-project` (ou le nom de votre choix)
   - **Description** : "Projet Maven pour l'automatisation des tests avec Selenium WebDriver"
   - **Visibility** : Public ou Private (selon votre préférence)
   - **NE PAS** cocher "Initialize this repository with a README" (on a déjà un README)
4. Cliquez sur **"Create repository"**

### 2. Ajouter les fichiers au dépôt local

```bash
cd selenium-maven-project

# Vérifier les fichiers à ajouter
git status

# Ajouter tous les fichiers
git add .

# Vérifier ce qui sera commité
git status
```

### 3. Faire le premier commit

```bash
git commit -m "Initial commit: Projet Maven Selenium avec tests d'authentification et d'inscription"
```

### 4. Connecter au dépôt GitHub distant

Remplacez `VOTRE_USERNAME` par votre nom d'utilisateur GitHub :

```bash
git remote add origin https://github.com/VOTRE_USERNAME/selenium-maven-project.git
```

### 5. Pousser vers GitHub

```bash
# Pousser vers la branche main
git branch -M main
git push -u origin main
```

Si vous utilisez `master` au lieu de `main` :
```bash
git branch -M master
git push -u origin master
```

## Commandes complètes (copier-coller)

```bash
cd selenium-maven-project
git add .
git commit -m "Initial commit: Projet Maven Selenium avec tests d'authentification et d'inscription"
git remote add origin https://github.com/VOTRE_USERNAME/selenium-maven-project.git
git branch -M main
git push -u origin main
```

## Authentification GitHub

Si vous êtes invité à vous authentifier :

### Option 1 : Personal Access Token (recommandé)
1. Allez dans GitHub Settings > Developer settings > Personal access tokens > Tokens (classic)
2. Générez un nouveau token avec les permissions `repo`
3. Utilisez le token comme mot de passe lors du push

### Option 2 : GitHub CLI
```bash
# Installer GitHub CLI (si pas déjà installé)
# Puis :
gh auth login
```

### Option 3 : SSH (si configuré)
```bash
# Utiliser l'URL SSH au lieu de HTTPS
git remote set-url origin git@github.com:VOTRE_USERNAME/selenium-maven-project.git
git push -u origin main
```

## Vérification

Après le push, vérifiez sur GitHub que tous les fichiers sont présents :
- `pom.xml`
- `README.md`
- `src/` (avec tous les fichiers Java)
- `.gitignore`

## Mises à jour futures

Pour pousser des modifications futures :

```bash
git add .
git commit -m "Description des modifications"
git push
```

## Branches

Pour créer une nouvelle branche :

```bash
git checkout -b feature/nom-de-la-fonctionnalite
# Faire vos modifications
git add .
git commit -m "Ajout de la fonctionnalité X"
git push -u origin feature/nom-de-la-fonctionnalite
```

