abstract class GeometricFigure {
    abstract double area();
}

class RoundFigure extends GeometricFigure {
    private final double radius;

    RoundFigure(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

public class CircleAreaCalculator {
    public static void main(String[] args) {
        GeometricFigure figure = new RoundFigure(4.5);
        System.out.printf("Area of the circle = %.2f%n", figure.area());
    }
}
