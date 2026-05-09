import java.util.Scanner;

public class OnlineReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String username = "admin";
        String password = "1234";

        System.out.println("===== LOGIN =====");

        System.out.print("Enter Username: ");
        String user = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        if(user.equals(username) && pass.equals(password)) {

            System.out.println("\nLogin Successful");

            System.out.println("\n===== ONLINE RESERVATION SYSTEM =====");
            System.out.println("1. Reserve Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.println("Ticket Reserved Successfully");
                    break;

                case 2:
                    System.out.println("Ticket Cancelled Successfully");
                    break;

                case 3:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } else {

            System.out.println("Invalid Login");

        }

        sc.close();
    }
}