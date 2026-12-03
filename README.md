# Supermarché Microservices

Logiciel de gestion de supermarché construit en architecture microservices, dans un objectif d'apprentissage.

## Objectifs

- Des services indépendants : une panne reste locale et n'affecte pas le reste du système
- Une surveillance complète de la santé de l'application et de tous ses composants
- Une chaîne CI/CD avec tests automatiques, staging et production

## Stack technique

- Back-end : Java 21, Spring Boot, PostgreSQL, RabbitMQ
- Front-end : Angular
- Infrastructure : Docker, Kubernetes, GitHub Actions
- Surveillance : Prometheus, Grafana, Loki, Tempo

## Infrastructure actuelle

| Composant | Rôle | Port local |
|---|---|---|
| `postgres-catalogue` | Base de données du service catalogue | 5433 |
| `rabbitmq` | Bus de messages entre services (AMQP) | 5672 |
| `rabbitmq` (interface web) | Administration de RabbitMQ | 15672 |
| `prometheus` | Collecte et stockage des métriques | 9090 |
| `grafana` | Visualisation des métriques | 3000 |

Chaque service dispose de sa propre base de données, dans son propre conteneur, afin qu'une panne reste locale.
La surveillance ne dépend d'aucun autre composant : elle reste disponible pour observer une panne.

## Prérequis

- Docker Desktop (avec Docker Compose v2)
- Git
- Java 21 (JDK)

## Démarrage rapide

1. Cloner le projet :

   ```bash
   git clone https://github.com/taiebrafik1998/supermarche-microservices.git
   cd supermarche-microservices
   ```

2. Créer le fichier de configuration local à partir du modèle, puis y renseigner ses propres mots de passe :

   ```bash
   cp .env.example .env
   ```

   Sous Windows PowerShell : `Copy-Item .env.example .env`

   ⚠️ Le fichier `.env` contient des secrets. Il est exclu de Git par le `.gitignore` et ne doit jamais être commité.

3. Démarrer l'infrastructure :

   ```bash
   docker compose up -d
   ```

4. Vérifier que tout est en bonne santé :

   ```bash
   docker compose ps
   ```

   Tous les conteneurs doivent afficher `(healthy)`. L'interface de RabbitMQ est accessible sur http://localhost:15672.

## Lancer le service catalogue

Depuis le dossier du service :

```bash
cd services/catalogue-service
./mvnw spring-boot:run
```

Sous Windows PowerShell : `.\mvnw.cmd spring-boot:run`

| Endpoint | Rôle |
|---|---|
| http://localhost:8080/actuator/health | État de santé du service |
| http://localhost:8080/actuator/prometheus | Métriques au format Prometheus |

Prometheus collecte automatiquement ces métriques (job `catalogue-service`).

## Arrêter l'infrastructure

```bash
docker compose down
```

Les données sont conservées dans des volumes Docker. Pour tout supprimer, données comprises, utiliser `docker compose down -v` (irréversible).

## État du projet

- [x] Socle : PostgreSQL (catalogue) et RabbitMQ, avec contrôles de santé
- [x] Surveillance : Prometheus et Grafana
- [x] Service catalogue : squelette, santé et métriques
- [ ] Service catalogue : produits et base de données
- [ ] CI avec GitHub Actions
- [ ] API Gateway
- [ ] Services stock, ventes, auth et achats
- [ ] Kubernetes, staging et production
- [ ] Front Angular