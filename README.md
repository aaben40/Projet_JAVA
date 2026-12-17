# Projet Station de lavage (BDML 2)

Projet Java de gestion d'une station de lavage : clients, prestations, tarifs et planning de rendez-vous.

**Auteurs** : Adam Ben Amar, Ismaël Gahlouzi, Youssouf Gaye et Othman Errafyqy

## Prérequis

Installe un **JDK** et vérifie que les commandes `java` et `javac` sont accessibles dans le terminal :

```powershell
java -version
javac -version
```

Un JRE seul ne suffit pas : il ne contient pas le compilateur `javac`.

## Structure

```text
src/
  stationLavage/
    Client.java
    Etablissement.java
    Main.java
    Prestation.java
    PrestationExpress.java
    PrestationSale.java
    PrestationTresSale.java
    RendezVous.java
```

Toutes les classes appartiennent au package `stationLavage`, d'où le sous-dossier du même nom dans `src`.

## Partie 1 du TP

### Classes

- `Client` : numéro, nom, téléphone et adresse électronique (facultative). La méthode `placerApres` sert à garder les clients triés par ordre lexicographique.
- `Prestation` : catégorie du véhicule (`A`, `B` ou `C`) et calcul du prix du lavage, du séchage, du prélavage et du nettoyage de l'intérieur.
- `PrestationExpress`, `PrestationSale`, `PrestationTresSale` : les trois types de prestation, qui redéfinissent le calcul du prix total (`nettoyage`).
- `RendezVous` : client, prestation, créneau et prix.
- `Etablissement` : tableau des clients (100 au maximum) et planning des rendez-vous.
- `Main` : jeu d'essai de la partie 1.

### Planning

Le planning couvre les sept jours suivant la date de création de l'établissement. Les créneaux vont de 10h à 17h30, par pas de 30 minutes. L'établissement est fermé le lundi.

- `rechercher(LocalDate, Scanner)` affiche les heures disponibles d'un jour, fait choisir le client et renvoie le créneau.
- `rechercher(LocalTime, Scanner)` affiche les jours disponibles pour une heure, fait choisir le client et renvoie le créneau.
- Les trois méthodes `ajouter(Client, LocalDateTime, ...)` renvoient le rendez-vous ajouté, ou `null` si le créneau est pris, fermé, hors planning, ou si la catégorie est invalide.

### Tarifs

Le prix du lavage et du prélavage est majoré de 50 % pour la catégorie B et de 75 % pour la catégorie C. Le séchage est majoré de 5 % (catégorie B) et de 10 % (catégorie C). Le nettoyage de l'intérieur coûte 30 € (catégories A et B) ou 40 € (catégorie C).

Pour une prestation très sale, le type de salissure est le numéro donné à `PrestationTresSale` : 1 pour la nourriture, 2 pour la boue, 3 pour la transpiration, 4 pour la graisse. Le surcoût du produit s'ajoute au prélavage et au lavage.

Le sujet ne donne pas le prix des produits. Seul le surcoût du type 3 (5 €) se déduit de l'exemple du sujet (catégorie A, type 3 : 75 €). Les montants des types 1, 2 et 4 (4 €, 6 € et 8 €) sont des valeurs choisies par le groupe.

### Exemples du sujet vérifiés

| Prestation | Prix |
| --- | --- |
| Express, catégorie A, avec intérieur | 60 € |
| Véhicule sale, catégorie B | 78 € |
| Très sale, catégorie A, type 3 | 75 € |

### Remarques d'utilisation

- Les noms de clients sont sensibles à la casse : écris-les toujours de la même façon (par exemple en minuscules).
- La catégorie doit être écrite en majuscule : `A`, `B` ou `C`.

## Compiler et lancer

Depuis le dossier du projet :

```powershell
javac -encoding UTF-8 -d bin src\stationLavage\*.java
java -cp bin stationLavage.Main
```

Le programme demande de saisir au clavier un numéro de choix pour la recherche de créneau.

Dans NetBeans, crée le projet puis copie les fichiers dans un package `stationLavage`, et lance `Main.java` avec `Shift+F6`.
