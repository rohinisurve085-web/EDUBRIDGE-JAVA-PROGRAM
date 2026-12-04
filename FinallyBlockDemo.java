class FinallyBlockDemo {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 2;
            int result = a / b;

            System.out.println("Result: " + result);
        }
        finally {
            System.out.println("Finally block executed");
        }
    }
}