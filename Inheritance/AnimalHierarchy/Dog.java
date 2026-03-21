package gla.com.AnimalHierarchy;

public class Dog extends Animal {

    Dog(String name, int age)
    {
        super(name,age);
    }
    public void makesound()
    {
        System.out.println(name + " says: Woof!");
        System.out.println("Age of " + name + " is: " + age);
    }
}
