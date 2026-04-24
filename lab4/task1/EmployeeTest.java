package lab4.task1;

import javax.xml.transform.dom.DOMResult;

public class EmployeeTest {
    public static void main(String[] args) {
        Engineer Engineer = new Engineer(101,"Jane Smith",120_345.27,"012-34-5678");

        Manager Manager = new Manager(207,"Barbara Johnson",109_501.36,"054-12-2367","US Marketing");

        Admin Admin = new Admin(304,"Bill Monroe",75_002.34,"108-23-6509");

        Director Director = new Director(12,"Susan Wheeler",120_567.36,"099-45-2340","Global Marketing",1_000_000.00);

        printEmployee(Engineer);
        printEmployee(Manager);
        printEmployee(Admin);
        printEmployee(Director);

        Manager.setName("Barbara Johnson-Smith");
        Manager.raiseSalary(10000);
        printEmployee(Manager);

    }

    public static void printEmployee (Employee emp) {
        System.out.println();
        System.out.println ("Employee id: " + emp.getEmpId());
        System.out.println ("Employee name: " + emp.getName());
        System.out.println ("Employee Soc Sec #: " + emp.getSsn());
        System.out.println ("Employee salary: " + emp.getSalary());
    }
}
