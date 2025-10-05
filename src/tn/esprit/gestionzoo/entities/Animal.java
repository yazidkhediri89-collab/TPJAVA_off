package tn.esprit.gestionzoo.entities;

public class Animal {
    public String family;
    public String name;
    public int age;
    public boolean isMammal;

    public Animal() {}


    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        setName(name);
        setAge(age);
        this.isMammal = isMammal;
    }

    @Override
    public String toString() {
        return "tn.esprit.gestionzoo.entities.Animal [Famille=" + family +
                ", Nom=" + name + ", Âge=" + age + ", Mammifère=" + isMammal + "]";
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public String getName() {
        return name;
    }


    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println(" Erreur : le nom de l'animal ne peut pas être vide.");
        }
    }

    public int getAge() {
        return age;
    }


    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println(" Erreur : l'âge de l'animal ne peut pas être négatif.");
        }
    }
}

