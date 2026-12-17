
class Employee {
    int id;
    String name;
    double basicSalary;

    // Default constructor
    Employee() {
        
        id = 0;
        name = "Not Assigned";
        basicSalary = 0;
    }

    // Parameterized constructor
    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    Manager() {
        super();
        bonusPercentage = 0;
        teamSize = 0;
    }

    Manager(int id, String name, double salary,
            double bonus, int teamSize) {
        super(id, name, salary);
        this.bonusPercentage = bonus;
        this.teamSize = teamSize;
    }

    void display() {
        super.display();

        double bonus = basicSalary * bonusPercentage / 100;
        double totalSalary = basicSalary + bonus;

        System.out.println("Bonus: " + bonus);
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + totalSalary);
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {

        System.out.println("Manager 1 - Full Details");

        Manager m1 = new Manager(101, "Rahamath",
                                 30000, 10, 5);
        m1.display();

        System.out.println("\nManager 2 - Empty Details");

        Manager m2 = new Manager();
        m2.display();
    }
}
