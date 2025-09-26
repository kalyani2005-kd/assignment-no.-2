package ASSIGNMENTNO2;




import java.util.Scanner;

//Abstract class Staff
abstract class Staff {
 String name;
 String address;

 public Staff(String name, String address) {
     this.name = name;
     this.address = address;
 }

 // Abstract method to calculate salary
 abstract double calculateSalary();

 // Method to display basic details
 public void displayDetails() {
     System.out.println("Name: " + name);
     System.out.println("Address: " + address);
 }
}

//FullTimeStaff subclass
class FullTimeStaff extends Staff {
 String department;
 double salary;
 double hra;  // 8% of salary
 double da;   // 5% of salary

 public FullTimeStaff(String name, String address, String department, double salary) {
     super(name, address);
     this.department = department;
     this.salary = salary;
     this.hra = 0.08 * salary;
     this.da = 0.05 * salary;
 }

 @Override
 double calculateSalary() {
     return salary + hra + da;
 }

 @Override
 public void displayDetails() {
     super.displayDetails();
     System.out.println("Department: " + department);
     System.out.println("Salary: $" + salary);
     System.out.println("HRA (8%): $" + hra);
     System.out.println("DA (5%): $" + da);
     System.out.println("Total Salary: $" + calculateSalary());
 }
}

//PartTimeStaff subclass
class PartTimeStaff extends Staff {
 int numberOfHours;
 double ratePerHour;

 public PartTimeStaff(String name, String address, int numberOfHours, double ratePerHour) {
     super(name, address);
     this.numberOfHours = numberOfHours;
     this.ratePerHour = ratePerHour;
 }

 @Override
 double calculateSalary() {
     return numberOfHours * ratePerHour;
 }

 @Override
 public void displayDetails() {
     super.displayDetails();
     System.out.println("Number of Hours: " + numberOfHours);
     System.out.println("Rate per Hour: $" + ratePerHour);
     System.out.println("Total Salary: $" + calculateSalary());
 }
}

//Main class Q7 with user input and display logic
public class Q7 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter number of staff objects to create: ");
     int n = sc.nextInt();
     sc.nextLine(); // consume newline

     Staff[] staffArr = new Staff[n];

     for (int i = 0; i < n; i++) {
         System.out.println("\nChoose staff type for object " + (i + 1) + ":");
         System.out.println("1. Full Time Staff");
         System.out.println("2. Part Time Staff");
         System.out.print("Enter choice (1 or 2): ");
         int choice = sc.nextInt();
         sc.nextLine(); // consume newline

         if (choice == 1) {
             // Input FullTimeStaff details
             System.out.print("Enter name: ");
             String name = sc.nextLine();
             System.out.print("Enter address: ");
             String address = sc.nextLine();
             System.out.print("Enter department: ");
             String department = sc.nextLine();
             System.out.print("Enter salary: ");
             double salary = sc.nextDouble();
             sc.nextLine(); // consume newline

             staffArr[i] = new FullTimeStaff(name, address, department, salary);

         } else if (choice == 2) {
             // Input PartTimeStaff details
             System.out.print("Enter name: ");
             String name = sc.nextLine();
             System.out.print("Enter address: ");
             String address = sc.nextLine();
             System.out.print("Enter number of hours: ");
             int hours = sc.nextInt();
             System.out.print("Enter rate per hour: ");
             double rate = sc.nextDouble();
             sc.nextLine(); // consume newline

             staffArr[i] = new PartTimeStaff(name, address, hours, rate);

         } else {
             System.out.println("Invalid choice, please try again.");
             i--; // decrement i to repeat this iteration
         }
     }

     System.out.println("\n\n=== Full Time Staff Details ===");
     for (Staff s : staffArr) {
         if (s instanceof FullTimeStaff) {
             s.displayDetails();
             System.out.println("---------------------------");
         }
     }

     System.out.println("\n=== Part Time Staff Details ===");
     for (Staff s : staffArr) {
         if (s instanceof PartTimeStaff) {
             s.displayDetails();
             System.out.println("---------------------------");
         }
     }

     sc.close();
 }
}