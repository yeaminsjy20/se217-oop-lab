
package week10;
public class LabRecord {
    private static final int PASS_MARK = 40;

    private final String name;
    private final int attendance;
    private final int labReport;
    private final int labPerformance;
    private final int labFinal;

    public LabRecord(String name, int attendance, int labReport,
                     int labPerformance, int labFinal) {
        this.name = name;
        this.attendance = attendance;
        this.labReport = labReport;
        this.labPerformance = labPerformance;
        this.labFinal = labFinal;
    }

    public String getName() {
        return name;
    }

    public int getTotal() {
        return attendance + labReport + labPerformance + labFinal;
    }

    public boolean hasPassed() {
        return getTotal() >= PASS_MARK;
    }

    public String getGrade() {
        int total = getTotal();
        if (total < PASS_MARK) return "F";
        if (total >= 80) return "A+";
        if (total >= 75) return "A";
        if (total >= 70) return "A-";
        if (total >= 65) return "B+";
        if (total >= 60) return "B";
        if (total >= 55) return "B-";
        if (total >= 50) return "C+";
        if (total >= 45) return "C";
        return "D";
    }
}
