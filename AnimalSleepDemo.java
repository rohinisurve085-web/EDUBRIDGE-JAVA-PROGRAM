class AnimalSleep {
    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class DogSleep extends AnimalSleep {
    void bark() {
        System.out.println("Dog barks");
    }
}

class AnimalSleepDemo {
    public static void main(String[] args) {
        DogSleep d = new DogSleep();
        d.bark();
        d.sleep();
    }
}