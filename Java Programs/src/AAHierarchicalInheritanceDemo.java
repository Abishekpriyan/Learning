// --> Hierarchical Inheritance

class Animal5{
    void print(){
        System.out.println("This is a Animal");
    }
}

class Dog5 extends Animal5{
    void dog(){
        System.out.println("and this is a Dog");
    }
}

class Cat5 extends Animal5{
    void cat(){
        System.out.println("and this is a Cat");
    }
}

public class AAHierarchicalInheritanceDemo {
    public static void main(String[] args) {
        Dog5 dogobj = new Dog5();
        dogobj.print();
        dogobj.dog();

        Cat5 catobj = new Cat5();
        catobj.print();
        catobj.cat();
    }
}
