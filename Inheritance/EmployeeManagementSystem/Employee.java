package gla.com.EmployeeManagementSystem;

public class Employee {
    String name;
    int id;
    double salary;

    Employee(String name, int id, double salary)
    {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    public void displayDetails()
    {
        System.out.println("information of employee");
    }
}
