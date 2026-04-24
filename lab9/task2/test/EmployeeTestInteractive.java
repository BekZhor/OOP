package lab9.task2.test;

import lab9.task2.dao.DAOException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import lab9.task2.model.Employee;
import lab9.task2.dao.EmployeeDAOFactory;
import lab9.task2.dao.EmployeeDAO;
import java.util.Date;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class EmployeeTestInteractive {

    public static void main(String[] args) {
        EmployeeDAO employeeDAO = EmployeeDAOFactory.createEmployeeDAO();

        try {
            // Add new employee
            Employee emp = new Employee(1, "John", "Doe", new java.util.Date(), 50000);
            employeeDAO.add(emp);

            // Find employee by ID
            Employee foundEmp = employeeDAO.findById(1);
            System.out.println("Found Employee: " + foundEmp.getFirstName());

            // Update employee
            foundEmp.setSalary(55000);
            employeeDAO.update(foundEmp);

            // Get all employees
            System.out.println("All Employees: " + employeeDAO.getAllEmployees());

            // Delete employee
            employeeDAO.delete(1);

            System.out.println("Deleted Employee: " + employeeDAO.findById(1));

        } catch (DAOException e) {
            e.printStackTrace();
        } finally {
            try {
                employeeDAO.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}