# Mon App Android

Mini projet Android : GitHub compile l'APK automatiquement (GitHub Actions).

## Récupérer l'APK
1. Envoie ces fichiers sur GitHub (branche `main`).
2. Onglet **Actions** → le workflow « Build APK » se lance tout seul (≈ 3-5 min).
   Tu peux aussi le lancer à la main avec « Run workflow ».
3. Quand il est vert ✅, ouvre l'exécution → section **Artifacts** → télécharge `mon-apk`.
4. Décompresse : tu obtiens `app-debug.apk`, à installer sur le téléphone
   (autoriser « sources inconnues »).

## Personnaliser
- Texte affiché : `app/src/main/java/com/example/monapp/MainActivity.java`
- Nom de l'app : `app/src/main/AndroidManifest.xml` (`android:label`)
- Identifiant : `applicationId` dans `app/build.gradle`
