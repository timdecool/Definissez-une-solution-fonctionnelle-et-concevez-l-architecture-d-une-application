# P13 - Définissez une solution fonctionnelle et concevez l'architecture d'une application
**Auteur** : Timothé DECOOL - **Date** : 22/07/2026

## Présentation projet
Projet réalisé dans le cadre de la formation "Développeur Full-Stack - Java et Angular" sur OpenClassrooms. 
Cette application est un PoC (*Proof of Concept*) d'une fonctionnalité intégrée à un projet de développement
logiciel *Your Car Your Way* à destination des clients d'une entreprise : la fonctionnalité de conversation en 
temps réel avec le support client via un chat.

La fonctionnalité est implémentée dans le respect du dossier de conception réalisé en amont et inclut :

- La connexion d'un utilisateur ;
- L'accès à une page de demande d'assistance comprenant l'historique des demandes du client ;
- L'accès à un espace de discussion synchrone.

## Pile technique
- Framework frontend : Angular 21
- Framework backend: SpringBoot 4.1 (Java 25)
- SGBD : MySQL

## Démarrer l'application
Cloner le projet sur un dépôt local avec Git :

```
git clone https://github.com/timdecool/Definissez-une-solution-fonctionnelle-et-concevez-l-architecture-d-une-application.git
```

Lancer un serveur local de base de données et exécuter le script SQL fourni au chemin suivant :
```
./back/src/main/resources/database.sql
```

Démarrer l'application backend
```
cd ./back
mvn clean install
mvn spring-boot:run
```

Démarrer l'application frontend
```
cd ./front
npm install
ng serve
```