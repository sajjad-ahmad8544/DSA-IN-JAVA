public class HybridInheritance {
    public static void main(String[] args) {
        
        Bike b = new Bike();
        b.start();
        b.ride();

        Car c = new Car();
        c.start();
        c.drive();
        c.charge();
    }
}

class Vehicle{
    void start(){
        System.out.println("Vehicle starts");
    }
}

interface Electric{
    void charge();
}

class Bike extends Vehicle{
    void ride(){
        System.out.println("Bike is riding");
    }
}

class Car extends Vehicle implements Electric{

    void drive(){
        System.out.println("Car is driving");
    }

    public void charge(){
        System.out.println("Car is charging");
    }
}
