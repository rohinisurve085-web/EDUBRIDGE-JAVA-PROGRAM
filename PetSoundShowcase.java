abstract class Pet {
    abstract void makeSound();

    void rest() {
        System.out.println("The pet is resting.");
    }
}

class Puppy extends Pet {
    @Override
    void makeSound() {
        System.out.println("The puppy says: Woof!");
    }
}

public class PetSoundShowcase {
    public static void main(String[] args) {
        Pet myPet = new Puppy();
        myPet.makeSound();
        myPet.rest();
    }
}
