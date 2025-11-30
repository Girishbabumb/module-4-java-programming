class Animal {
    final void display() {
        System.out.println("Animal display method");
    }
}

class Dog extends Animal {
    // void display() { }   // ❌ Error: cannot override final method
}

public class finalmethod {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.display();
    }
}
