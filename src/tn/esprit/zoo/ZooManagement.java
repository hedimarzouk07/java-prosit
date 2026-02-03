package tn.esprit.zoo;

public class ZooManagement {

    public static void main(String[] args) {

        Animal lion = new Animal("Felidae", "Simba", 5, true);
        Animal elephant = new Animal("Elephantidae", "Dumbo", 10, true);
        Animal snake = new Animal("Reptile", "Kaa", 3, false);

        Zoo myZoo = new Zoo("Esprit Zoo", "Tunis", 20);

        myZoo.displayZoo();

        System.out.println(myZoo);
        System.out.println(lion);
        System.out.println(elephant);
        System.out.println(snake);
    }
}
