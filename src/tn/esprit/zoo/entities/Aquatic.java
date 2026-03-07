package tn.esprit.zoo.entities;

public abstract class Aquatic extends Animal
{
    protected String habitat ;
    public Aquatic()
    {
        super();
    }

    public Aquatic(String family , String name, int age, boolean isMammal, String habitat ){
        super(family,name,age,isMammal);
        this.habitat=habitat;
    }
    public void setHabitat(String h)
    {
        this.habitat = h ;
    }

    public boolean getIsMammal() {
        return super.getIsMammal();
    }

    @Override
    public String toString()
    {
        return super.toString() + " ,habitat "  + habitat ;
    }

    public abstract void swim() ;

    @Override
    public boolean equals(Object obj)
    {
        if(this == obj) return true ;
        if (obj == null || getClass()!= obj.getClass() ) return false ;
        Aquatic a = (Aquatic) obj ;
        return name.equals(a.name) && (age == a.age) && habitat.equals(a.habitat);
    }

}

