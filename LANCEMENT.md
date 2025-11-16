# Instructions de Lancement - Shoe Store

## ⚠️ Prérequis

Avant de lancer l'application, vous devez installer :

### 1. Java 17 ou supérieur
- Téléchargez depuis : https://adoptium.net/
- Choisissez "Eclipse Temurin 17 (LTS)"
- Installez et redémarrez votre terminal

Vérifiez l'installation :
```powershell
java -version
```

### 2. Maven
- Téléchargez depuis : https://maven.apache.org/download.cgi
- Extrayez l'archive
- Ajoutez le dossier `bin` au PATH Windows

Vérifiez l'installation :
```powershell
mvn -version
```

## 🚀 Lancement de l'application

### Option 1 : Double-clic sur run.bat
1. Ouvrez l'explorateur Windows
2. Naviguez vers : `c:\Users\Vostro 15 3000\Downloads\test\shoe-store`
3. Double-cliquez sur `run.bat`

### Option 2 : Via PowerShell
```powershell
cd "c:\Users\Vostro 15 3000\Downloads\test\shoe-store"
mvn spring-boot:run
```

### Option 3 : Depuis VS Code
1. Ouvrez le terminal intégré (Ctrl + `)
2. Exécutez :
```powershell
mvn spring-boot:run
```

## 🌐 Accès à l'application

Une fois démarrée (attendez environ 30 secondes), ouvrez votre navigateur :

- **Site principal** : http://localhost:8080
- **Console base de données** : http://localhost:8080/h2-console

## 📱 Utilisation

1. **Page d'accueil** : Découvrez les catégories et produits vedettes
2. **Catalogue** : Parcourez tous les produits avec filtres et recherche
3. **Détails** : Cliquez sur un produit pour voir les détails
4. **Panier** : Ajoutez des produits et gérez votre panier
5. **Admin** : Gérez les produits (ajouter, modifier, supprimer)

## 🛑 Arrêter l'application

Dans le terminal où l'application tourne, appuyez sur `Ctrl + C`

## ❓ Problèmes courants

### "mvn" n'est pas reconnu
➡️ Maven n'est pas installé ou pas dans le PATH. Installez Maven.

### Port 8080 déjà utilisé
➡️ Modifiez le port dans `application.properties` :
```
server.port=8081
```

### Erreurs de compilation
➡️ Vérifiez que Java 17 est installé :
```powershell
java -version
```

## 📦 Structure des URLs

- `/` - Accueil
- `/shoes` - Catalogue
- `/shoes/{id}` - Détails produit
- `/cart` - Panier
- `/cart/checkout` - Paiement
- `/admin/shoes` - Administration

## 🎯 Données de test

L'application démarre avec 15 produits prêts à l'emploi :
- Nike, Adidas, Puma, New Balance
- Différentes catégories et tailles
- Stock variable pour tester

Bon développement ! 🚀
