public class DivisionWithFinallyDemo {
    public static void main(String[] args) {
        try {
            int dividend = 18;
            int divisor = 0;
            int answer = dividend / divisor;
            System.out.println("Answer: " + answer);
        } catch (ArithmeticException error) {
            System.out.println("Division is not possible with zero.");
        } finally {
            System.out.println("The division operation has finished.");
        }
    }
}
