package gla.com.AnimalHierarchy;

public class Cat extends Animal{

    Cat(String name, int age)
    {
        super(name,age);
    }

    @Override
    public void makesound() {
        System.out.println(name + " says: Meow!");
        System.out.println("Age of " + name + " is: " + age);

    }
}
