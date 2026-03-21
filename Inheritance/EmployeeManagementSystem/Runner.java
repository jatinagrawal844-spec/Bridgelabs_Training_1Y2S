package gla.com.EmployeeManagementSystem;

public class Runner
{
    public static void main(String[] args) {

        Employee manager = new Manager("varun", 101, 70000, 10);
        Employee developer = new Developer("Tarun", 102, 50000, 20);
        Employee intern = new Intern("Gurukant", 103, 35000);

        manager.displayDetails();
        developer.displayDetails();
        intern.displayDetails();
    }
}
