class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankWithdrawalExceptionDemo {
    public static void main(String[] args) {
        double balance = 5000.0;
        double amount = 2000.0;

        try {
            if (amount > balance) {
                throw new InsufficientBalanceException(
                    "Insufficient balance"
                );
            }

            balance = balance - amount;

            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance:" + balance);
        }
        catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}