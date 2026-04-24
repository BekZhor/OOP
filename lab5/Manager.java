package lab5;


public class Manager extends Employee {
    private String deptName;
    private Employee[] staff;
    private int employeeCount = 0;

    public Manager(int empID, String name,double salary,String ssn,String deptName) {
        super (empID,name,ssn,salary);
        this.deptName = deptName;
        this.staff = new Employee[20];
    }

    public String getDeptName() {
        return deptName;
    }

    public int findEmployee(int empID) {
        for (int i = 0; i < employeeCount; i++) {
            if (staff[i] != null && staff[i].getEmpId() == empID) {
                return staff[i].getEmpId();
            }
        }
        return -1;
    }

    public boolean addEmployee(Employee emp) {
        if(findEmployee(emp.getEmpId()) != -1) {
            return false;
        }else{
            staff[employeeCount] = emp;
            employeeCount++;
            return true;
        }
    }

    public boolean removeEmployee(int empID) {
        boolean removed = false;
        Employee[] tempStaff = new Employee[staff.length];
        int tempCount = 0;


        for (int i = 0; i < employeeCount; i++) {
            if (staff[i].getEmpId() != empID) {
                tempStaff[tempCount++] = staff[i];
            } else {
                removed = true;
            }
        }


        if (removed) {
            staff = tempStaff;
            employeeCount = tempCount;
        }

        return removed;
    }

    public void printStaffDetails() {
        System.out.println("Manager: " + getName());

        if (employeeCount == 0) {
            System.out.println("No employees in the staff.");
            return;
        }

        System.out.println("Staff Members:");
        for (int i = 0; i < employeeCount; i++) {
            System.out.println(staff[i].getName());
            System.out.println(staff[i].getSalary());
            System.out.println(staff[i].getEmpId());
            System.out.println(staff[i].getSsn());
            System.out.println();
        }
    }


    public String toString() {
        return super.toString() + "\nDepartment:  " + getDeptName();
    }


}
