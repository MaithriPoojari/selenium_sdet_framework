package java_learning.oops;



public class Employee {
    private int employeeId;
    private String name;
    private int salary;
    private String department;

    public Employee(int employeeId, String name, int salary, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

public int getemployeeId (){
    return employeeId;

}
public String getname (){
    return name;
}
public int geysalary (int a){
    return salary;
}
public String getdepartment (int a){
    return department;
}


public void setemployeeId (int employeeId){
    this.employeeId= employeeId;
}
public void setname (String name){
    this.name=name;
}
public void setsalary (int salary){
    this.salary= salary;
}
public void setdepartment (String department){
    this.department=department;
}


    public void displayEmployeeDetails() {

        System.out.println("Employee ID" + ": " + employeeId);
        System.out.println("Name" + ": " + name);
        System.out.println("Salary" + ": " + salary);
        System.out.println("Department" + ": "  + department);

    }
    }