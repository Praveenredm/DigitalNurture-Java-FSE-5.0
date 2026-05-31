class Animal {
    void Sound() {
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal {
    @Override
    void Sound() {
        System.out.println("Bark");
    }
}

public class Inheritance {
    public static void main(String[] args) {

        Animal a = new Animal();
        a.Sound();

        Dog d = new Dog();
        d.Sound();
    }
}