public class Order {
    private String itemName;
    private int quantity;
    private double unitPrice;

    public Order(String itemName, int quantity, double unitPrice) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getTotal() {
        return quantity * unitPrice;
    }

    // One line for the file: itemName,quantity,unitPrice
    public String toFileLine() {
        return itemName + "," + quantity + "," + unitPrice;
    }
}
