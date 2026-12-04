class Parent {
    void display() {
        System.out.println("This is Parent class");
    }
}

class Child extends Parent {
    void display() {
        super.display();
        System.out.println("This is Child class");
    }
}

class SuperKeywordDemo {
    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}