import java.util.Scanner;
public class Main {
    public static  void displayMenu() {
        System.out.println("Choose the menu which you want to order:\n ");
        System.out.println("1.Burger -$8");
        System.out.println("2.Pizza -$12");
        System.out.println("3.Fries -$4");
        System.out.println("4.Soda -$2");
        System.out.println("5.Coffee -$3");
        System.out.println("6.Exit");

    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double totalBill = 0;
        char continueOrder = 'Y';
        System.out.println("----------------------------------------\n");
        System.out.println("--Welcome to the Java Restaurant Bill System--");
        System.out.println("-----------------------------------------\n");
        do {
            displayMenu();
            System.out.println("Enter your choice:");
            int choice = scanner.nextInt();
            if (choice == 6) {
                break;
            }
            double price = 0;
            String  itemName = "";
            switch(choice) {
                case 1:
                    itemName = "Burger";
                    price = 8;
                    break;
                case 2:
                    itemName = "Pizza";
                    price = 12;
                    break;
                case 3:
                    itemName = "Fries";
                    price = 4;
                    break;
                case 4:
                    itemName = "Soda";
                    price = 2;
                    break;
                case 5:
                    itemName = "Coffee";
                    price = 3;
                    break;
                default:
                    System.out.println("Invalid choice");
                    continue;
            }
            System.out.println("Enter the quantity: ");
            int quantity = scanner.nextInt();
            double subtotal = price * quantity;
            totalBill+=subtotal;
            System.out.println("--------------------------------");
            System.out.println("Item      : " + itemName);
            System.out.println("Price     : $" + price);
            System.out.println("Quantity  : " + quantity);
            System.out.println("Subtotal  : $" + subtotal);
            System.out.println("--------------------------------");
            System.out.println("Would you like to order another item ? (Y/N): ");
            continueOrder = scanner.next().charAt(0);


        } while( continueOrder  == 'Y' || continueOrder == 'y');
        System.out.println("\n========================================");
        System.out.println("Total Bill: $" + totalBill);
        System.out.println("Thank you for visiting!");
        System.out.println("========================================");
    scanner.close();

    }
}