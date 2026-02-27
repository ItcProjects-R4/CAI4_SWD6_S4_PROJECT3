package EmploymenManagement;

public class Employee {
    String name ;
    int id ;
    double baseSalary;
    Employee(String name , int id , double baseSalary){
        this.name=name;
        this.id=id;
        this.baseSalary=baseSalary;
    }
    public double calculateSalary(){
        return baseSalary;
    }
    public void displayInformtion(){
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Total Salary: " + calculateSalary());
    }
}
