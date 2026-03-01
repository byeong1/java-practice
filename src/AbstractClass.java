package src;

enum AnimalType {
    DOG("dog", "meong meong"), CAT("cat", "yaong yaong");

    private String kind;
    private String word;

    AnimalType(String kind, String word) {
        this.kind = kind;
        this.word = word;
    }

    public String getKind() { return kind; }
    public String getWord() { return word; }
}

interface Sayable {
    AnimalType getType();

    default String say() {
        AnimalType animalType = getType();
        
        return animalType.getKind() + " says: " + animalType.getWord();
    }
}

abstract class Animal implements Sayable {
    private AnimalType type;

    protected Animal(AnimalType type) {
        this.type = type;
    }

    public AnimalType getType() {
        return this.type;
    }
}

class Dog extends Animal {
    Dog() {
        super(AnimalType.DOG);
    }
}

class Cat extends Animal {
    Cat() {
        super(AnimalType.CAT);
    }
}

public class AbstractClass {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();

        System.out.println(dog.say());
        System.out.println(cat.say());
    }
}
