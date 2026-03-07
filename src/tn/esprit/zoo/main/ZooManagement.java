package tn.esprit.zoo.main;

import tn.esprit.zoo.entities.*;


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

        boolean j = belveder.remove(cat );
        System.out.println(belveder);

        if (belveder.isFull())
            System.out.println("belveder is full");
        else
            System.out.println("belveder is not full");

        Zoo g = Zoo.copareZoo(belveder, belveder2);

        if (g != null)
            System.out.println(g.getName() + " a le plus d'annimeaux" );
        else   System.out.println("les deux ont le meme nombre d'annimeaux");


        Dolphin d1 = new Dolphin();
        d1.setName("dddd");
        d1.setAge(5);
        d1.setFamily("a");
        d1.setIsMammal(false);
        d1.setHabitat("mer");
        d1.setSD(1.5f);


        Penguin p1 = new Penguin("pppp" ,"a", 5 , false, "mer" , 100) ;
        Penguin p2 = new Penguin("pppp" ,"a", 5 , false,"mer",10 ) ;
        Penguin p3 = new Penguin("pppp" ,"a", 5 , false,"mer",100000 ) ;
        Penguin p4 = new Penguin("pppp" ,"a", 5 , false,"mer",100000 ) ;


        Terrestrial t1 = new Terrestrial("pppp" ,"a", 5 , false, 4) ;

        System.out.println(d1);
        System.out.println(p1);
        System.out.println(t1);
        System.out.println(p2);

        d1.swim();
        p1.swim();
        p1.swim();

        belveder.addAcuatic(p1);
        belveder.addAcuatic(p2);
        belveder.addAcuatic(p4);
        belveder.addAcuatic(d1);
        belveder.displayzoo();


        float s = belveder.maxDepth() ;
        System.out.println("max = " + s) ;

        belveder.displayN();

        boolean e = p3.equals(p4) ;
        if (e) System.out.println("oui c'est egale");











    }





}
