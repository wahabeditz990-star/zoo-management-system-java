abstract class Animal {
    String name;
    int age;
    String species;
    String dietType;
    public void makeSound(String sound) {
        System.out.println(sound);
    }
    public void eat(String eat) {
        System.out.println("Eating" + eat);
    }
    public void sleep(int n) {
        System.out.println(("Number of hours" + n));
    }
    public void info() {
        System.out.println("their name is: " + this.name);
        System.out.println("their age is: " + this.age);
        System.out.println("their specie is: " + this.species);
        System.out.println("their dietType is: " + this.dietType);
    }

}

class Lion extends Animal {
    public void makeSound(String sound) {
        System.out.println(("Lion sound is: " + sound));
    }
    public void eat(String eat) {
        System.out.println("Lion eats: " + eat);
    }
}

class Elephant extends Animal {
    public void makeSound(String sound) {
        System.out.println(("Elephant sound is: " + sound));
    }
    public void eat(String eat) {
        System.out.println("Elephant eats: " + eat);
    }
}

class Monkey extends Animal {
    public void makeSound(String sound) {
        System.out.println(("Monkey sound is: " + sound));
    }
    public void eat(String eat) {
        System.out.println("Monkey eats: " + eat);
    }
}

public class ZooManagementSystem {
    public static void main(String[] args) {
        Lion l1 = new Lion();
        l1.name = "lion";
        l1.age = 15;
        l1.species = "Panthera Leo";
        l1.dietType = "carnivores";
        l1.makeSound("Roar");
        l1.eat("Meat");
        l1.info();

        Elephant e1 = new Elephant();
        e1.name = "Elephant";
        e1.age = 70;
        e1.species = "African Savanna";
        e1.dietType = "Herbivores";
        e1.makeSound("trumpet");
        e1.eat("fruits");
        e1.info();

        Monkey m1 = new Monkey();
        m1.name = "Monkey";
        m1.age = 20;
        m1.species = "baboons";
        m1.dietType = "Herbivores";
        m1.makeSound("hooting");
        m1.eat("fruits");
        m1.info();
    }
}