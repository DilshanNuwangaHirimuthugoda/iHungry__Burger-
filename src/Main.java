import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        System.out.println("---------------------------------------------------------------");
        System.out.println("                     iHungry  Burger                           ");
        System.out.println("---------------------------------------------------------------");
        System.out.println("[1] Place Order\n" +
                "[2] Search Best Customer\n" +
                "[3] Search Order\n" +
                "[4] Search Customer\n" +
                "[5] View Orders\n" +
                "[6] Update Order Details\n" +
                "[7] Exit\n");

        Scanner myObj = new Scanner(System.in);
        System.out.println("Enter an option to continue >");

        String userName = myObj.nextLine();


        switch (userName) {
            case "1":
                Place_Order();
                break;
            case "2":
                Search_Best_Customer();
                break;
            case "3":
                Search_Order();
                break;
            case "4":
                Search_Customer();
                break;
            case "5":
                View_Orders();
                break;
            case "6":
                Update_Order_Details();
                break;
            case "7":
                System.out.println("\n Exiting program...");
                System.exit(0);
                break;

            default:
                System.out.println("Invalid option");
                break;
        }


    }

    private static void Place_Order() {
        System.out.println("ffffffffffffffffff");
    }
    static void Search_Best_Customer() {
        System.out.println("DDDDDDDDDDDDDDDDDDDDDD");
    }
    static void Search_Order() {
    System.out.println("333333333333333");
}
    static void Search_Customer() {
        System.out.println("44444444444444");
    }
    static void View_Orders() {
        System.out.println("5555555555555555555");
    }
    static void Update_Order_Details() {
        System.out.println("6666666666666666666666");
    }
    }



