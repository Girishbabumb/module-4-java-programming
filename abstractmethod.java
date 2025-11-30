abstract class Animal {
    // abstract method
    abstract void sound();

    // normal method
    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class Dog extends Animal {
    // providing implementation of abstract method
    void sound() {
        System.out.println("Dog barks");
    }
}

public class abstractmethod {
    public static void main(String[] args) {
        // Animal a = new Animal();  // ❌ cannot create object of abstract class
        
        Dog d = new Dog();
        d.sound();  // overridden method
        d.sleep();  // normal method from parent class
    }
}
