import java.util.*;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        EmployeeDAO dao=new EmployeeDAO();

        System.out.print("Name: ");
        String name=sc.nextLine();
        System.out.print("Department: ");
        String dept=sc.nextLine();
        System.out.print("Designation: ");
        String des=sc.nextLine();
        System.out.print("Salary: ");
        double sal=sc.nextDouble();
        sc.nextLine();
        System.out.print("Email: ");
        String email=sc.nextLine();
        System.out.print("Phone: ");
        String phone=sc.nextLine();

        Employee e=new Employee(0,name,dept,des,sal,email,phone);
        dao.addEmployee(e);
        sc.close();
    }
}
