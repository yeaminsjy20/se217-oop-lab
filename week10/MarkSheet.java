package week10;
public class MarkSheet {
    private static final String SEPARATOR = "------------------------------";

    public static void main(String[] args) {
        LabRecord[] records = createRecords();
        printHeader();
        for (LabRecord record : records) {
            printRecord(record);
        }
        printSummary(records);
    }

    private static LabRecord[] createRecords() {
        return new LabRecord[] {
            new LabRecord("Shanto", 9, 22, 23, 32),
            new LabRecord("Pial", 8, 18, 19, 27),
            new LabRecord("Abesh", 10, 20, 21, 25),
            new LabRecord("Sabbir", 4, 10, 11, 12),
            new LabRecord("Tamal", 7, 15, 17, 24)
        };
    }

    private static void printHeader() {
        System.out.println(SEPARATOR);
        System.out.println("SE 217 Lab Mark Sheet");
        System.out.println(SEPARATOR);
    }

    private static void printRecord(LabRecord record) {
        System.out.println(record.getName() + ": " + record.getTotal()
                + " (" + record.getGrade() + ")");
    }

    private static void printSummary(LabRecord[] records) {
        int sumOfTotals = 0;
        int passedCount = 0;
        int highestTotal = 0;
        String topScorerName = "";
        for (LabRecord record : records) {
            int total = record.getTotal();
            sumOfTotals += total;
            if (record.hasPassed()) {
                passedCount++;
            }
            if (total > highestTotal) {
                highestTotal = total;
                topScorerName = record.getName();
            }
        }
        System.out.println(SEPARATOR);
        System.out.println("Class average: " + (double) sumOfTotals / records.length);
        System.out.println("Passed: " + passedCount + " of " + records.length);
        System.out.println("Top scorer: " + topScorerName + " (" + highestTotal + ")");
        System.out.println(SEPARATOR);
    }
}

