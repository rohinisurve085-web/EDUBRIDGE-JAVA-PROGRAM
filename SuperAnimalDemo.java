class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }

    void display() {
        super.sound();
        bark();
    }
}

class SuperAnimalDemo {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.display();
    }
}