package gla.com.EmployeeManagementSystem;

public class Manager extends Employee
{
    int noDeveloper;
    Manager(String name, int id, double salary, int noDeveloper)
    {
        super(name,id,salary);
        this.noDeveloper = noDeveloper;
    }

    @Override
    public void displayDetails()
    {
        System.out.println(name + " its a Manager and its id is : " + id);
        System.out.println("Salary of " + name + " is : " + salary);
    }
}
