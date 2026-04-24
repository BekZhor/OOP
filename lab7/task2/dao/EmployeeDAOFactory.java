package lab7.task2.dao;

public class EmployeeDAOFactory {
    public EmployeeDAO createEmployeeDAO() {
        return new EmployeeDAOMemoryImpl();
    }
}
