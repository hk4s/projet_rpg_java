[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/aDdpYuGu)
## Exercice M4 : Modularisation et Méthodes - Simulation de combat RPG

NOTE 1 : **L'intégralité du code source doit être écrit dans le fichier** `src/RPG.java`.

NOTE 2 : L'énoncé est identique à celui donné sur le site support.

NOTE 3 : il n'est pas nécessaire de terminer complètement. L'important est que vous continuiez le travail commencé en TD de vous-mêmes, en utilisant internet et l'IA éventuellement pour vous aider à répondre à des questions techniques, **mais pas pour écrire le code à votre place**.

L'objectif de cet exercice est d'élaborer progressivement un programme de simulation de combat entre deux personnages de RPG.

### 1 - Définition et appel d'une méthode simple

Définissez une méthode qui affiche un message d'accueil : « Bienvenue ! ». Appelez cette méthode dans la méthode `main` et testez votre programme.

### 2 - Méthode avec paramètre

Définissez une méthode qui affiche le nom d'un combattant passé en paramètre. Appelez cette méthode dans la méthode `main` (à la suite de la précédente).

### 3 - Caractéristiques d'un combattant

Définissez une méthode qui affiche les caractéristiques d'un combattant. Ces caractéristiques sont les suivantes :

- nom
- force
- agilité
- points de vie

Vous définirez vous-mêmes les valeurs pour ces caractéristiques. Appelez la méthode dans la méthode `main` pour la tester.

### 4 - Dommages aléatoires

Définissez une méthode qui renvoie un dommage infligé par un combattant à un autre combattant. Pour l'instant, le score est calculé comme ceci : un nombre aléatoire entre 50 et 100. Testez votre méthode en affichant le dommage infligé.

### 5 - Dommages prenant en compte les combattants

Définissez une méthode qui renvoie les dommages infligés par un combattant à un autre combattant. Cette fois, la méthode va prendre en compte les caractéristiques du combattant :

- utiliser la force du combattant pour calculer une base de dommages (la moitié de la force)
- utiliser l'agilité du combattant pour déterminer des dommages supplémentaires (un entier aléatoire entre 0 et l'agilité du combattant)

### 6 - Dommages restreints par l'agilité de l'adversaire

Vous définirez maintenant deux combattants dans la méthode `main`, avec des caractéristiques différentes mais équilibrées. Puis vous modifierez la méthode précédente en prenant en compte l'agilité de l'adversaire :

- utiliser l'agilité de l'adversaire pour déterminer une réduction des dommages (un entier aléatoire entre 0 et l'agilité de l'adversaire)

### 7 - Combat complet

Simulez un combat entre deux combattants jusqu'à ce que l'un des deux meurt. Vous définirez pour cela une méthode dédiée qui va elle-même utiliser la méthode définie précédemment. Vous afficherez des détails sur chacun des tours du combat et indiquerez qui a gagné à la fin.

### 8 - Bug ?

Votre programme prend-il bien en compte le fait que, lors d'un tour de combat, un combattant qui vient de mourir ne peut plus infliger de dommage à son adversaire dans le même tour ? Sinon, corrigez le bug.

### 9 - Qui commence ?

Actuellement, c'est sûrement le premier combattant défini qui commence toujours à frapper le premier dans votre programme. Ajoutez une fonctionnalité permettant de déterminer qui commence en fonction des caractéristiques des combattants (par exemple, l'agilité supérieure est avantagée) et, éventuellement, d'un caractère aléatoire.

### 10 - Évolutions ?

Quelles évolutions pourriez-vous apporter à cette simulation ? Des armes offensives/défensives ? Des sorts ? Des décisions prises en cours de combats par interaction avec les utilisateurs ? Analysez la façon dont cela pourrait être implémenté et essayez d'incorporer vos idées à votre programme.
