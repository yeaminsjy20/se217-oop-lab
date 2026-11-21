package week06;
class Employee {
    void work() {
        System.out.println("Employee is working");
    }
}

class Manager extends Employee {
    @Override
    void work() {
        System.out.println("Manager is working");
    }
}

class Developer extends Employee {
    @Override
    void work() {
        System.out.println("Developer is writing code");
    }
}

public class Main {
    public static void main(String[] args) {
        Employee emp = new Manager();

        
        emp.work();
    }
}
