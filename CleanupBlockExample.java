public class CleanupBlockExample {
    public static void main(String[] args) {
        try {
            int firstNumber = 36;
            int secondNumber = 6;
            System.out.println("Quotient: " + (firstNumber / secondNumber));
        } finally {
            System.out.println("Cleanup section has run.");
        }
    }
}
