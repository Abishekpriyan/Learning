/* Hierarchical Inheritance
         One parent → multiple children. */

class Animal2 {
    void eat() {
        System.out.println("Animal eats");
    }
}

class Dog2 extends Animal2 {
    void bark() {
        System.out.println("Dog barks");
    }
}

class Cat2 extends Animal2 {
    void meow() {
        System.out.println("Cat meows");
    }
}

public class HierarchicalInheritanceDemo {
    public static void main(String[] args) {
        Dog2 d = new Dog2();
        Cat2 c = new Cat2();

        d.eat();
        d.bark();

        c.eat();
        c.meow();
    }
}