import java.util.Scanner;

public class KioskApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryKiosk kiosk = new LibraryKiosk();
        int n = Integer.parseInt(sc.nextLine().trim());
        int processed = 0, successful = 0;

        for (int i = 1; i <= n; i++) {
            String first = sc.next();
            String second = sc.next();
            int bookNo = 0;
            try {
                bookNo = Integer.parseInt(first);
                int days = Integer.parseInt(second);
                String result = kiosk.borrowBook(bookNo, days);
                System.out.println("Request " + i + ": " + result);
                successful++;
            } catch (NumberFormatException e) {
                // must come BEFORE IllegalArgumentException (its parent)
                System.out.println("Request " + i + ": Book number and days must be whole numbers.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Request " + i + ": No book with number " + bookNo + ".");
            } catch (BookUnavailableException e) {
                System.out.println("Request " + i + ": " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Request " + i + ": " + e.getMessage());
            } finally {
                processed++;
            }
        }
        System.out.println("Requests processed: " + processed + ", successful: " + successful);
        sc.close();
    }
}
