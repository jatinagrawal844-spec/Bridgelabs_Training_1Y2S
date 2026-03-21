package gla.com.EmployeeManagementSystem;

public class Intern extends Employee
{
    Intern(String name, int id, double salary)
    {
        super(name, id, salary);
    }

    @Override
    public void displayDetails() {
        System.out.println(name + " is a intern");
        System.out.println("its id is : " + id);
        System.out.println("Its salary is : " + salary);
    }
}
