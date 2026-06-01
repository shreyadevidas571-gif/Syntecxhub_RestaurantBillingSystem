import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Restaurant r = new Restaurant();

        while(true){

            System.out.println("\n1 Add Item");
            System.out.println("2 Remove Item");
            System.out.println("3 Generate Bill");
            System.out.println("4 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:

                    System.out.print("Item Name: ");
                    String name = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    r.addItem(
                        new MenuItem(name,price,qty)
                    );

                    break;

                case 2:

                    System.out.print("Remove Item: ");

                    String remove =
                        sc.nextLine();

                    r.removeItem(remove);

                    break;

                case 3:

                    r.printBill();

                    break;

                case 4:

                    return;
            }
        }
    }
}