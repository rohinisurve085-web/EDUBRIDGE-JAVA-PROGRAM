interface Calculator {
    static int square(int n) {
        return n * n;
    }
}

class InterfaceStaticDemo {
    public static void main(String[] args) {
        System.out.println(Calculator.square(5));
    }
}