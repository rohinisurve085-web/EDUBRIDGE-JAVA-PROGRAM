class GetterSetterDemo {
    private String name;
    private int age;

    // Setter methods
    void setName(String name) {
        this.name = name;
    }

    void setAge(int age) {
        this.age = age;
    }

    // Getter methods
    String getName() {
        return name;
    }

    int getAge() {
        return age;
    }

    public static void main(String[] args) {
        GetterSetterDemo obj = new GetterSetterDemo();

        obj.setName("Vani");
        obj.setAge(20);

        System.out.println("Name: " + obj.getName());
        System.out.println("Age: " + obj.getAge());
    }
}