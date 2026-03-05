package tn.esprit.zoo.main;

import tn.esprit.zoo.entities.Zoo;
import tn.esprit.zoo.entities.Animal;


public class ZooManagement
{

    public static void main(String[] args)
    {
        Animal lion = new Animal();
        lion.setName("Leo");
        lion.setAge(-10);
        lion.setFamily("aaa");
        lion.setIsMammal(true);

        Animal cat = new Animal();
        cat.setName("cat");
        cat.setAge(10);
        cat.setFamily("aaa");
        cat.setIsMammal(true);

        Zoo belveder = new Zoo("hedi", "tunis");
        Zoo belveder2 = new Zoo("aziz", "ezzahra");


        Animal chat = new Animal("chat", "aziz", 10, true);
        boolean b = belveder.addAnimal(chat);

        boolean a = belveder.addAnimal(lion);
        boolean c = belveder.addAnimal(cat);
        boolean q = belveder2.addAnimal(lion);

        if (a)
        {
            System.out.println("lion ajouté avec succes");
        }
        else {
            System.out.println("le tableau est pelein");
        }

        int f = belveder.searchAnimal(lion) ;
        if (f != -1 )
        {
            System.out.println(f);
        }
        else
        {
            System.out.println("il existe pas ");

        }

        belveder.remove(cat );
        System.out.println(belveder);

        if (belveder.isFull())
            System.out.println("belveder is full");
        else
            System.out.println("belveder is not full");

        Zoo g = Zoo.copareZoo(belveder, belveder2);

        if (g != null)
            System.out.println(g.getName() + " a le plus d'annimeaux" );
        else   System.out.println("les deux ont le meme nombre d'annimeaux");



    }



}
