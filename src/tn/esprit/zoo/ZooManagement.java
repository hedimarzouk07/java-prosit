package tn.esprit.zoo;

public class ZooManagement {

    public static void main(String[] args) {

        Animal lion = new Animal("Felidae", "Simba", 5, true);
        Animal elephant = new Animal("Elephantidae", "Dumbo", 10, true);
        Animal snake = new Animal("Reptile", "Kaa", 3, false);
        Animal lionCopy = new Animal("Felidae", "Simba", 5, true);

        Zoo zoo1 = new Zoo("Esprit Zoo", "Tunis", 3);
        Zoo zoo2 = new Zoo("Africa Zoo", "Sousse", 5);

        // ajout
        System.out.println(zoo1.addAnimal(lion));
        System.out.println(zoo1.addAnimal(elephant));
        System.out.println(zoo1.addAnimal(snake));

        // dpassement de capacité
        System.out.println(zoo1.addAnimal(lionCopy));

        // Affichage
        zoo1.displayAnimals();

        // Recherche
        System.out.println("Index Simba: " + zoo1.searchAnimal("Simba"));
        System.out.println("Index inconnu: " + zoo1.searchAnimal("Tiger"));

        // Suppression
        zoo1.removeAnimal(elephant);
        zoo1.displayAnimals();

        // Comparaison
        zoo2.addAnimal(lion);
        Zoo bigger = Zoo.compareZoos(zoo1, zoo2);
        System.out.println("Zoo avec plus d'animaux: " + bigger);
    }
}
