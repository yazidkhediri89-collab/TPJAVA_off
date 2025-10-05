package tn.esprit.gestionzoo.entities;

public class Zoo {
    final int NBR_CAGES = 25;   // constante
    Animal[] animals;
    public String name;
    public String city;
    int animalCount; // compteur d’animaux

    public Zoo() {}


    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.animals = new Animal[NBR_CAGES];
    }

    public void displayZoo() {
        System.out.println("tn.esprit.gestionzoo.entities.Zoo : " + name + ", Ville : " + city + ", Cages : " + NBR_CAGES);
    }

    @Override
    public String toString() {
        return "tn.esprit.gestionzoo.entities.Zoo [Nom=" + name + ", Ville=" + city + ", Cages=" + NBR_CAGES + "]";
    }

    // ✅ Instruction 17 : Modifier addAnimal pour utiliser isZooFull()
    public boolean addAnimal(Animal animal) {
        // Vérifier si le zoo est plein avant d’ajouter
        if (isZooFull()) {
            System.out.println("Le zoo est plein, impossible d'ajouter l'animal.");
            return false;
        }

        // Vérifie si l’animal existe déjà
        if (searchAnimal(animal) != -1) {
            System.out.println("Cet animal existe déjà dans le zoo.");
            return false;
        }

        // Ajout de l’animal
        animals[animalCount] = animal;
        animalCount++;
        System.out.println("Animal ajouté avec succès : " + animal.getName());
        return true;
    }

    // ✅ Afficher les animaux
    public void displayAnimals() {
        System.out.println("Liste des animaux dans le zoo " + name + ":");
        for (int i = 0; i < animalCount; i++) {
            System.out.println(animals[i]);
        }
    }

    // ✅ Recherche d’un animal
    public int searchAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].equals(animal)) {
                return i;
            }
        }
        return -1;
    }

    // ✅ Suppression d’un animal
    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) {
            System.out.println("tn.esprit.gestionzoo.entities.Animal introuvable.");
            return false;
        }

        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }

        animals[animalCount - 1] = null;
        animalCount--;
        System.out.println("Animal supprimé avec succès : " + animal.getName());
        return true;
    }

    // ✅ Vérifier si le zoo est plein
    public boolean isZooFull() {
        return animalCount >= NBR_CAGES;
    }

    // ✅ Comparer deux zoos
    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.animalCount > z2.animalCount)
            return z1;
        else if (z2.animalCount > z1.animalCount)
            return z2;
        else
            return null; // identiques
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null) {
            this.name = name;
        } else {
            System.out.println("Erreur : le nom du zoo ne peut pas être vide.");
        }
    }
}
