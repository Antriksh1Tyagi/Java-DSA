public class Account {
    private int accNo;
    private double balance;
    private String name;

    public Account(int accNo, double balance, String name) {
        this.accNo = accNo;
        this.balance = balance;
        this.name = name;
    }

    public int getAccNo() {
        return accNo;
    }

    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds");
        }
    }

    @Override
    public String toString() {
        return "Account No: " + accNo + ", Name: " + name + ", Balance: " + balance;
    }

}
