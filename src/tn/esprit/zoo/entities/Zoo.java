package tn.esprit.zoo.entities;

public class Zoo {
    private tn.esprit.zoo.entities.Animal[] Animals;
    private String name;
    private String city;
    private final static int nbrCages = 20;
    private int cac;

    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.Animals = new tn.esprit.zoo.entities.Animal[25];
        this.cac = 0;
    }

    public Zoo() {
        this.Animals = new tn.esprit.zoo.entities.Animal[25];
        this.cac = 0;

    }

    public String getName() {
        return name;
    }

    public void displayzoo() {
        System.out.println("le zoo: ");
        System.out.println("name: " + this.name);
        System.out.println("city: " + this.city);
        System.out.println("nombre de cages: " + this.nbrCages);
        System.out.println("current animal count: " + this.cac);
        for (tn.esprit.zoo.entities.Animal a : Animals) {
            if (a != null)
                System.out.println(a);
        }

    }

    public boolean addAnimal(tn.esprit.zoo.entities.Animal a) {
        if (!isFull() )
        {
            for(tn.esprit.zoo.entities.Animal an : Animals)
            {
                if (searchAnimal(a) !=-1)
                    return false ;
            }
            Animals[cac] = a;
            cac++;
            return true;
        }
        return false ;

    }

    public void setName(String n)
    {
        if (n != null && !n.isEmpty() )
            this.name= n ;
        else
            System.out.println("le nom de doit pas etre vide") ;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Zoo: name: ").append(name)
                .append(", city: ").append(city)
                .append(", nombre de cages: ").append(nbrCages)
                .append(", current number: ").append(cac)
                .append("\nAnimals:\n");
        for (tn.esprit.zoo.entities.Animal a : Animals) {
            {
                if (a != null)
                {
                    sb.append(a.toString()).append("\n");
                }

            }

        }
        return sb.toString() ;
    }

    public int searchAnimal(tn.esprit.zoo.entities.Animal an)
    {
        for (int i = 0 ; i < cac ; i++)
        {
            if (an.getName().equals(Animals[i].getName()))
            {
                return i ;
            }
        }
        return -1 ;
    }

    public boolean remove(tn.esprit.zoo.entities.Animal a)
    {
        int b= searchAnimal(a);
        if (b != -1 )
        {
            for (int i = b ; i< cac ; i++ )
            {
                Animals[i] = Animals[i+1];
            }

            Animals[cac-1]=null ;
            cac-- ;
            return true;
        }
        return false ;

    }

    public boolean isFull()
    {
        if (cac >= Animals.length)
            return true;
        else
            return false;
    }
    public int getCac()
    {
        return cac ;
    }
    public static Zoo copareZoo(Zoo z1 , Zoo z2 )
    {
        if (z1.getCac() > z2.getCac() )
            return z1 ;
        else if (z1.getCac() < z2.getCac())
            return z2;
        return null ;
    }



}
