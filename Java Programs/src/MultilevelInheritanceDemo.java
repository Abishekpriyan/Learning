/*  Multilevel Inheritance
          Grandparent → Parent → Child. */

class Animal1 {
    void eat() {
        System.out.println("Animal eats");
    }
}

class Dog1 extends Animal1 {
    void bark() {
        System.out.println("Dog barks");
    }
}

class Puppy1 extends Dog1 {
    void weep() {
        System.out.println("Puppy weeps");
    }
}

public class MultilevelInheritanceDemo {
    public static void main(String[] args) {
        Puppy1 p = new Puppy1();
        p.eat();   // from Animal1
        p.bark();  // from Dog1
        p.weep();  // from Puppy1
    }
}