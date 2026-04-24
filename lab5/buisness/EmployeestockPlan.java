package lab5.buisness;
import lab5.*;
public class EmployeestockPlan {
    private final int employeeShares = 10;
    private final int managerShares = 100;
    private final int directorShares = 1000;


    public int grantStock(Employee employee) {
        if( employee instanceof Director ){
            return directorShares;
        }else if(employee instanceof Manager ){
            return managerShares;
        }else {
            return employeeShares;
        }
    }


}
