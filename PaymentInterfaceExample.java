interface PaymentMethod {
    void pay(double amount);
}

class UpiPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.printf("Paid Rs. %.2f using UPI.%n", amount);
    }
}

public class PaymentInterfaceExample {
    public static void main(String[] args) {
        PaymentMethod method = new UpiPayment();
        method.pay(750.00);
    }
}
