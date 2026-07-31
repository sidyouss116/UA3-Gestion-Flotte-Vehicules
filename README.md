# UA3 Projet 3 — Gestion d'une flotte de véhicules

**Cours :** Programmation Avancée · Printemps 2026  
**Membres :**
- Youssef — [sidyouss116](https://github.com/sidyouss116)
- Israel — [2746640-blip](https://github.com/2746640-blip)

## Description

Application console Java permettant de gérer une flotte de véhicules de location : catalogue (Voiture, Camion, Moto), location/retour, entretien, statistiques et rapports CSV/TXT.

## Concepts mobilisés

- Héritage et classe abstraite (`Vehicule`)
- Interfaces (`Louable`, `Entretenable`)
- `ArrayList` d'objets
- Redéfinition de méthodes (`calculerTarif`)
- Exceptions personnalisées
- Lecture/écriture CSV
- Principes SOLID (SRP, OCP)

## Structure

```
Youssef/          → hiérarchie véhicules, Louable, CsvLoader
Israel/           → exceptions, GestionFlotte, stats, rapports
data/             → vehicules.csv (15+ véhicules + 1 ligne invalide)
rapports/         → sorties générées
Main.java         → point d'entrée
contributions.txt → répartition des tâches
```

## Branches

- `main` — version stable
- `youssef` — travail de Youssef
- `israel` — travail d'Israel

## Exécution

```bash
javac Youssef/*.java Israel/*.java Main.java
java Main
```

Ou avec un chemin CSV personnalisé :

```bash
java Main data/vehicules.csv
```

## Fonctionnalités

1. Chargement CSV avec gestion des données invalides
2. Location et retour avec validation
3. Signalement / suivi d'entretien
4. Statistiques (revenu, km moyen, taux d'utilisation, top véhicules, entretien)
5. Génération de rapports TXT et CSV
