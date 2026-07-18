package day12.practical01;

public class Employee {

    int id;
    String name;
    String department;
    double salary;

    
    public Employee() {
        this.id = 0;
        this.name = "Not Assigned";
        this.department = "Not Assigned";
        this.salary = 0.0;
    }

   
    public Employee(String name, double salary) {
        this.id = 0;
        this.name = name;
        this.department = "Not Assigned";
        this.salary = salary;
    }

   
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public void displayEmployee(int employeeNumber) {
        if (id == 0 && department.equals("Not Assigned") && salary == 0.0 && name.equals("Not Assigned")) {
            System.out.println("Employee " + employeeNumber + ": Default record created");
        } else if (department.equals("Not Assigned")) {
            System.out.printf("Employee %d: %s, Rs. %.2f%n", employeeNumber, name, salary);
        } else {
            System.out.printf("Employee %d: %d, %s, %s, Rs. %.2f%n", employeeNumber, id, name, department, salary);
        }
    }
}