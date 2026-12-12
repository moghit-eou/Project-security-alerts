# Project Security Alerts

Application web Java / Spring Boot dédiée à la gestion des alertes de sécurité.
Projet de classe réalisé en équipe.

[![CI](https://github.com/moghit-eou/Project-security-alerts/actions/workflows/ci.yml/badge.svg)](https://github.com/moghit-eou/Project-security-alerts/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F)

> ⚠️ **Statut : projet en démarrage.** Le squelette Spring Boot est en place
> (dépendances, CI, règles de contribution). Les fonctionnalités métier seront
> ajoutées au fil des pull requests.

---

## Sommaire

- [Stack technique](#stack-technique)
- [Prérequis](#prérequis)
- [Démarrage rapide](#démarrage-rapide)
- [Tests](#tests)
- [Structure du projet](#structure-du-projet)
- [Intégration continue](#intégration-continue)
- [Contribuer](#contribuer)

---

## Stack technique

| Domaine | Technologies |
|---|---|
| Langage / build | Java 17, Maven |
| Framework | Spring Boot 4.2.0 |
| Web | Spring MVC, WebSocket, Web Services |
| Vues | Thymeleaf (+ extras Spring Security) |
| Sécurité | Spring Security, OAuth2 Client |
| Données | Spring Data JPA, Spring Data JDBC, H2 (base en mémoire), console H2 |
| Cache / messagerie | Spring Data Redis |
| Observabilité | Spring Boot Actuator, Micrometer + Prometheus |
| Outils | Lombok, Spring Boot DevTools |
| Tests | JUnit 5, Spring Security Test, Testcontainers, Spring REST Docs |
| Documentation API | Spring REST Docs + Asciidoctor |

## Prérequis

L'équipe travaille avec **Docker** : seul Docker (et Docker Compose) est
nécessaire, pas besoin d'installer Java ou Maven en local.

Pour lancer le projet **sans Docker**, il faut en plus :

- JDK 17
- Maven 3.9+ (ou le wrapper Maven s'il est ajouté au dépôt)
- Une instance Redis accessible (l'application utilise Spring Data Redis)

## Démarrage rapide

### 1. Cloner le dépôt

```bash
git clone https://github.com/moghit-eou/Project-security-alerts.git
cd Project-security-alerts
```

### 2. Lancer avec Docker (méthode recommandée)

```bash
docker compose up --build
```

Pour arrêter :

```bash
docker compose down
```

### 3. Lancer sans Docker

```bash
mvn spring-boot:run
```

L'application démarre par défaut sur <http://localhost:8080>.

### Endpoints utiles (Actuator)

| URL | Description |
|---|---|
| `/actuator/health` | État de santé de l'application |
| `/actuator/prometheus` | Métriques au format Prometheus (si exposé dans la configuration) |

## Tests

```bash
mvn -B verify
```

Les tests d'intégration utilisent **Testcontainers** pour démarrer
automatiquement un conteneur Redis : Docker doit donc être lancé sur la machine.

Pour démarrer l'application en mode développement avec ses conteneurs de test,
lancer la classe `TestClassProjectJavaApplication` depuis l'IDE.

## Structure du projet

au fin de projet  en ajoute les structure 

## Intégration continue

Une GitHub Action (`.github/workflows/ci.yml`) s'exécute à chaque *push* et
chaque *pull request* vers `main` :

1. Checkout du code
2. Installation de Java 17 (Temurin) avec cache Maven
3. `mvn -B verify` (compilation + tests)

## Contribuer

Les règles complètes sont dans [CONTRIBUTING.md](CONTRIBUTING.md). L'essentiel :

1. **Ne jamais pousser sur `main`** : tout passe par une pull request.
2. **Une branche = une PR = un changement**, nommée `<type>/<courte-description>`
   (ex. `feature/alert-list-endpoint`).
3. Toujours partir d'un `main` à jour (`git pull origin main`).
4. Vérifier que `docker compose up --build` démarre sans erreur avant d'ouvrir la PR.
5. **Ne jamais committer de secrets** (mots de passe, tokens, clés API) : utiliser
   des variables d'environnement ou un fichier `.env` non versionné.
6. Messages de commit et titres de PR : `<type>: <ce que ça fait>`
   (types : `feat`, `fix`, `refactor`, `test`, `docs`, `chore`).
7. Au moins une approbation d'un coéquipier avant de fusionner.

## Équipe

Projet de classe — dépôt : <https://github.com/moghit-eou/Project-security-alerts>



## Licence

