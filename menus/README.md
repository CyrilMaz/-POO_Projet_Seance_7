# #################### #
# JAVA ARENA - \Menus\ #
# #################### #

# Arborescence

#   menus/ 
#   ├── FightMenu.java      # Gestionnaire du menu de combat et de toute la logique de combat
#   ├── InventoryMenu.java  # Gestionnaire du menu d'inventaire et de la logique d'affichage et de consomation des objets
#   ├── MainMenu.java       # Gestionnaire du menu principal
#   ├── MonstersMenu.java   # Gestionnaire du menu d'équipe du joueur et de la logique pour renommer celle-ci
#   ├── PlayerMenu.java     # Gestionnaire du menu du joueur
#   ├── README.md           # \
#   ├── SaveMenu.java       # Gestionnaire du menu de sauvegarde, de la logique de sauvegarde
#   └── StoreMenu.java      # Gestionnaire du menu de la boutique, et de la logique d'achat



# Le Bestiaire & Les Combats

1. Le jeu doit comporter plusieurs espèces de monstres, chacune liée à un élément
    (Feu, Eau, Plante).

2. Chaque monstre possède des caractéristiques propres : Nom, Points de Vie (PV)
    actuels, PV Max, et Puissance d'attaque.

3. Le système de combat doit respecter une mécanique de "Pierre-Feuille-Ciseaux" :
    ○ L'Eau est efficace contre le Feu.
    ○ Le Feu est efficace contre la Plante.
    ○ La Plante est efficace contre l'Eau.
    ○ Une attaque efficace doit infliger le double des dégâts normaux.

4. Un monstre dont les PV tombent à 0 est considéré comme KO. Il ne peut plus ni
    attaquer, ni être attaqué (donc changement de monstre ou potion obligatoire).