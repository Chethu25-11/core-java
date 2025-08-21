// Parent class (Base class / Superclass)
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Child class (Derived class / Subclass)
class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}

// Main class
public class InheritanceExample {
    public static void main(String[] args) {
        // Create object of Dog
        Dog d = new Dog();

        // Dog can use both its own method and inherited method
        d.eat();   // from Animal class
        d.bark();  // from Dog class
    }
}
