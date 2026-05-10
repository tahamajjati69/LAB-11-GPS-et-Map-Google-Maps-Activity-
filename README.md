# TP Android — Géolocalisation avec OpenStreetMap (OSMDroid)

## Objectif du TP

Ce projet Android permet :

- d’afficher une carte OpenStreetMap,
- d’obtenir la position actuelle de l’utilisateur,
- de déplacer automatiquement la caméra,
- d’afficher un marker dynamique représentant la position.

Le projet utilise la bibliothèque **OSMDroid** au lieu de Google Maps.

---

# Technologies utilisées

- Java
- Android Studio
- OpenStreetMap
- OSMDroid SDK
- GPS / LocationManager

---

# Étape 1 — Création du projet

1. Ouvrir Android Studio
2. Créer un nouveau projet
3. Choisir :
   - Empty Activity
4. Langage :
   - Java

---

# Étape 2 — Ajouter la dépendance OSMDroid

Dans :

app/build.gradle.kts

Ajouter :

```kotlin
implementation("org.osmdroid:osmdroid-android:6.1.16")
```
# Demonstaton :
![Uploading image.png…]()

