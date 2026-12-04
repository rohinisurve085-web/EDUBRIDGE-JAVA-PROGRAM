public class CircleMeasurements {
    private double radius;

    CircleMeasurements(double radius) {
        this.radius = radius;
    }

    void printArea() {
        double result = Math.PI * radius * radius;
        System.out.printf("Circle area: %.2f%n", result);
    }

    void printPerimeter() {
        double result = 2 * Math.PI * radius;
        System.out.printf("Circle circumference: %.2f%n", result);
    }

    public static void main(String[] args) {
        CircleMeasurements circle = new CircleMeasurements(7.0);
        circle.printArea();
        circle.printPerimeter();
    }
}
