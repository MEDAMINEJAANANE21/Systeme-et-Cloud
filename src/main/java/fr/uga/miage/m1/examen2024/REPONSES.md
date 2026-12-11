# Examen terminal du 13/12/2024 (entraînement)

Systèmes d'exploitation et programmation concurrente. Durée 1h30, aucun document autorisé.
En cas de doutes sur l'énoncé, préciser les choix que vous faites sur votre copie et continuer.

Heure de début :
Heure de fin :

## Question I - Principes généraux : 1 paragraphe (4/5 lignes) par réponse (~ 10 points)

### I.1

> Expliquer la structure d'un système d'exploitation du type micro-noyau. Quels sont les avantages et inconvénients d'un système micro-noyau par rapport à un système monolithique ?

Réponse :

### I.2

> Expliquer le concept de mode d'exécution privilégié et non-privilégié.

Réponse :

### I.3

> Expliquer le concept d'appel système.

Réponse :

### I.4

> Expliquer les trois propriétés requises pour une solution au problème de la section critique.

Réponse :

### I.5

> Expliquer les problèmes suivants liés à la synchronisation : (1) inversion de priorité, et (2) interblocages

Réponse :

## Question II : Synchronisation (~ 10 points)

> Supposer la situation suivante : vous êtes membre d'une équipe de développement du *frontend* d'une application de support pédagogique en ligne. Le *frontend* comprend trois services : un service de traitement de charge (`LoadBalancer`), un service de traitement de sessions profil professeur (`ProfSessionHandler`) et un service de traitement de session profil étudiant (`StudentSessionHandler`).
>
> Votre équipe a décidé d'implémenter ce *frontend* en utilisant des *threads* Java. **Un seul thread** exécute le `LoadBalancer`, mais nous pouvons avoir plusieurs *threads* qui exécutent `ProfSessionHandler` et `StudentSessionHandler`.
>
> Par rapport aux services :
> - Le `LoadBalancer` reçoit les requêtes de sessions (objet de la classe `Session`) et les met dans un objet de la classe `SessionList` (Figure 1), en appelant la méthode `addSession`. Les requêtes de sessions sont stockées dans l'attribut `buf` (Figure 1, ligne 3)
> - Dans l'implémentation de la classe `Session`, il y a un attribut qui s'appelle `type`. Cet attribut peut avoir soit la valeur `"prof"` soit la valeur `"student"`. Nous supposons que les objets `Session` sont déjà initialisées (c.-à-d., avec `type` initialisé avec `"prof"` ou `"student"`) lors de leur arrivée au `LoadBalancer`.
> - Le `ProfSessionHandler` prendra une session du type `"prof"` pour la traiter, en appelant la méthode `getProfSession()`.
> - Le `StudentSessionHandler` prendra une session du type `"student"` pour la traiter, en appelant la méthode `getStudentSession()`.
> - La taille de l'attribut `buf` (Figure 1, ligne 3) est un nombre pair. Le nombre maximum de places dans l'attribut `buf` est divisé équitablement entre les types de session (`"prof"` et `"student"`).
> - Il faut utiliser des méthodes de synchronisation, car tous les services essayent de manipuler `SessionList`.

La Figure 1 est recopiée dans chaque `SessionList.java` (voir le commentaire en tête pour les deux changements faits pour qu'elle compile).

### II.1

> L'équipe demande votre opinion sur le choix d'implémentation de la synchronisation pour cette application en particulier, soit par moniteurs Java, soit par sémaphores Java. Que répondriez-vous ?

Réponse :

### II.2

> Fournir une implémentation de la classe `SessionList`, dont la synchronisation est faite avec des moniteurs Java.

Réponse dans `moniteur/SessionList.java`. Test : lancer `moniteur/TestSessionList`.

### II.3

> Fournir une implémentation de la classe `SessionList`, dont la synchronisation est faite avec des sémaphores Java.

Réponse dans `semaphores/SessionList.java`. Test : lancer `semaphores/TestSessionList`.

### II.4

> Fournir une implémentation de la classe `SessionList`, dont les services `ProfSessionHandler` et `StudentSessionHandler` peuvent retirer leurs sessions en même temps et sans problème d'exclusion mutuelle **entre les types de services.** Autrement dit, un service `ProfSessionHandler` pourra prendre une session en même temps qu'un service `StudentSessionHandler` sans problème d'exclusion mutuelle entre eux.

Réponse dans `parallele/SessionList.java`. Test : lancer `parallele/TestSessionList`.

Choix faits sur l'énoncé :
