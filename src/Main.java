import Developer.Developer;
import Employee.Employee;
import manager.manager;

public class Main {
    public static void main(String[] args){
        Employee emp1 = new Developer("Mohammed",1,40000,80);
        emp1.displayInformtion();
        System.out.println("=======================");
        Employee emp2 = new manager("Ziad",2,10000);
        emp2.displayInformtion();
    }
}