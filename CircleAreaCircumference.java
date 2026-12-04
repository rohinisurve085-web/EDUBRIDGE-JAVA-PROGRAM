class CircleAreaCircumference {
    double radius;

    void calculateArea() {
        double area = Math.PI * radius * radius;
        System.out.println("Area of Circle = " + area);
    }

    void calculateCircumference() {
        double circumference = 2 * Math.PI * radius;
        System.out.println("Circumference of Circle = " + circumference);
    }

    public static void main(String[] args) {
        CircleAreaCircumference c = new CircleAreaCircumference();

        c.radius = 5;

        c.calculateArea();
        c.calculateCircumference();
    }
}