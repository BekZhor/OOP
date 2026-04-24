package lab4.task1;

public class Director extends Manager{
    private double budget;

    public Director(int empID, String name,double salary,String ssn,String deptName,double budget) {
        super (empID,name,salary,ssn,deptName);
        this.budget = budget;
    }

    public double getBudget() {
        return budget;
    }
}
