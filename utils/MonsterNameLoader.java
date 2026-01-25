/*####################################################################################
  # JAVA ARENA - Fichier MonsterNameLoader : charge les noms de monstres depuis CSV  #
  ####################################################################################*/
package utils;

import models.Monsters;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MonsterNameLoader {
    private static List<String> fireNames = new ArrayList<>();
    private static List<String> waterNames = new ArrayList<>();
    private static List<String> plantNames = new ArrayList<>();
    private static boolean loaded = false;
    private static final Random RNG = new Random();

    // Charger les noms depuis le fichier CSV
    public static void loadNames() {
        if (loaded) return;
        
        try (BufferedReader br = new BufferedReader(new FileReader("data/monster_names.csv"))) {
            String line;
            boolean firstLine = true;
            
            while ((line = br.readLine()) != null) {
                // Ignorer la première ligne (en-têtes)
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    fireNames.add(parts[0].trim());
                    waterNames.add(parts[1].trim());
                    plantNames.add(parts[2].trim());
                }
            }
            loaded = true;
        } catch (IOException e) {
            System.out.println("Erreur lors du chargement des noms de monstres: " + e.getMessage());
            // Noms par défaut si le fichier n'est pas trouvé
            fireNames.add("Monstre Feu");
            waterNames.add("Monstre Eau");
            plantNames.add("Monstre Plante");
            loaded = true;
        }
    }

    // Obtenir un nom aléatoire selon l'élément
    public static String getRandomName(Monsters.Element element) {
        loadNames();
        
        List<String> names;
        switch (element) {
            case FEU:
                names = fireNames;
                break;
            case EAU:
                names = waterNames;
                break;
            case PLANTE:
                names = plantNames;
                break;
            default:
                return "Monstre";
        }
        
        if (names.isEmpty()) {
            return "Monstre " + element.toString();
        }
        
        return names.get(RNG.nextInt(names.size()));
    }
}
