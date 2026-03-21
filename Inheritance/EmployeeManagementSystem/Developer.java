package gla.com.EmployeeManagementSystem;

public class Developer extends Employee
{
    int noIntern;
    Developer(String name, int id, double salary, int noIntern)
    {
        super(name, id, salary);
        this.noIntern = noIntern;
    }

    @Override
    public void displayDetails() {
        System.out.println(name + " its a developer and its id is : " + id);
        System.out.println("Salary of " + name + " is : " + salary);
        System.out.println("Number of Intern working under him :" + noIntern);
    }
}
