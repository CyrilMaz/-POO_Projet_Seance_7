# ################### #
# JAVA ARENA - README #
# ################### #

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

# Pour se déplacer entre les menus il suffit de rentrer dans le terminal le némuro associé à l'action affiché dans la liste d'action du dernier menu. Voici un schema des menus, des liens et des actions possibles : 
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

# Le Projet - JAVA ARENA - est disponible sur le repositoire GitHub : https://github.com/CyrilMaz/-POO_Projet_Seance_7.git



# ################### #
# JAVA ARENA - Crédit #
# ################### #

# Jeu développé par Cyril Mazauric dans le cadre d'un exercice pédagogique sur l'apprentissage de la POO.
