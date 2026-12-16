# TodoList Website

[![My Skills](https://skillicons.dev/icons?i=git,github,idea,md,html,css,java,spring,bootstrap)](https://skillicons.dev)

## À propos

Application web pour la gestion des tâches pour un utilisateur. L'utilisateur définit une tâche avec un nom, une date butoir, une description (optionnelle) et une catégorie.\
La tâche peut être triée par mot-clé et par catégorie.
L'utilisateur détermine la progression et si la tâche est terminée.

## Table des matières

- 🪧 [À propos](#à-propos)
- 📦 [Prérequis](#prérequis)
- 🚀 [Installation](#installation)
- 🛠️ [Utilisation](#utilisation)
- 🏗️ [Construit avec](#construit-avec)
- 🏷️ [Gestion des versions](#gestion-des-versions)

## Prérequis

- Java (version >= 17)

## Installation

Téléchargement et exécution de l'application.

```bash
git clone https://github.com/MathieuROCANCOURT/TodoList.git
cd TodoList
./gradlew bootRun
```

## Utilisation

### Gradle

Voici la liste des commandes qu'on peut utiliser avec gradle:

Lancer l'application Spring Boot.
```bash
./gradlew bootRun
```

Lancer les tests de l'application Spring Boot.
```bash
./gradlew bootTest
```

Compiler et exécuter une archive jar avec les classes principales et leurs dépendances.
```bash
./gradlew bootJar
```

Compiler et tester le projet.
```bash
./gradlew build
```

Supprimer le dossier `build`.
```bash
./gradlew clean
```

Générer la documentation Javadoc API pour les fonctionnalités principales.
```bash
./gradlew javadoc
```

Vérification des tests.
```bash
./gradlew test
```

## Construit avec

### Langages & Frameworks

- Java 27 ([Documentation](https://docs.oracle.com/en/java/javase/27/docs))
- Spring 4.2.0 ([Documentation](https://docs.spring.io/spring-boot/api/java/index.html))
- Bootstrap 5.3.8 ([Documentation](https://getbootstrap.com/docs/5.3))
- Gradle ([Documentation](https://docs.gradle.org/current))
- MariaDB avec [wimp](https://github.com/r3c/winp)

## Gestion des versions

Afin de maintenir un cycle de publication claire et de favoriser la rétrocompatibilité, la dénomination des versions suit la spécification décrite par la [Gestion sémantique de version](https://www.conventionalcommits.org/en/v1.0.0/).
