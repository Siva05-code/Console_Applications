import java.util.*;

public class Atm {

    static int machineBalance = 0;
    static int transactionCount = 0;

    static HashMap<Integer, User> users = new HashMap<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        users.put(101, new User(101, "Arun", "1234", 5000));
        users.put(102, new User(102, "Priya", "4321", 3000));
        
        while(true){
            System.out.println("\n ATM MENU");
            System.out.println("1 Admin");
            System.out.println("2 User");
            System.out.println("3 Exit");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    Admin.adminMenu(sc);
                    break;

                case 2:
                    userLogin(sc);
                    break;

                case 3:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void userLogin(Scanner sc){

        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if(users.containsKey(id)){

            User u = users.get(id);

            if(u.checkPin(pin)){
                u.userMenu(sc);
            }
            else{
                System.out.println("Incorrect PIN");
            }

        }else{
            System.out.println("User not found");
        }
    }
}