abstract class Shape {
    abstract void calculateArea();
}

class CircleShape extends Shape {
    double radius = 5;

    @Override
    void calculateArea() {
        double area = Math.PI * radius * radius;
        System.out.println("Circle area=" + area);
    }
}

class AbstractShapeDemo {
    public static void main(String[] args) {
        Shape s = new CircleShape();
        s.calculateArea();
    }
}