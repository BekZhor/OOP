package lab9.task2.dao;

import lab9.task2.model.Employee;

import java.util.List;

public interface EmployeeDAO extends AutoCloseable {

    public void add(Employee emp) throws DAOException;

    public void update(Employee emp) throws DAOException;

    public void delete(int id) throws DAOException;

    public Employee findById(int id) throws DAOException;

    public List<Employee> getAllEmployees() throws DAOException;
    
}