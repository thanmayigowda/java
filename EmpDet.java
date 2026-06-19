package Libraries.JavaFolder;
import java.sql.*;
import java.util.Scanner;

public class EmpDet {
    Scanner sc = new Scanner(System.in);
    String url = "jdbc:mysql://localhost:3306/MIT";
    String user = "root";
    String password = "root";
    public static void main(String args[]) {
        EmpDet obj = new EmpDet();
        while (true) {
            System.out.println("\n===== EMPLOYEE MENU =====");
            System.out.println("1 --> Add Employee");
            System.out.println("2 --> Display Employee Data");
            System.out.println("3 --> Update Salary");
            System.out.println("4 --> Delete Employee");
            System.out.println("5 --> Display Column Names");
            System.out.println("6 --> Exit");
            System.out.print("Enter Choice: ");
            int ch = obj.sc.nextInt();
            switch (ch) {
                case 1:
                    obj.addDetails();
                    break;
                case 2:
                    obj.displayData();
                    break;
                case 3:
                    obj.updateDetails();
                    break;
                case 4:
                    obj.deleteDetails();
                    break;
                case 5:
                    obj.displayColumns();
                    break;
                case 6:
                    System.out.println("Program Ended");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
    public void addDetails() {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            PreparedStatement p =conn.prepareStatement("insert into EmpDet values(?,?,?,?,?)");
            System.out.print("Enter Emp ID: ");
            p.setInt(1, sc.nextInt());
            System.out.print("Enter Emp Name: ");
            p.setString(2, sc.next());
            System.out.print("Enter Job Role: ");
            p.setString(3, sc.next());
            System.out.print("Enter Salary: ");
            p.setInt(4, sc.nextInt());
            System.out.print("Enter Hire Date (YYYY-MM-DD): ");
            p.setString(5, sc.next());
            int a = p.executeUpdate();
            System.out.println(a + " Record Inserted Successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void displayData() {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("select * from Emp");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + "  " +
                        rs.getString("emp_name") + "  " +
                        rs.getString("emp_jobrole") + "  " +
                        rs.getInt("salary") + "  " +
                        rs.getString("hiredate"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateDetails() {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            System.out.print("Enter New Salary: ");
            int sal = sc.nextInt();
            PreparedStatement ps =conn.prepareStatement("update EmpDet set salary=? where emp_id=?");
            ps.setInt(1, sal);
            ps.setInt(2, id);
            int b = ps.executeUpdate();
            System.out.println(b + " Record Updated");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void deleteDetails() {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.print("Enter Employee ID to Delete: ");
            int id = sc.nextInt();
            PreparedStatement ps =conn.prepareStatement("delete from EmpDet where emp_id=?");
            ps.setInt(1, id);
            int c = ps.executeUpdate();
            System.out.println(c + " Record Deleted");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void displayColumns() {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("select * from EmpDet");
            ResultSetMetaData md = rs.getMetaData();
            int count = md.getColumnCount();
            System.out.println("Column Names:");
            for (int i = 1; i <= count; i++) {
                System.out.println(md.getColumnName(i));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
