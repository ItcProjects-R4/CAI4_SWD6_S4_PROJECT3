package manager;

import Employee.Employee;

public class manager extends Employee {


    protected manager(String name, int id, double baseSalary) {
        super(name, id, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return this.baseSalary;
    }
}
