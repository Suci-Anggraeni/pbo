class Employee {
    int salary = 8000000;

    void displayEmployee() {
        System.out.println("Employee UEU");
    }
}

class Manager extends Employee {
    int benefits = 5000000;

    void displayManager() {
        System.out.println("Manager UEU");
    }
}

public class EmployeeInheritance {
    public static void main(String[] args) {

        Manager m = new Manager();

        System.out.println("=== MANAGER ===");
        m.displayEmployee();
        m.displayManager();

        System.out.println("Salary: " + m.salary);
        System.out.println("Benefits: " + m.benefits);
    }
}
