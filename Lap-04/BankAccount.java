public class BankAccount {
    private String name;
    private double balance;

    public BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void deposit(double amount) {

        balance += amount;
        System.out.println("Deposited: " + amount);

        System.out.println("Invalid deposit amount.");

    }

    public void withdraw(double amount) {

        balance -= amount;
        System.out.println("Withdrew: " + amount);

        System.out.println("Invalid or insufficient funds.");

    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}