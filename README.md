# Projet Java

Petit environnement Java prêt à utiliser dans Visual Studio Code, sans dépendance externe.

## Prérequis

Installe un **JDK** et vérifie que les commandes `java` et `javac` sont accessibles dans le terminal :

```powershell
java -version
javac -version
```

Cette configuration est compatible avec Java 8 et les versions plus récentes. Un JRE seul ne suffit pas : il ne contient pas le compilateur `javac`.

## Structure

```text
src/
  Client.java
  Etablissement.java
  Main.java
  Prestation.java
  PrestationExpress.java
  PrestationSale.java
  PrestationTresSale.java
  RendezVous.java
.vscode/
  tasks.json
```

## Partie 1 du TP

Les classes de base, les tarifs des prestations, la gestion des clients et le planning de rendez-vous sont dans `src`.
Le dossier `src` est déclaré comme dossier source Java dans `.vscode/settings.json`.
Le planning couvre les sept jours suivants à partir de la date de création de l'établissement. Les créneaux vont de 10h à
17h30 par pas de 30 minutes ; le lundi est fermé. Les méthodes `creneauxDisponibles` renvoient les choix possibles,
et les méthodes `rechercher(..., choix)` retournent le créneau choisi (indexé à partir de 0), ce qui laisse la saisie
et l'affichage à l'appelant.

Pour une prestation très sale, le type est le numéro donné à `PrestationTresSale` : 1 pour la nourriture, 2 pour la
boue, 3 pour la transpiration, 4 pour la graisse. Le barème ne précise pas le prix des produits ; configure le tarif
correspondant avec `PrestationTresSale.definirSurcoutProduit(numeroType, montant)`. Ce surcoût est ajouté au
prélavage et au lavage. Un calcul échoue si le tarif du type n'a pas été configuré.

## Compiler et lancer

Dans VS Code, ouvre la palette de commandes (`Ctrl+Shift+P`) et choisis **Tasks: Run Task**, puis **Compiler et lancer le projet Java**.

Pour compiler manuellement depuis le dossier du projet :

```powershell
javac -d bin src\*.java
java -cp bin Main
```

Ajoute tes nouvelles classes dans `src`. Si tu utilises des packages, place chaque fichier dans le dossier correspondant et adapte la commande de compilation.
