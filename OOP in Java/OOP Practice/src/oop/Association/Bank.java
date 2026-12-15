package oop.Association;

import java.util.Set;

public class Bank {
     private String bankName;
         private Set<Employee> employees;

     public Bank(String bankName)
    {
        this.bankName = bankName;
    }
    public String getBankName()
    {
        // Returning name of bank
        return this.bankName;
    }
    public void setEmployees(Set<Employee> employees)
    {
        this.employees = employees;
    }
  
    public Set<Employee> getEmployees()
    {
        return this.employees;
    }
}
