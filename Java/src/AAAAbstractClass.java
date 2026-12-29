abstract class Car {
    public abstract void drive();
    public abstract void stop();
    public abstract void playMusic();
    public abstract void honk();
    public void start() {
        System.out.println("Car started");
    }
}

abstract class BMW extends Car {
    public void drive() {
        System.out.println("BMW is driving");
    }
    
    public void stop() {
        System.out.println("BMW is stopping");
    }
    
    public void playMusic() {
        System.out.println("BMW is playing music");
    }
}

class updatedBMW extends BMW {
    public void honk() {
        System.out.println("BMW is honking");
    }
}

public class AAAAbstractClass {
    public static void main(String[] args) {
        Car obj = new updatedBMW();
        obj.drive();
        obj.stop();
        obj.playMusic();
        obj.honk();
        obj.start();
    }
}
