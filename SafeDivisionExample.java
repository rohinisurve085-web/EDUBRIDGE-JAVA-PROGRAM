public class SafeDivisionExample {
    public static void main(String[] args) {
        int numerator = 42;
        int denominator = 0;

        try {
            int answer = numerator / denominator;
            System.out.println("Answer: " + answer);
        } catch (ArithmeticException exception) {
            System.out.println("Division is not possible when the divisor is zero.");
        }

        System.out.println("Execution has reached the end of the program.");
    }
}
