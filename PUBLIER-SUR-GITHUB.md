# 🚀 PUBLIER VOTRE PROJET SHOE STORE SUR GITHUB

## ✅ État actuel : Dépôt Git initialisé en local

Votre projet est déjà prêt avec :
- ✅ Git initialisé
- ✅ Tous les fichiers ajoutés
- ✅ 2 commits créés
- ✅ Fichier .gitignore configuré

## 📋 ÉTAPES À SUIVRE

### 1️⃣ Créer le dépôt sur GitHub.com

**Ouvrez votre navigateur et allez sur :** https://github.com/new

Remplissez le formulaire :
- **Repository name** : `shoe-store` (ou autre nom)
- **Description** : `Site de vente de chaussures moderne avec Spring Boot`
- **Public** ou **Private** : Votre choix
- ⚠️ **IMPORTANT** : Ne cochez RIEN d'autre (pas de README, pas de .gitignore)

Cliquez sur **"Create repository"**

### 2️⃣ Copier l'URL de votre dépôt

Après création, GitHub affiche une page avec des commandes.
Copiez l'URL qui ressemble à : `https://github.com/VOTRE-NOM/shoe-store.git`

### 3️⃣ Lier et pousser votre code

**Ouvrez le terminal dans VS Code** et exécutez :

```powershell
# Remplacez par VOTRE URL GitHub
git remote add origin https://github.com/VOTRE-NOM/shoe-store.git

# Renommer la branche en 'main'
git branch -M main

# Pousser le code vers GitHub
git push -u origin main
```

### 4️⃣ Authentification (si demandée)

Si GitHub demande vos identifiants :

**Option A : Token d'accès (RECOMMANDÉ)**
1. Allez sur : https://github.com/settings/tokens
2. Cliquez sur "Generate new token" (classic)
3. Donnez un nom : "Shoe Store"
4. Cochez la case "repo"
5. Générez et copiez le token
6. Utilisez ce token comme **mot de passe** (pas votre mot de passe GitHub!)

**Option B : GitHub CLI**
```powershell
gh auth login
```

---

## 🎯 COMMANDE RAPIDE (À PERSONNALISER)

```powershell
# 1️⃣ Créez d'abord le dépôt sur github.com

# 2️⃣ Puis exécutez (remplacez VOTRE-NOM par votre nom d'utilisateur GitHub) :
git remote add origin https://github.com/VOTRE-NOM/shoe-store.git
git branch -M main
git push -u origin main
```

---

## 📁 Contenu de votre projet qui sera publié

```
shoe-store/
├── src/                          # Code source Java
│   ├── main/java/com/shoestore/
│   │   ├── model/               # Entités (Shoe, CartItem)
│   │   ├── repository/          # Repositories JPA
│   │   ├── service/             # Services métier
│   │   ├── controller/          # Contrôleurs MVC
│   │   └── ShoeStoreApplication.java
│   └── main/resources/
│       ├── templates/           # Pages HTML Thymeleaf
│       ├── static/css/          # Fichiers CSS
│       └── application.properties
├── pom.xml                      # Configuration Maven
├── README.md                    # Documentation complète
├── .gitignore                   # Fichiers à ignorer
└── Scripts de lancement
```

---

## 📝 Modifier la description GitHub après publication

1. Allez sur votre dépôt GitHub
2. Cliquez sur ⚙️ (roue dentée) à droite
3. Ajoutez :
   - **Description** : `Site e-commerce de chaussures avec Spring Boot, Thymeleaf et H2`
   - **Website** : Votre site si déployé
   - **Topics** : `spring-boot`, `java`, `thymeleaf`, `e-commerce`, `maven`, `h2-database`

---

## 🎨 Améliorer votre README sur GitHub

Votre projet a déjà un excellent README.md avec :
- ✅ Badges et icônes
- ✅ Description des fonctionnalités
- ✅ Instructions d'installation
- ✅ Screenshots (vous pouvez ajouter des vraies captures d'écran plus tard)
- ✅ Structure du projet

---

## 🔄 Futures mises à jour

Pour ajouter des modifications plus tard :

```powershell
# Voir les changements
git status

# Ajouter les modifications
git add .

# Créer un commit
git commit -m "Description de vos modifications"

# Pousser vers GitHub
git push
```

---

## ✨ C'est tout !

Une fois poussé, votre projet sera visible sur :
`https://github.com/VOTRE-NOM/shoe-store`

**Bonne publication ! 🎉**
