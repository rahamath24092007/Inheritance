
class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Total Pay: " + calculatePay());
    }
}

class Doctor extends Staff {
    String specialization;
    double fee;
    int patients;

    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {

        super(id, name, salary);
        this.specialization = specialization;
        this.fee = fee;
        this.patients = patients;
    }

    double calculatePay() {
        return salary + (fee * patients);
    }

    void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;
    double allowance;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber, double allowance) {

        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
        this.allowance = allowance;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + allowance;
        }
        return salary;
    }

    void display() {
        super.display();
        System.out.println("Shift: " + shift);
        System.out.println("Ward: " + wardNumber);
    }
}

class Technician extends Staff {
    String labName;
    int certifications;
    double bonusPerCertificate;

    Technician(int id, String name, double salary,
               String labName, int certifications,
               double bonusPerCertificate) {

        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
        this.bonusPerCertificate = bonusPerCertificate;
    }

    double calculatePay() {
        return salary + (certifications * bonusPerCertificate);
    }

    void display() {
        super.display();
        System.out.println("Lab: " + labName);
        System.out.println("Certifications: " + certifications);
    }
}

public class HospitalDemo {
    public static void main(String[] args) {

        Staff[] staff = {
            new Doctor(101, "Arun", 30000,
                       "Cardiology", 500, 10),

            new Nurse(102, "Priya", 20000,
                      "Night", 2, 3000),

            new Technician(103, "Kumar", 25000,
                           "Blood Lab", 3, 1000)
        };

        for (Staff s : staff) {
            System.out.println("\nHospital Staff Details");
            s.display();
        }
    }
}

