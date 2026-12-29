/* --> Hybrid Inheritance

            Animal6
               |
           --------
         /          \
       Dog6        Cat6
        |
       Pup6
*/

class Animal6{
    void print(){
        System.out.println("This is a Animal");
    }
}

class Dog6 extends Animal6{
    void dog(){
        System.out.println("and this is a Dog");
    }
}

class Pup6 extends Dog6{
    void pup(){
        System.out.println("and also this is a Puppy");
    }
}

class Cat6 extends Animal6{
    void cat(){
        System.out.println("and this is a Cat");
    }
}

public class AAHybridInhertitanceDemo {
    public static void main(String[] args) {
        Pup6 pupobj = new Pup6();
        pupobj.print();
        pupobj.dog();
        pupobj.pup();

        Cat6 catobj = new Cat6();
        catobj.print();
        catobj.cat();
    }
}
