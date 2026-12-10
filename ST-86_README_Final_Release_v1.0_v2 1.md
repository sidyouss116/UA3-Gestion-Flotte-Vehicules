# Projet Science des Données — Dépistage, Gravité et Profils Cliniques COVID-19 (`v1.0`)

Ce dépôt regroupe l'ensemble des pipelines, notebooks, analyses statistiques, modèles prédictifs et livrables décisionnels réalisés sur les données cliniques anonymisées de l'**Hôpital Israelita Albert Einstein** (São Paulo, printemps 2020 — `5 644` patients × `111` colonnes).

## Équipe & Gouvernance (Équipe 09 — Collège La Cité)
* **Gestion Agile :** Jira Scrum (4 Sprints, 6 Epics + Epic UA3, 10 questions analytiques `Q1` à `Q10`)
* **Dépôt GitHub :** `https://github.com/angeparfait18/projet_science_des_donn-es`
* **Workflow Git :** 1 branche par sous-tâche (`feature/<cle-jira>-<resume>`), Pull Request obligatoire vers `develop`, fusion finale sur `main` avec étiquette `v1.0`.

## Structure du dépôt

```text
.
├── README.md
├── Backlog_Jira_final.xlsx
├── Jira_Import_UA3_COVID19_Equipe09.csv
├── data/
│   ├── raw/                        # dataset_covid.xlsx (exclu de Git via .gitignore)
│   └── processed/                  # sous-jeux nettoyés & sorties intermédiaires
├── notebooks/
│   ├── sprint1_sprint2/            # Q1 à Q7 (nettoyage & analyses statistiques)
│   ├── sprint3/                    # UA3-01 (ACP/Clustering), UA3-02 (Q8), UA3-03 (Q9)
│   └── sprint4/                    # Vérification pipeline (ST-70), graphiques Q1–Q10 (ST-80)
├── docs/                           # Fiches résultats, traçabilité Q1-Q10, limites, KPI (.docx)
├── dashboard/                      # ST-81_Assemblage_Dashboard_Statique_Q1_Q10.ipynb + planche PNG/PDF
└── reports/                        # Rapport parties prenantes, figures Q01–Q10, synthèse 1 page, slides
```

## Exécution rapide
```bash
pip install pandas numpy scipy statsmodels scikit-learn matplotlib seaborn openpyxl
# 1. Placer dataset_covid.xlsx dans data/raw/ et exécuter Projet_COVID19_Complet_10_Questions_Equipe09.ipynb
# 2. Exécuter ST-80_Visualisations_Finales_Harmonisees_Q1_Q10_v2.ipynb (exporte Q01..Q10 dans reports/figures/)
# 3. Exécuter ST-81_Assemblage_Dashboard_Statique_Q1_Q10.ipynb (génère la planche de bord statique PNG/PDF)
```

## Checklist de publication `v1.0` (ST-86)
- [ ] Toutes les branches de sous-tâches fusionnées dans `develop` sans conflit
- [ ] `develop` fusionnée dans `main`
- [ ] Étiquette créée : `git tag -a v1.0 -m "Release finale projet COVID-19 Sprints 1-4" && git push origin v1.0`
- [ ] Fichier brut `dataset_covid.xlsx` bien exclu via `.gitignore`
