# 🚀 GUIDE DE LANCEMENT RAPIDE

## ✅ Maven est maintenant installé !

Maven a été ajouté au PATH de votre système. Pour que cela prenne effet :

### 📌 IMPORTANT : Fermer et rouvrir le terminal

**Si vous utilisez VS Code :**
1. Fermez tous les terminaux actuels
2. Ouvrez un nouveau terminal (Ctrl + `)

**Sinon :**
- Fermez et rouvrez PowerShell ou votre terminal

## 🎯 Lancer l'application

### Méthode 1 : Via Script (RECOMMANDÉ)

**Dans un NOUVEAU terminal :**
```powershell
cd "c:\Users\Vostro 15 3000\Downloads\test\shoe-store"
.\run.ps1
```

Ou double-cliquez sur `run.bat` dans l'explorateur Windows.

### Méthode 2 : Commande directe

**Dans un NOUVEAU terminal :**
```powershell
cd "c:\Users\Vostro 15 3000\Downloads\test\shoe-store"
mvn spring-boot:run
```

## 🌐 Accéder au site

Après environ 30 secondes, ouvrez votre navigateur :

**👉 http://localhost:8080**

Vous verrez :
- 🏠 Page d'accueil avec catégories
- 👟 15 produits déjà disponibles (Nike, Adidas, Puma...)
- 🛒 Panier fonctionnel
- ⚙️ Interface admin sur `/admin/shoes`

## 🛑 Arrêter l'application

Dans le terminal où l'application tourne : **Ctrl + C**

## ❓ Problème ?

Si "mvn" n'est toujours pas reconnu :
1. **Fermez TOUS les terminaux**
2. **Ouvrez-en un NOUVEAU**
3. Réessayez

Le PATH ne se recharge pas automatiquement dans les terminaux déjà ouverts !

---

**Prêt ? Ouvrez un nouveau terminal et lancez l'application ! 🎉**
