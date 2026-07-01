import java.util.*;

public class Inventory {

    private HashMap<Integer, Product> products;

    public Inventory() {
        products = new HashMap<>();
    }

    public void addProduct(Product p) {
        products.put(p.getId(), p);
    }

    public void updateStock(int id, int quantity) {
        Product p = products.get(id);

        if (p != null) {
            p.setQuantity(quantity);
            System.out.println("Stock Updated.");
        } else {
            System.out.println("Product Not Found.");
        }
    }

    public void searchProduct(int id) {
        Product p = products.get(id);

        if (p != null) {
            System.out.println("ID : " + p.getId());
            System.out.println("Name : " + p.getName());
            System.out.println("Quantity : " + p.getQuantity());
            System.out.println("Price : " + p.getPrice());
        } else {
            System.out.println("Product Not Found.");
        }
    }

    public void deleteProduct(int id) {
        if (products.remove(id) != null)
            System.out.println("Product Removed.");
        else
            System.out.println("Product Not Found.");
    }

    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public void generateReport() {

        ArrayList<Product> list =
                new ArrayList<>(products.values());

        Collections.sort(list,
                (a, b) -> b.getQuantity() - a.getQuantity());

        System.out.println("\nInventory Report");

        for (Product p : list) {
            System.out.println(
                    p.getId() + " "
                            + p.getName() + " "
                            + p.getQuantity() + " "
                            + p.getPrice());
        }
    }
}