public class ExceptionMessageExample {
    public static void main(String[] args) {
        int total = 25;
        int divisor = 0;

        try {
            System.out.println("Result: " + (total / divisor));
        } catch (ArithmeticException problem) {
            System.out.println("Java reported: " + problem.getMessage());
        }
    }
}
