# MobiSureMoinsDeCO2

> Plateforme InsurTech éco-responsable — Projet académique M2 MIAGE · Mention très bien

---

## À propos

MobiSureMoinsDeCO2 est une plateforme d'assurance multi-modale (voiture, moto, vélo, train, avion) intégrant le calcul d'empreinte carbone directement dans la tarification des contrats. Le coût CO₂ est monétisé à **0,50 €/kg** et répercuté dans le prix du contrat — un vrai choix de design RSE.

Projet d'ingénierie logicielle avancée conduit sur **1 an** en équipe de 6, dans le cadre du Master 2 MIAGE. Tous les livrables ont été respectés. Le projet a été soutenu dans le cadre de l'obtention du diplôme.

---

## Mon rôle

**Architecte logiciel & Tech Lead**

- Lead technique complet du projet dès le cadrage
- Conception du modèle de domaine et des choix d'architecture
- Revues de code systématiques sur toutes les PR
- Coordination de l'équipe de 6
- ~80 % des commits back-end + front-end

---

## Stack technique

| Couche | Technologies |
|---|---|
| Back-end | Java 21, Spring Boot, Spring Security, MapStruct, JWT |
| Base de données | PostgreSQL (prod) + HikariCP, H2 (dev) |
| Front-end | React 18, Angular |
| DevOps | GitLab CI/CD, Clever Cloud |
| APIs externes | CarbonSutra (RapidAPI) |

---

## Architecture

### Modèle de données — Hiérarchie JPA JOINED

```
AppUser
├── AppClient
├── AppAdmin
├── AppInternalUser
└── AppEnterprise
```

- **Pattern Strategy** pour `UserMapper` : élimine les chaînes `instanceof` sur la hiérarchie polymorphe
- **`@Transactional`** sur toutes les opérations d'écriture complexes
- **Seed data idempotente** au démarrage (`@PostConstruct`) : 6 templates de contrats pré-initialisés

### Formule de tarification

```
Prix = (base + couverture + options + CO2 × 0,50 €/kg)
       × durée
       × nombre d'assurés
       × facteur expérience
       × facteur franchise
```

**Facteur expérience :**

| Ancienneté | Facteur |
|---|---|
| < 5 ans | × 1.00 |
| 5–10 ans | × 0.95 |
| ≥ 10 ans | × 0.90 |

---

## Intégrations & DevOps

- **API CarbonSutra** (RapidAPI) avec failover automatique sur 2 paires de clés — bascule sur HTTP 429
- **Pipeline GitLab CI/CD** multi-environnement :
  - `develop` → recette
  - `master` → production (Clever Cloud)
- **PostgreSQL + HikariCP** (max 5 connexions) en prod, **H2** en développement

---

## Front-end

### React 18
- Formulaire de souscription multi-étapes
- Génération de PDF contrat avec signature numérique (`jsPDF` + `react-signature-canvas`)

### Angular
- Dashboards temps réel des KPIs réseau
- Cartographie **Leaflet** pour la sélection d'aéroports

---

## Résultat

| Critère | Résultat |
|---|---|
| Note | 20/20 — Mention très bien |
| Durée | 1 an |
| Équipe | 6 personnes |
| Environnement | Production (CI/CD complet) |
| Livrables | 100 % respectés |

---

*Nizar MANDOUR — Architecte logiciel & Tech Lead*
