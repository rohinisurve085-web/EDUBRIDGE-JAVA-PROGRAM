class BalanceTooLowException extends Exception {
    BalanceTooLowException(String message) {
        super(message);
    }
}

public class WalletWithdrawalCheck {
    public static void main(String[] args) {
        double walletBalance = 1800.00;
        double withdrawal = 650.00;

        try {
            if (withdrawal > walletBalance) {
                throw new BalanceTooLowException("Not enough money in the wallet.");
            }

            walletBalance -= withdrawal;
            System.out.println("Withdrawal completed.");
            System.out.printf("New balance: Rs. %.2f%n", walletBalance);
        } catch (BalanceTooLowException error) {
            System.out.println(error.getMessage());
        }
    }
}
