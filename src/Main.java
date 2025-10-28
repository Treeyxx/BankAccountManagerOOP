import java.util.*;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<BankAccount> accounts = new ArrayList<>();
        BankAccount konto = new BankAccount("Niki", 100);
        accounts.add(konto);

        while(true) {

            System.out.println("1) Deposit");
            System.out.println("2) Withdraw");
            System.out.println("3) Show balance");
            System.out.println("4) Create new account");
            System.out.println("5) Select account");
            System.out.println("6) Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            double amount = 0;

            if (choice == 1 || choice == 2) {
                System.out.println("How much?: €");
                amount = sc.nextDouble();
            }

            switch(choice) {


                case 1 -> konto.deposit(amount);
                case 2 -> konto.withdraw(amount);
                case 3 -> konto.showBalance();
                case 4 -> {
                    System.out.println("Enter owner name: ");
                    String owner = sc.nextLine();
                    System.out.println("Enter starting balance: ");
                    double start = sc.nextDouble();
                    sc.nextLine();
                    BankAccount neu = new BankAccount(owner, start);
                    accounts.add(neu);
                    System.out.println("Account created!");
                }
                case 5 -> {
                    if (accounts.isEmpty()) {
                        System.out.println("No accounts created yet, enter 4 to create one!");
                        break;
                    }

                    for (int i = 0 ; i < accounts.size(); i++) {
                        System.out.println(i + ")" + accounts.get(i));
                    }
                    System.out.println("Select account by index: ");
                    int idx = sc.nextInt();
                    sc.nextLine();
                    if (idx < 0) {
                        System.out.println("Enter a valid index!");
                    } else {
                        accounts.get(idx);
                        System.out.println("Selected: " + konto);
                    }




                }
                case 6 -> {
                    return;
                }
            }




        }


    }



}