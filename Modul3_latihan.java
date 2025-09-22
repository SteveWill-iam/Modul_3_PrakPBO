
enum Status {
    ALIVE, DEAD
}

enum Gender {
    MALE, FEMALE
}

abstract class Animal {

    protected String name;
    protected int age;
    protected String food;
    protected Gender gender;
    protected Status status;

    public Animal(String name, int age, String food, Gender gender, Status status) {
        this.name = name;
        this.age = age;
        this.food = food;
        this.gender = gender;
        this.status = status;
    }

    public abstract String printSound();

    public boolean isAlive() {
        return status == Status.ALIVE;
    }   

    public abstract String move();
    public abstract String move(int distance);

    public String printData() {
        return "Name: " + name
                + ", Age: " + age
                + ", Food: " + food
                + ", Gender: " + gender
                + ", Status: " + status;
    }
}

class Cat extends Animal {

    public Cat(String name, int age, String food, Gender gender, Status status) {
        super(name, age, food, gender, status);
    }

    @Override
    public String printSound() {
        return "Meow!";
    }

    @Override
    public String move() {
        return name + " the Cat is walking.";
    }

    @Override
    public String move(int distance) {
        return name + " the Cat moved " + distance + " meters.";
    }

    @Override
    public String printData() {
        return "[Cat] " + super.printData();
    }
}

class Dog extends Animal {

    public Dog(String name, int age, String food, Gender gender, Status status) {
        super(name, age, food, gender, status);
    }

    @Override
    public String printSound() {
        return "Woof!";
    }

    @Override
    public String move() {
        return name + " the Dog is walking.";
    }

    @Override
    public String move(int distance) {
        return name + " the Dog moved " + distance + " meters.";
    }

    @Override
    public String printData() {
        return "[Dog] " + super.printData();
    }
}

class Duck extends Animal {

    public Duck(String name, int age, String food, Gender gender, Status status) {
        super(name, age, food, gender, status);
    }

    @Override
    public String printSound() {
        return "Quack!";
    }

    @Override
    public String move() {
        return name + " the Duck is walking.";
    }

    @Override
    public String move(int distance) {
        return name + " the Duck moved " + distance + " meters.";
    }

    @Override
    public String printData() {
        return "[Duck] " + super.printData();
    }
}

class Horse extends Animal {

    public Horse(String name, int age, String food, Gender gender, Status status) {
        super(name, age, food, gender, status);
    }

    @Override
    public String printSound() {
        return "Neigh!";
    }

    @Override
    public String move() {
        return name + " the Honse is walking.";
    }

    @Override
    public String move(int distance) {
        return name + " the Honse moved " + distance + " meters.";
    }

    @Override
    public String printData() {
        return "[Horse] " + super.printData();
    }
}

public class Modul3_latihan {

    public static void main(String[] args) {
        Animal cat = new Cat("Whiskers", 3, "Cat Food", Gender.FEMALE, Status.DEAD);
        Animal dog = new Dog("Wolfie", 5, "Dawg Food", Gender.MALE, Status.ALIVE);
        Animal duck = new Duck("McQuack", 3, "Fruits", Gender.MALE, Status.ALIVE);
        Animal horse = new Horse("GoldShip", 6, "Premium Grass", Gender.FEMALE, Status.DEAD);

        System.out.println(cat.printData());
        System.out.println("Sound: " + cat.printSound());
        System.out.println("Status: " + (cat.isAlive() ? "Alive" : "Dead"));
        System.out.println(cat.move());
        System.out.println(cat.move(5));

        System.out.println("______________________________");
        System.out.println(dog.printData());
        System.out.println("Sound: " + dog.printSound());
        System.out.println("Status: " + (dog.isAlive() ? "Alive" : "Dead"));
        System.out.println(dog.move());
        System.out.println(dog.move(5));

        System.out.println("______________________________");
        System.out.println(duck.printData());
        System.out.println("Sound: " + duck.printSound());
        System.out.println("Status: " + (duck.isAlive() ? "Alive" : "Dead"));
        System.out.println(duck.move());
        System.out.println(duck.move(5));

        System.out.println("______________________________");
        System.out.println(horse.printData());
        System.out.println("Sound: " + horse.printSound());
        System.out.println("Status: " + (horse.isAlive() ? "Alive" : "Dead"));
        System.out.println(horse.move());
        System.out.println(horse.move(5));

    }
}
