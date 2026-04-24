package lab9.task2.dao;

public class EmployeeDAOFactory {

    public static EmployeeDAO createEmployeeDAO() {
        return new EmployeeDAOJDBCImpl();
    }
}