package tn.esprit.zoo;

public class Zoo {

    private static final int MAX_CAGES = 25;

    private final Animal[] animals;
    private final String name;
    private final String city;
    private final int nbrCages;
    private int nbrAnimals;

    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        this.nbrCages = Math.min(nbrCages, MAX_CAGES);
        this.animals = new Animal[this.nbrCages]; // tableau ajusté à nbrCages
        this.nbrAnimals = 0;
    }

    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            return false;
        }
        if (searchAnimal(animal.getName()) != -1) {
            return false;
        }
        animals[nbrAnimals++] = animal;
        return true;
    }

    public void displayAnimals() {
        if (nbrAnimals == 0) {
            System.out.println("Aucun animal dans le zoo.");
            return;
        }
        for (int i = 0; i < nbrAnimals; i++) {
            System.out.println(animals[i]);
        }
    }

    public int searchAnimal(String name) {
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].getName().equalsIgnoreCase(name)) { // recherche insensible à la casse
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal.getName());
        if (index == -1) return false;
        for (int i = index; i < nbrAnimals - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[--nbrAnimals] = null;
        return true;
    }

    public boolean isZooFull() {
        return nbrAnimals >= nbrCages;
    }

    public static Zoo compareZoos(Zoo z1, Zoo z2) {
        if (z1.nbrAnimals > z2.nbrAnimals) return z1;
        else if (z1.nbrAnimals < z2.nbrAnimals) return z2;
        else return null; // égalité
    }

    public void displayZoo() {
        System.out.println("Zoo name: " + name);
        System.out.println("City: " + city);
        System.out.println("Number of cages: " + nbrCages);
        System.out.println("Number of animals: " + nbrAnimals);
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getNbrCages() {
        return nbrCages;
    }

    public int getNbrAnimals() {
        return nbrAnimals;
    }

    @Override
    public String toString() {
        return "Zoo{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrCages=" + nbrCages +
                ", nbrAnimals=" + nbrAnimals +
                '}';
    }
}
