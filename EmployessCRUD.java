import java.sql.*;
import java.util.*;

public class EmployeeCRUD {

    private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/company",
            "root",
            "yourpassword"
        );
    }

    public static void addEmployee(int id, String name, double salary) {
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO employee VALUES(?,?,?)");
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, salary);
            ps.executeUpdate();
            System.out.println("Employee Added Successfully!");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void updateSalary(int id, double newSalary) {
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement("UPDATE employee SET salary=? WHERE id=?");
            ps.setDouble(1, newSalary);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Salary Updated Successfully!");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void deleteEmployee(int id) {
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM employee WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Employee Deleted Successfully!");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void viewEmployees() {
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM employee");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + "  " +
                    rs.getString(2) + "  " +
                    rs.getDouble(3)
                );
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Employee CRUD Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Salary");
            System.out.println("3. Delete Employee");
            System.out.println("4. View Employees");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                System.out.print("Enter Name: ");
                String name = sc.next();
                System.out.print("Enter Salary: ");
                double sal = sc.nextDouble();
                addEmployee(id, name, sal);
            }

            else if (ch == 2) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                System.out.print("Enter New Salary: ");
                double sal = sc.nextDouble();
                updateSalary(id, sal);
            }

            else if (ch == 3) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                deleteEmployee(id);
            }

            else if (ch == 4) {
                viewEmployees();
            }

            else if (ch == 5) {
                System.out.println("Thank you!");
                System.exit(0);
            }

            else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
