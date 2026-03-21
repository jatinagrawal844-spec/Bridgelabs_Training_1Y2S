package gla.com.AnimalHierarchy;

public class Bird extends Animal{

    Bird(String name, int age)
    {
        super(name,age);
    }

    @Override
    public void makesound() {
        System.out.println(name + " says: Tweet!");
        System.out.println("Age of " + name + " is: " + age);
    }
}
