class Creature {
    void makeNoise() {
        System.out.println("The creature makes a noise.");
    }
}

class Parrot extends Creature {
    @Override
    void makeNoise() {
        System.out.println("The parrot imitates words.");
    }
}

class Cow extends Creature {
    @Override
    void makeNoise() {
        System.out.println("The cow moos.");
    }
}

public class AnimalSoundPolymorphism {
    public static void main(String[] args) {
        Creature first = new Parrot();
        Creature second = new Cow();

        first.makeNoise();
        second.makeNoise();
    }
}
