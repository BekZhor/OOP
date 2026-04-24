package lab7.task2.dao;
import lab7.task2.model.Employee;
public interface EmployeeDAO {
    void add(Employee emp);
    void update(Employee emp);
    void delete(int id);
    Employee findById(int id);
    Employee[] getAllEmployees();
}
