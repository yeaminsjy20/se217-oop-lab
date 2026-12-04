public class CanteenApp {
    public static void main(String[] args) {
        Order[] orders = {
            new Order("Khichuri", 2, 60),
            new Order("Singara", 5, 10),
            new Order("Tea", 3, 15),
            new Order("Chicken Roll", 1, 50)
        };

        CanteenLog log = new CanteenLog();
        log.saveOrders(orders, "orders.txt");
        log.readOrders("orders.txt");
        log.readOrders("missing.txt");

        // Optional extension: late order of 1 Tea... adjust to reach 295.00 Tk
        // log.addOrder(new Order("Biryani", 1, 30), "orders.txt");
        // log.readOrders("orders.txt");
    }
}
