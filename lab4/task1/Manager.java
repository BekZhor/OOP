package lab4.task1;

public class Manager extends Employee{
    private String deptName;

    public Manager(int empID, String name,double salary,String ssn,String deptName) {
        super (empID,name,ssn,salary);
        this.deptName = deptName;
        this.staff = staff;
    }

    public String getDeptName() {
        return deptName;
    }

    private Employee[] staff;
    private int employeecount = 0;

}
