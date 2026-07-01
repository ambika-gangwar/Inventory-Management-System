import java.io.*;
import java.util.Collection;

public class FileHandler {

    private static final String FILE_NAME =
            "inventory.txt";

    public static void saveData(
            Collection<Product> products) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(FILE_NAME))) {

            for (Product p : products) {
                bw.write(p.toString());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error Saving File");
        }
    }

    public static void loadData(Inventory inventory) {

        File file = new File(FILE_NAME);

        if (!file.exists())
            return;

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id =
                        Integer.parseInt(data[0]);
                String name = data[1];
                int quantity =
                        Integer.parseInt(data[2]);
                double price =
                        Double.parseDouble(data[3]);

                Product p =
                        new Product(id,
                                name,
                                quantity,
                                price);

                inventory.addProduct(p);
            }

        } catch (IOException e) {
            System.out.println("Error Loading File");
        }
    }
}