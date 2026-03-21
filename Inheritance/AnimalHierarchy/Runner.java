package gla.com.AnimalHierarchy;

public class Runner {
    public static void main(String[] args) {
        Animal dog = new Dog("Buddy",3);
        Animal cat = new Cat("Tommy",2);
        Animal bird = new Bird("tweety",1);

        dog.makesound();
        cat.makesound();
        bird.makesound();
    }
}
