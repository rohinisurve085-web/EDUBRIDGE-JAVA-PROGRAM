class Vehicle {
    void start() {
        System.out.println("The vehicle has started.");
    }
}

class Bicycle extends Vehicle {
    void ringBell() {
        System.out.println("The bicycle bell rings.");
    }
}

public class VehicleInheritanceExample {
    public static void main(String[] args) {
        Bicycle cycle = new Bicycle();
        cycle.start();
        cycle.ringBell();
    }
}
