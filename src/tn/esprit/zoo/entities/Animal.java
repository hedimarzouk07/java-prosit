package tn.esprit.zoo.entities;

public class Animal {
    private String family ;
    private String name ;
    private int age ;
    private boolean isMammal ;

    public Animal(String family ,String name , int age , boolean isMammal)
    {
        this.family = family ;
        this.name = name ;
        this.age = age ;
        this.isMammal = isMammal ;
    }
    public Animal()
    {

    }
    public String getFamily()
    {
        return family ;
    }
    public void setFamily(String family)
    {
        this.family = family ;
    }

    public void setAge(int a)
    {
        if ( a >= 0 ){
            this.age = a ;}
        else{
            System.out.println("Age cannot be negative") ;
        }}
    public String getName()
    {
        return name ;
    }
    public void setName(String name)
    {
        this.name=name ;
    }
    public int getAge()
    {
        return age ;
    }

    public boolean getIsMammal()
    {
        return isMammal ;
    }
    public void setIsMammal(boolean isMammal)
    {
        this.isMammal = isMammal ;
    }

    @Override
    public String toString()
    {
        return "Animal [ family " + family + " name = " + name +  ", age = " + age + ", isMammal = " + isMammal +" ]" ;
    }




}


