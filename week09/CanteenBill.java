
interface Discount {
    double apply(double bill);

    String label();
}

interface Rewardable {
    int points(double paid);
}

class StudentDiscount implements Discount, Rewardable {
    @Override
    public double apply(double bill) {
        return bill * 10 / 100;
    }

    @Override
    public String label() {
        return "Student (10%)";
    }

    @Override
    public int points(double paid) {
        return (int) (paid / 50);
    }
}

class FacultyDiscount implements Discount {
    @Override
    public double apply(double bill) {
        return bill * 15 / 100;
    }

    @Override
    public String label() {
        return "Faculty (15%)";
    }
}

class FestivalOffer implements Discount {
    @Override
    public double apply(double bill) {
        if (bill >= 300) {
            return 50;
        }
        return 0;
    }

    @Override
    public String label() {
        return "Festival (50 tk off on 300+)";
    }
}

public class CanteenBill {
    static void checkout(double bill, Discount d) {
        double discount = d.apply(bill);
        System.out.println("Bill: " + bill + " tk | " + d.label()
                + " | Discount: " + discount + " tk | Pay: " + (bill - discount) + " tk");
    }

    public static void main(String[] args) {
        Discount[] discounts = {
            new StudentDiscount(),
            new FacultyDiscount(),
            new FestivalOffer()
        };

        for (Discount d : discounts) {
            checkout(320, d);
        }

        checkout(200, new FestivalOffer());

        StudentDiscount student = new StudentDiscount();
        double paid = 320 - student.apply(320);
        System.out.println("Reward points earned: " + student.points(paid));
    }
}