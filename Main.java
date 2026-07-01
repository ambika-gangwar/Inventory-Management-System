import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Inventory inventory = new Inventory();

        FileHandler.loadData(inventory);

        int choice;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. Search Product");
            System.out.println("3. Update Stock");
            System.out.println("4. Delete Product");
            System.out.println("5. Inventory Report");
            System.out.println("6. Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    Product p =
                            new Product(id,
                                    name,
                                    qty,
                                    price);

                    inventory.addProduct(p);

                    break;

                case 2:

                    System.out.print("Enter ID: ");
                    id = sc.nextInt();

                    inventory.searchProduct(id);

                    break;

                case 3:

                    System.out.print("Enter ID: ");
                    id = sc.nextInt();

                    System.out.print("New Quantity: ");
                    qty = sc.nextInt();

                    inventory.updateStock(id, qty);

                    break;

                case 4:

                    System.out.print("Enter ID: ");
                    id = sc.nextInt();

                    inventory.deleteProduct(id);

                    break;

                case 5:

                    inventory.generateReport();

                    break;

                case 6:

                    FileHandler.saveData(
                            inventory.getAllProducts());

                    System.out.println(
                            "Data Saved Successfully.");

                    break;

                default:
                    System.out.println(
                            "Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}