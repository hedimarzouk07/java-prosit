package tn.esprit.zoo.main;
import tn.esprit.zoo.exceptions.ZooFullException;
import tn.esprit.zoo.exceptions.InvalidAgeException;
import tn.esprit.zoo.entities.*;


public class ZooManagement
{

    public static void main(String[] args)
    {
        Zoo belveder = new Zoo("hedi", "tunis");

// ⚠️ tester différents cas
        Animal a1 = new Animal("lion", "leo", 5, true);   // valide
        Animal a2 = new Animal("lion", "bad", -3, true);  // age invalide
        Animal a3 = new Animal("cat", "mimi", 2, true);
        Animal a4 = new Animal("dog", "rex", 4, true);    // dépasse capacité

        Animal[] animaux = {a1, a2, a3, a4};

        for (Animal a : animaux) {
            try {
                belveder.addAnimal(a);
                System.out.println("Animal ajouté: " + a.getName());
            } catch (InvalidAgeException e) {
                System.out.println("Erreur: " + e.getMessage());
            } catch (ZooFullException e) {
                System.out.println("Erreur: " + e.getMessage());
            }

            // ✅ toujours afficher le nombre
            System.out.println("Nombre actuel: " + belveder.getCac());
        }



    }





}
