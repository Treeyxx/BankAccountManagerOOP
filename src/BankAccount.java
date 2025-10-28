public class BankAccount {
    private String owner;
    private double balance;


    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;


    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + "€ deposited. New balance: " + balance);
        } else {
            System.out.println("Invalid Amount.");
        }
    }
    public void withdraw(double amount) {
        if ( balance < amount) {
            System.out.println("Not enough balance.");
        } else if (amount < 0) {
            System.out.println("Invalid Input.");
        } else {
            balance = balance - amount;
            System.out.println("New balance: " + balance + "€");
        }
    }

    public void showBalance() {
        System.out.println("Current balance: " + balance + "€");
    }

    @Override
    public String toString() {
        return "Owner: " + owner + ", Balance: " + balance + "€";
    }




}

