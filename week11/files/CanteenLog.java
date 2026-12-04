import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CanteenLog {

    // Writes one order per line, then reports how many were saved.
    public void saveOrders(Order[] orders, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Order order : orders) {
                writer.write(order.toFileLine());
                writer.newLine();
            }
            System.out.println("Saved " + orders.length + " orders to " + fileName);
        } catch (IOException e) {
            System.out.println("Error: could not save orders: " + e.getMessage());
        }
    }

    // Reads the file line by line, rebuilds each Order and prints the report.
    public void readOrders(String fileName) {
        System.out.println();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            System.out.println("----- Daily Canteen Report -----");
            double totalSales = 0;
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                String itemName = parts[0];
                int quantity = Integer.parseInt(parts[1]);
                double unitPrice = Double.parseDouble(parts[2]);

                Order order = new Order(itemName, quantity, unitPrice);
                System.out.printf("%-15s x%-3d=  %.2f Tk%n",
                        order.getItemName(), order.getQuantity(), order.getTotal());
                totalSales += order.getTotal();
            }
            System.out.println("--------------------------------");
            System.out.printf("Total sales: %.2f Tk%n", totalSales);
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error: problem reading file: " + e.getMessage());
        }
    }

    // Optional extension: adds one order to the end of the file.
    public void addOrder(Order order, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(order.toFileLine());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error: could not add order: " + e.getMessage());
        }
    }
}
