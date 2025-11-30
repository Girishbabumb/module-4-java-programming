class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    // Overriding the parent class method
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class methodoverriding {
    public static void main(String[] args) {
        Animal a = new Animal();
        a.sound();   // calls Animal's sound()

        Dog d = new Dog();
        d.sound();   // calls Dog's overridden sound()

        // Polymorphism (important for overriding)
        Animal obj = new Dog();
        obj.sound(); // calls Dog's overridden method
    }
}
