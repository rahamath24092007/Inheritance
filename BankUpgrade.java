
class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    // Parameterized constructor
    BankAccount(int accNo, String name, double bal) {
        accountNumber = accNo;
        holderName = name;
        balance = bal;
    }

    // Copy constructor
    BankAccount(BankAccount b) {
        accountNumber = b.accountNumber;
        holderName = b.holderName;
        balance = b.balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    SavingsAccount(BankAccount b, double rate, double min) {
        super(b);
        interestRate = rate;
        minimumBalance = min;
    }

    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest Added: " + interest);
    }
}

public class BankUpgrade {
    public static void main(String[] args) {

        BankAccount b1 =
            new BankAccount(101, "Rahamath", 10000);

        // Create duplicate account
        SavingsAccount s1 =
            new SavingsAccount(b1, 5, 2000);

        System.out.println("Account Details:");
        s1.display();

        System.out.println("\nSuccessful Withdrawal:");
        s1.withdraw(3000);

        System.out.println("\nRejected Withdrawal:");
        s1.withdraw(6000);

        System.out.println("\nCredit Interest:");
        s1.creditInterest();

        System.out.println("\nFinal Details:");
        s1.display();
    }
}

