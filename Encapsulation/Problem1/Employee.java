package gla.com.Encapsulation.Problem1;

abstract class Employee {
        private int employeeId;
        private String name;
        private double baseSalary;

        public Employee(int employeeId, String name, double baseSalary)
        {
            this.employeeId = employeeId;
            this.name = name;
            this.baseSalary = baseSalary;
        }
        public int getEmployeeId()
        {
            return employeeId;
        }
        public String getName()
        {
            return name;
        }
        public double getBaseSalary()
        {
            return baseSalary;
        }
        public abstract double calculateSalary();
        public void displayDetails() {
            System.out.println(employeeId + " " + name + " Salary: " + calculateSalary());
        }

    }

