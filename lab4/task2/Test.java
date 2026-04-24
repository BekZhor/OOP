package lab4.task2;



public class Test {
    public static void main(String[] args) {
        Manager mng = new Manager(304,"John",120000,"120-034","Marketing");

        mng.addEmployee(new Employee(567,"Luke","45-098",34500));
        mng.addEmployee(new Employee(568, "Anna", "12-345", 40000));
        mng.addEmployee(new Employee(569, "John", "98-765", 38000));
        mng.addEmployee(new Employee(570, "Maria", "34-567", 42000));
        mng.addEmployee(new Employee(571, "David", "56-789", 39000));
        mng.addEmployee(new Employee(572, "Sophia", "23-456", 41000));
        mng.addEmployee(new Employee(573, "Michael", "67-890", 43000));
        mng.addEmployee(new Employee(574, "Emma", "45-678", 39500));
        mng.addEmployee(new Employee(575, "Daniel", "78-901", 37000));
        mng.addEmployee(new Employee(576, "Olivia", "90-123", 41500));
        mng.addEmployee(new Employee(577, "James", "11-234", 38500));

        mng.printStaffDetails();

        System.out.println();

        System.out.println(mng.findEmployee(570));

        System.out.println();

        System.out.println(mng.removeEmployee(570));

        System.out.println();

        mng.printStaffDetails();


    }
}
