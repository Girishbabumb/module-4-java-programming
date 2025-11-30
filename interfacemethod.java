interface Animal {
    void sound();  // abstract method
}

class Dog implements Animal {
    public void sound() {
        System.out.println("Dog barks");
    }
}

public class interfacemethod {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
    }
}
