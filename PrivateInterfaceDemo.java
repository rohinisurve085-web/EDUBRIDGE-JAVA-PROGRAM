interface Student {
    private void sayHello() {
        System.out.println("Hello");
    }

    default void display() {
        sayHello();
    }
}

class PrivateInterfaceDemo {
    public static void main(String[] args) {
        Student s = new Student() {
        };

        s.display();
    }
}