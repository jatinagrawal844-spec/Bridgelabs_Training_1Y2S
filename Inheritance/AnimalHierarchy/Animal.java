package gla.com.AnimalHierarchy;

public class Animal {
    String name;
    int age;

    Animal(String name, int age)
    {
        this.name = name;
        this.age = age;
    }
    public void makesound()
    {
        System.out.println("Animal makes a sound");
    }

}
