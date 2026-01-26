# ################### #
# JAVA ARENA - README #
# ################### #

# ######################### #
# JAVA ARENA - /!\ Note /!\ #
# ######################### #

- Il est possible qu'il y est une erreur affiché par votre éditeur de code pour chaques packages de chaques fichiers ainsi que quelques imports.

- En réalité, ces erreurs ne sont pas bloquantes pour le bon fonctionnement du jeu, 
il s'agit seulement d'un avertissement disant que lorsque le code est compilé via **javac *.java** les fichiers dans les sous-dossiers sont considérés comme étant à la racine, les packages ne sont donc pas pris en compte. Il faut donc utiliser **> javac Main.java .\menus\*.java .\models\*.java .\utils\*.java**

# Screenshots
- des screenshots du projet sont disponible dans \docs\


# Arborescence

#   Main.java              # Point d'entree de l'application
#   README.md              # Ce fichier
#   savegame.csv           # Sauvegarde par defaut (optionnel)
#   data/
#   ├── monster_names.csv  # Noms de monstres par element
#   └── README.md
#   menus/
#   ├── FightMenu.java     # Menu de combat
#   ├── InventoryMenu.java # Menu d'inventaire
#   ├── MainMenu.java      # Menu principal
#   ├── MonstersMenu.java  # Menu de gestion d'equipe
#   ├── PlayerMenu.java    # Menu joueur
#   ├── SaveMenu.java      # Menu de sauvegarde
#   ├── StoreMenu.java     # Boutique
#   └── README.md
#   models/
#   ├── Inventory.java     # Inventaire et consommation d'objets
#   ├── Monsters.java      # Modele de base de monstre
#   ├── Player.java        # Donnees et equipe du joueur
#   ├── FireMonster.java   # Monstre type feu
#   ├── WaterMonster.java  # Monstre type eau
#   ├── PlantMonster.java  # Monstre type plante
#   └── README.md
#   utils/
#   ├── MonsterNameLoader.java # Chargement des noms de monstres
#   ├── SaveManager.java       # Gestion des sauvegardes
#   └── README.md



# ###################### #
# JAVA ARENA - Lancement #
# ###################### #


# Le lancement se fait en lançant Main.java via la commande "> java Main.java" puisque Main.java appelle DisplayMainMenu() depuis le fichier \menus\MainMenu.java
# Les fichiers .class ont volontairement été ignoré dans le repo github par soucis de 



# ################################ #
# JAVA ARENA - Guide d'utilisation #
# ################################ #


# A. Le Bestiaire & Les Combats

1. Le jeu comporte plusieurs espèces de monstres, chacune liée à un élément
    (Feu, Eau, Plante).

2. Chaque monstre possède des caractéristiques propres : Nom, Points de Vie (PV)
    actuels, PV Max, et Puissance d'attaque.

3. Le système de combat respecte une mécanique de "Pierre-Feuille-Ciseaux" :
    ○ L'Eau est efficace contre le Feu.
    ○ Le Feu est efficace contre la Plante.
    ○ La Plante est efficace contre l'Eau.
    ○ Une attaque efficace inflige le double des dégâts normaux.

4. Un monstre dont les PV tombent à 0 est considéré comme KO. Il ne peut plus ni
    attaquer, ni être attaqué (donc changement de monstre ou potion obligatoire).


# B. Le Dresseur (Joueur)

1. Le joueur possède une équipe à qui il peut donner un nom depuis le menu de son équipe. Elle contient
    3 monstres sélectionnés aléatoirement lors de la création de l’équipe.

2. Le joueur possède un inventaire contenant des consommables (ex: Potions de soin,
    résurrection et outils de capture).

3. Le joueur possède des crédits (qu’ils gagnent en tuant des monstres)

4. Le joueur peut :
    ○ Lancer un combat contre un monstre aléatoire.
    ○ Utiliser un objet de son inventaire sur un de ses monstres.
    ○ Sauvegarder sa progression.

# C. Interface Utilisateur
- Le programme est utilisable via la console. Un menu principal permet de :

1. Commencer une nouvelle partie ou Charger une partie existante (lorsque le joeur fait une nouvelle partie,
    il déclenche une sélection aléatoire de ses 3 monstres). S'il fait une nouvelle partie, il écrase l’ancienne sauvegarde.

2. Afficher l'état de l'équipe (PV restants par monstres).

3. Boutique pour acheter potions et outils capture.

4. Lancer des actions (Menu “Mon joueur” ou “Mon équipe”, Quitter avec possibilité de
    sauvegarder).

![Apercu du jeu](docs/Untitled-2026-01-09-0900.png)



# ################################ #
# JAVA ARENA - Fonctionalité clées #
# ################################ #

- Création d'un équipe de 3 monstres aléatoires lors d'une nouvelle partie.
- Création d'une nouvelle partie par défaut au lancement du jeu.
- Combats tour par tour avec calcul de dégâts par élément (feu/eau/plante) et effet x2
- Capture : réussite automatique si le monstre ennemi est <=30% PV, impossible à ≥30%.
- Inventaire : potions de soin, résurrection et objets de capture, consommation en combat et hors combat (soin/resurection uniquement).
- Équipe : gestion de 3+ monstres, possiblité de renommer l'équipe via le menu d'équipe, changement de monstre actif en combat.
- Boutique : achat de potions et objets de capture avec crédits gagnés en combat.
- Sauvegarde/Chargement : lecture/écriture CSV via SaveManager pour le joueur, l’inventaire et l’équipe.

# Admin Door : Il existe la possibilité d'accéder à un menu secret en entrant "99" dans le menu principal, cela ouvrira le menu admin qui permet plusieurs actions dédié au débug.



# #################### #
# JAVA ARENA - Support #
# #################### #

- Tous les dossiers contiennent chacun un README.md contenenant une arborescence et quelques explications si nécessaire.
# Le Projet - JAVA ARENA - est disponible sur le repositoire GitHub : https://github.com/CyrilMaz/-POO_Projet_Seance_7.git



# ################### #
# JAVA ARENA - Crédit #
# ################### #

# Jeu développé par Cyril Mazauric dans le cadre d'un exercice pédagogique sur l'apprentissage de la POO.