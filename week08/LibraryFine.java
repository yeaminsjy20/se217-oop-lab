abstract class LibraryItem {
    protected String itemId;
    protected String title;
    protected int daysLate;

    LibraryItem(String itemId, String title, int daysLate) {
        this.itemId = itemId;
        this.title = title;
        this.daysLate = daysLate;
    }

    abstract double calculateFine();

    abstract String itemType();

    void printFineSlip() {
        System.out.println(itemId + " | " + title + " | " + itemType() + " | "
                + daysLate + " days late | Fine: " + calculateFine() + " tk");
    }
}

class Book extends LibraryItem {
    Book(String itemId, String title, int daysLate) {
        super(itemId, title, daysLate);
    }

    @Override
    double calculateFine() {
        return daysLate * 5;
    }

    @Override
    String itemType() {
        return "Book";
    }
}

class Magazine extends LibraryItem {
    Magazine(String itemId, String title, int daysLate) {
        super(itemId, title, daysLate);
    }

    @Override
    double calculateFine() {
        double fine = daysLate * 2;
        if (fine > 30) {
            fine = 30;
        }
        return fine;
    }

    @Override
    String itemType() {
        return "Magazine";
    }
}

class ThesisCopy extends LibraryItem {
    ThesisCopy(String itemId, String title, int daysLate) {
        super(itemId, title, daysLate);
    }

    @Override
    double calculateFine() {
        if (daysLate > 0) {
            return 100;
        }
        return 0;
    }

    @Override
    String itemType() {
        return "Thesis";
    }
}

public class LibraryFine {
    public static void main(String[] args) {
        LibraryItem[] items = {
            new Book("B-201", "Java: The Complete Reference", 4),
            new Magazine("M-305", "Tech Monthly", 20),
            new ThesisCopy("T-110", "Smart Campus Energy Study", 2)
        };

        double total = 0;
        for (LibraryItem item : items) {
            item.printFineSlip();
            total += item.calculateFine();
        }
        System.out.println("Total fine: " + total + " tk");


    }
}