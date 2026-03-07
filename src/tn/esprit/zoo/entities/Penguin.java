package tn.esprit.zoo.entities;

public class Penguin extends Aquatic{
    protected float swimmingDepth ;

    public Penguin()
    {
        super();
    }
    public Penguin(String family , String name, int age, boolean isMammal, String habitat ,float swimmingDepth  ) {
        super(family, name, age, isMammal, habitat);
        this.swimmingDepth = swimmingDepth;

    }
    @Override
    public String toString()
    {
        return super.toString() + "swimming depth: " + swimmingDepth ;
    }
    public void swim()
    {
        System.out.println("this Penguin is swimming");
    }
}


