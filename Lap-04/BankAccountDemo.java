import java.util.Scanner;

public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount[] customers = {
                new BankAccount("Phet", 5000),
                new BankAccount("John", 10000),
                new BankAccount("haha", 999990)
        };

        Scanner input = new Scanner(System.in);

        for (int i = 0; i < customers.length; i++) {
            customers[i].displayInfo();
            System.out.println("=================");

            System.out.println("Choose 1 option:");
            System.out.println("1. Deposit, 2. Withdraw");
            int use = input.nextInt();

            if (use == 1) {
                System.out.print("Enter deposit amount: ");
                double depositAmount = input.nextDouble();
                customers[i].deposit(depositAmount);
            } else if (use == 2) {
                System.out.print("Enter withdraw amount: ");
                double withdrawAmount = input.nextDouble();
                customers[i].withdraw(withdrawAmount);
            } else {
                System.out.println("Invalid choice.");
            }

            System.out.println("=================");
            customers[i].displayInfo();
            System.out.println("=================\n");
        }

    }
}