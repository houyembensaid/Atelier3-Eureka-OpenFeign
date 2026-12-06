# Atelier 3 – Communication synchrone avec Eureka et OpenFeign
**Réalisé par : Houyem Bensaid**
Projet Maven multi-modules importable directement dans IntelliJ IDEA.

## Modules
- `eureka-server` : serveur Eureka (8761)
- `candidat-service` : fournisseur CANDIDAT (8081), H2 en mémoire
- `job-service` : fournisseur JOB (8082), MySQL `job_db`
- `candidature-service` : consommateur CANDITATURE (8085), H2 fichier

Versions conformes au support : Spring Boot 3.2.5, Spring Cloud 2023.0.4.
Java 17 minimum (Java 21 convient).

## Prérequis
- JDK 17 ou 21
- Maven 3.8+
- Docker Desktop (pour MySQL), ou MySQL 8 installé localement.

## Ouvrir dans IntelliJ
1. Décompresser le ZIP.
2. IntelliJ IDEA → File → Open → sélectionner le dossier `Atelier3_Eureka_OpenFeign`.
3. Choisir le `pom.xml` racine et accepter l'import Maven.
4. Vérifier Project SDK = JDK 17 ou 21.

## Démarrage
Dans un terminal ouvert à la racine du projet :

```bash
docker compose up -d
mvn clean package
```

Démarrer ensuite les applications dans cet ordre (chacune dans une configuration IntelliJ séparée) :
1. `tn.esprit.eureka.EurekaServerApplication`
2. `tn.esprit.candidat.CandidatApplication`
3. `tn.esprit.job.JobApplication`
4. `tn.esprit.candidature.CandidatureApplication`

Attendre que CANDIDAT, JOB et CANDITATURE apparaissent sur http://localhost:8761.

> MySQL : le fichier `docker-compose.yml` crée `job_db`, utilisateur `root`, mot de passe `root`.
> Pour une installation MySQL existante, adapter `job-service/src/main/resources/application.properties`
> ou définir `JOB_DB_URL`, `JOB_DB_USER`, `JOB_DB_PASSWORD`.

## Données de démonstration
Candidats :
- ID 1 : Badia Abouhdid
- ID 2 : Amine Trabelsi

Jobs (insérer automatiquement après création du schéma) :
- ID 1 : Développeur Java (disponible)
- ID 2 : Data Analyst (disponible)

Si MySQL est déjà utilisé et que le job n'est pas créé automatiquement, exécuter :
```sql
INSERT INTO jobs (id,name,description,available,date) VALUES
(1,'Développeur Java','Développement Spring Boot',true,'2026-12-01'),
(2,'Data Analyst','Analyse de données',true,'2026-12-02');
```

## Tests Postman

### 1. Récupérer un candidat (démonstration du support)
`GET http://localhost:8085/mic3/candidature/candidat/1`

Le support attend cet endpoint de démonstration avant le travail demandé. Le microservice expose également les API de gestion des candidatures ci-dessous.

### 2. Créer une candidature – attendu 201
`POST http://localhost:8085/mic3/candidature/applications`
Header `Content-Type: application/json`
```json
{
  "candidateId": 1,
  "jobId": 1,
  "motivation": "Je souhaite rejoindre votre équipe et contribuer aux projets Java.",
  "applicationDate": "2026-12-06"
}
```
`applicationDate` est facultative ; si omise, la date du jour est utilisée.

### 3. Lister
`GET http://localhost:8085/mic3/candidature/applications`
Filtres possibles : `?candidateId=1`, `?jobId=1`, ou les deux.

### 4. Détail enrichi (deux appels Feign)
`GET http://localhost:8085/mic3/candidature/applications/1`

### 5. Modifier
`PUT http://localhost:8085/mic3/candidature/applications/1`
```json
{"motivation":"Motivation mise à jour","applicationDate":"2026-12-06"}
```

### 6. Supprimer
`DELETE http://localhost:8085/mic3/candidature/applications/1`
Résultat : 204 No Content.

### 7. Tests d'erreur
- Doublon : refaire le POST avec `candidateId=1` et `jobId=1` → 409.
- Job fermé : `PATCH http://localhost:8082/api/jobs/1/availability?available=false`, puis POST → 409.
- Candidat inexistant : POST avec `candidateId=9999` → 404.
- Date future : POST avec une date future → 400.
- Service distant absent : arrêter CANDIDAT, attendre son retrait d'Eureka, puis POST → 503.
- Vérifier les lignes Feign dans la console candidature.

## Endpoint fournisseur JOB
- `GET http://localhost:8082/api/jobs/1`
- `PATCH http://localhost:8082/api/jobs/1/availability?available=false`

## Captures à remettre
1. Dashboard Eureka affichant CANDIDAT, JOB et CANDITATURE.
2. POST candidature réussi avec statut 201.
3. Un cas 409 (doublon ou job indisponible).
4. Recommandé : 404, 503 et logs Feign pour documenter les scénarios de test.

## Remarque importante
Le support comporte une petite démonstration `GET /mic3/candidature/candidat/{id}`. Elle est incluse dans `ApplicationController.java`.

Les bonus (deux instances CANDIDAT, Resilience4j, ErrorDecoder personnalisé) ne sont pas nécessaires pour les livrables obligatoires.

## Démarrage alternatif après compilation
Dans quatre terminaux séparés, à la racine du projet, exécuter dans cet ordre :

`java -jar eureka-server/target/eureka-server-1.0.0.jar`

`java -jar candidat-service/target/candidat-service-1.0.0.jar`

`java -jar job-service/target/job-service-1.0.0.jar`

`java -jar candidature-service/target/candidature-service-1.0.0.jar`

Les sources ont été reconstruites à partir du support ; elles ne sont pas les sources originales. Compilation et tests d’exécution à effectuer localement.
