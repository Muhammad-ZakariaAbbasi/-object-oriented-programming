package oop.Association;

public class Employee {
    private String name;
    public Employee(String name)
    {
        // this keyword refers to current instance
        this.name = name;
    }
        public String getEmployeeName()
    {
        // returning the name of employee
        return this.name;
    }
}
