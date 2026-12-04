class CreatureBase {
    void makeSound() {
        System.out.println("A creature makes a sound");
    }
}

class Puppy extends CreatureBase {
    void makePuppySound() {
        System.out.println("The puppy gives a cheerful bark");
    }

    void showSounds() {
        super.makeSound();
        makePuppySound();
    }
}

public class ParentMethodCallDemo {
    public static void main(String[] args) {
        Puppy puppy = new Puppy();
        puppy.showSounds();
    }
}
