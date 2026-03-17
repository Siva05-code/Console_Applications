import java.util.*;

public class User {

    int userId;
    String name;
    String pin;
    int balance;

    ArrayList<String> transactions = new ArrayList<>();

    public User(int userId, String name, String pin, int balance){
        this.userId = userId;
        this.name = name;
        this.pin = pin;
        this.balance = balance;
    }

    boolean checkPin(String enteredPin){
        return pin.equals(enteredPin);
    }

    void userMenu(Scanner sc){

        while(true){

            System.out.println("\n--- USER MENU ---");
            System.out.println("1 Deposit");
            System.out.println("2 Withdraw");
            System.out.println("3 Check Balance");
            System.out.println("4 Change PIN");
            System.out.println("5 Transaction History");
            System.out.println("6 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    deposit(sc);
                    break;

                case 2:
                    withdraw(sc);
                    break;

                case 3:
                    checkBalance();
                    break;

                case 4:
                    changePin(sc);
                    break;

                case 5:
                    showTransactions();
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    void deposit(Scanner sc){

        System.out.print("Enter amount: ");
        int amount = sc.nextInt();

        if(amount >= 100 && amount % 100 == 0){
            balance += amount;
            Atm.machineBalance += amount;
            Atm.transactionCount++;
            transactions.add("Deposited: " + amount);
            System.out.println("Deposit successful");
        } else {
            System.out.println("Amount must be a multiple of 100 and at least 100.");
        }
    }

    void withdraw(Scanner sc){

        System.out.print("Enter amount: ");
        int amount = sc.nextInt();

        if(amount >= 100 && amount % 100 == 0){
            if(amount <= balance && amount <= Atm.machineBalance){
                balance -= amount;
                Atm.machineBalance -= amount;
                Atm.transactionCount++;
                transactions.add("Withdrawn: " + amount);
                System.out.println("Withdrawal successful");
            } else if(amount > balance){
                System.out.println("Insufficient balance.");
            } else {
                System.out.println("Insufficient ATM funds.");
            }
        } else {
            System.out.println("Amount must be a multiple of 100 and at least 100.");
        }
    }

    void checkBalance(){
        System.out.println("Balance: " + balance);
    }

    void changePin(Scanner sc){

        System.out.print("Enter current PIN: ");
        String oldPin = sc.nextLine();

        if(pin.equals(oldPin)){

            System.out.print("Enter new PIN: ");
            pin = sc.nextLine();

            System.out.println("PIN changed successfully");
        }
        else{
            System.out.println("Wrong PIN");
        }
    }

    void showTransactions(){

        System.out.println("\nTransactions:");

        for(String t : transactions){
            System.out.println(t);
        }
    }
}