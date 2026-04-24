package lab5;


import lab5.buisness.EmployeestockPlan;

public class Test {
    public static void main(String[] args) {
        Employee emp = new Employee(101,"Jane Smith","122-122",23_789);

        Manager Manager = new Manager(207,"Barbara Johnson",109_501.36,"054-12-2367","US Marketing");



        Director Director = new Director(12,"Susan Wheeler",120_567.36,"099-45-2340","Global Marketing",1_000_000.00);

        EmployeestockPlan plan = new EmployeestockPlan();

        printEmployee(emp,plan);
        System.out.println();
        printEmployee(Manager,plan);
        System.out.println();
        printEmployee(Director,plan);




    }

    public static void printEmployee (Employee emp, EmployeestockPlan plan) {
        System.out.println("EmployeeType: " + emp.getClass().getSimpleName());
        System.out.println(emp);
        System.out.println("Stock:   " + plan.grantStock(emp));

    }

}
