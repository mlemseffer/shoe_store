# 📝 INSTRUCTIONS POUR PUBLIER SUR GITHUB

## Étape 1 : Créer un dépôt sur GitHub ✅ FAIT EN LOCAL

Le dépôt Git local est déjà initialisé avec tous vos fichiers !

## Étape 2 : Créer le dépôt sur GitHub.com

1. **Allez sur GitHub** : https://github.com
2. **Connectez-vous** à votre compte
3. Cliquez sur le bouton **"+"** en haut à droite
4. Sélectionnez **"New repository"**
5. Remplissez les informations :
   - **Repository name** : `shoe-store` (ou le nom de votre choix)
   - **Description** : `Site de vente de chaussures moderne avec Spring Boot et Thymeleaf`
   - **Visibilité** : Public ou Private (selon votre préférence)
   - ⚠️ **NE COCHEZ PAS** "Add a README file" (on en a déjà un)
   - ⚠️ **NE COCHEZ PAS** "Add .gitignore" (on en a déjà un)
6. Cliquez sur **"Create repository"**

## Étape 3 : Lier et pousser votre code

Une fois le dépôt créé, GitHub vous donnera des commandes. Copiez l'URL de votre dépôt (ex: `https://github.com/votre-nom/shoe-store.git`)

Puis exécutez ces commandes dans le terminal :

```powershell
# Remplacez l'URL par celle de VOTRE dépôt GitHub
git remote add origin https://github.com/VOTRE-NOM/shoe-store.git

# Renommer la branche principale en 'main' (standard GitHub)
git branch -M main

# Pousser le code vers GitHub
git push -u origin main
```

## Étape 4 : Configuration Git (si demandé)

Si c'est votre première utilisation de Git, configurez votre identité :

```powershell
git config --global user.name "Votre Nom"
git config --global user.email "votre.email@example.com"
```

## 📌 Commandes Git utiles pour la suite

```powershell
# Voir l'état des fichiers
git status

# Ajouter des modifications
git add .

# Créer un nouveau commit
git commit -m "Description des modifications"

# Pousser vers GitHub
git push

# Voir l'historique
git log --oneline
```

## 🔐 Authentification GitHub

Si GitHub demande une authentification :

1. **Token d'accès personnel** (recommandé) :
   - Allez sur GitHub > Settings > Developer settings > Personal access tokens
   - Créez un nouveau token avec les permissions "repo"
   - Utilisez ce token comme mot de passe

2. **Ou utilisez GitHub CLI** :
   ```powershell
   # Si vous avez GitHub CLI installé
   gh auth login
   ```

## ✅ Résumé des commandes à exécuter

```powershell
# 1. Ajouter l'URL de votre dépôt GitHub (REMPLACEZ L'URL !)
git remote add origin https://github.com/VOTRE-NOM/shoe-store.git

# 2. Renommer la branche
git branch -M main

# 3. Pousser le code
git push -u origin main
```

---

**Votre projet est prêt à être publié sur GitHub ! 🚀**
