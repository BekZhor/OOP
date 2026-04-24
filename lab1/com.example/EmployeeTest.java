package lab1.com.example;

import lab1.com.example.domain.Employee;

public class EmployeeTest {
    public static void main(String[] args) {
        Employee emp= new Employee();

        emp.setName("Jame Smith");
        emp.setSalary(120_237.56);
        emp.setEmpId(101);
        emp.setSsn("012-34-5678");

        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Employee Salary: " + emp.getSalary());
        System.out.println("Employee EmpId: " + emp.getEmpId());
        System.out.println("Employee Ssn: " + emp.getSsn());


        Employee emp2= new Employee("smith");
        System.out.println("Employee Name: " + emp2.getName());



    }
}
