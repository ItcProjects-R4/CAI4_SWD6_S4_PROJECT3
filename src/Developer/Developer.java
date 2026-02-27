package Developer;

import Employee.Employee;

public class Developer extends Employee {
    private double extraHours;
    public Developer(String name ,int id,double baseSalary,double extraHours){
        super(name,id,baseSalary);
        this.extraHours =extraHours;
    }
    @Override
    public double calculateSalary() {
        return this.baseSalary + (extraHours * 100);
    }

}
