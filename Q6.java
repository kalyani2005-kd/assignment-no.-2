package ASSIGNMENTNO2;
class Employee {
    String name;
    double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
    }
}


class Developer extends Employee {
    String projectName;

    public Developer(String name, double salary, String projectName) {
        super(name, salary);
        this.projectName = projectName;
    }


    public void displayDetails() {
        super.displayDetails();
        System.out.println("Project Name: " + projectName);
    }
}

class Programmer extends Developer {
    String progLanguage;

    public Programmer(String name, double salary, String projectName, String progLanguage) {
        super(name, salary, projectName);
        this.progLanguage = progLanguage;
    }


    public void displayDetails() {
        super.displayDetails();
        System.out.println("Programming Language: " + progLanguage);
    }
}

public class Q6 {
    public static void main(String[] args) {
        Developer dev = new Developer("Alice Johnson", 75000.0, "Inventory Management System");

        System.out.println("=== Developer Details ===");
        dev.displayDetails();
    }
}