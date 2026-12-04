class Transport {
    Transport() {
        System.out.println("Transport base constructor called");
    }
}

class PassengerCar extends Transport {
    PassengerCar() {
        super();
        System.out.println("Passenger car constructor called");
    }
}

public class VehicleStartupSequence {
    public static void main(String[] args) {
        PassengerCar car = new PassengerCar();
    }
}
