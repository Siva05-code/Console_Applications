import java.util.*;

public class Admin {

    static void adminMenu(Scanner sc){

        do{
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1 Load Cash into ATM");
            System.out.println("2 Check ATM Balance");
            System.out.println("3 Total Transactions Today");
            System.out.println("4 Exit");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    loadCash(sc);
                    break;

                case 2:
                    checkBalance();
                    break;

                case 3:
                    totalTransactions();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        } while(true);
    }

    static void loadCash(Scanner sc){

        System.out.print("Enter cash amount: ");
        int amount = sc.nextInt();

        Atm.machineBalance += amount;

        System.out.println("Cash loaded successfully");
    }

    static void checkBalance(){

        System.out.println("ATM Balance: " + Atm.machineBalance);
    }

    static void totalTransactions(){

        System.out.println("Transactions Today: " + Atm.transactionCount);
    }
}