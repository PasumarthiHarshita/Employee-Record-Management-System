public class Employee {
    private int id;
    private String name, department, designation, email, phone;
    private double salary;

    public Employee(int id,String name,String department,String designation,double salary,String email,String phone){
        this.id=id;
        this.name=name;
        this.department=department;
        this.designation=designation;
        this.salary=salary;
        this.email=email;
        this.phone=phone;
    }

    public String getName(){return name;}
    public String getDepartment(){return department;}
    public String getDesignation(){return designation;}
    public double getSalary(){return salary;}
    public String getEmail(){return email;}
    public String getPhone(){return phone;}
}
