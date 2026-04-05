package gla.com.Encapsulation.Problem1;

public class FulltimeEmployee extends Employee implements Department{

    private String department;
    public FulltimeEmployee(int id, String name, double salary)
    {
        super(id, name, salary);
    }
    public double calculateSalary()
    {
        return getBaseSalary();
    }
    public void assignDepartment(String dept)
    {
        department = dept;
    }
    public String getDepartmentDetails()
    {
        return department;
    }
}
