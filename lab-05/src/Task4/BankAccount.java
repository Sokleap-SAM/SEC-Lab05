package Task4;

class BankAccount {
    private double balance;
    private static final long SIMULATED_DELAY_MS = 10;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        double oldBalance = balance;

        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        balance += amount;
        System.out.printf("[%s] deposited $%4.2f | Old Balance: $%6.2f | New Balance: $%6.2f\n",
                Thread.currentThread().getName(), amount, oldBalance, balance);
    }

    public boolean withdraw(double amount) {
        if (balance >= amount) {
            double oldBalance = balance;

            try {
                Thread.sleep(SIMULATED_DELAY_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            balance -= amount;
            System.out.printf("[%s] withdrew $%4.2f | Old Balance: $%6.2f | New Balance: $%6.2f\n",
                    Thread.currentThread().getName(), amount, oldBalance, balance);
            return true;
        } else {
            System.out.printf("Insufficient funds for [%s] withdrawal of" +
                    " $%4.2f | Current balance: $%6.2f\n",
                    Thread.currentThread().getName(), amount, balance);
            return false;
        }
    }

    public double getBalance() {
        return balance;
    }
}