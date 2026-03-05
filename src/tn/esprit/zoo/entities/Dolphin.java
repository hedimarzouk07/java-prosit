package tn.esprit.zoo.entities;

public class Dolphin extends Aquatic{
    protected float swimmingSpeed ;

    public Dolphin()
    {
        super();
    }
    public Dolphin(String family , String name, int age, boolean isMammal, String habitat ,float swimmingSpeed  ) {
        super(family, name, age, isMammal, habitat);
        this.swimmingSpeed = swimmingSpeed;

    }

    public void setSD(float a)
    {
        this.swimmingSpeed = a ;
    }

    @Override
    public String toString()
    {
        return super.toString() + "Speedswiming : " + swimmingSpeed ;
    }
    @Override
    public void swim()
    {
        System.out.println("this Dolphin is swimming");
    }
}
