package java_learning.oops;


public class EmployeeTest {


    public static void main(String[] args) {

        Employee e1 = new Employee(1, "Maithri", 200000, " SDET");

        Employee e2 = new Employee(2, "Chetan", 300000, "ASM");

        e1.displayEmployeeDetails();
        System.out.println();
        e2.displayEmployeeDetails();
    }
}