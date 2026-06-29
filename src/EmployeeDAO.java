import java.sql.*;

public class EmployeeDAO {
    public void addEmployee(Employee e){
        String sql="INSERT INTO employees(name,department,designation,salary,email,phone) VALUES(?,?,?,?,?,?)";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,e.getName());
            ps.setString(2,e.getDepartment());
            ps.setString(3,e.getDesignation());
            ps.setDouble(4,e.getSalary());
            ps.setString(5,e.getEmail());
            ps.setString(6,e.getPhone());
            ps.executeUpdate();
            System.out.println("Employee Added Successfully");
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
