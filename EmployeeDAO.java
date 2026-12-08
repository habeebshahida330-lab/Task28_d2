
import java.sql.*;
import java.util.*;

public class EmployeeDAO {

    // Insert employee
    public void insertEmployee(Employee e) throws SQLException {

        String sql = "INSERT INTO employees(name, department, salary) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getDepartment());
            ps.setDouble(3, e.getSalary());

            ps.executeUpdate();
            System.out.println("Employee inserted successfully!");
        }
    }

    // Retrieve all employees
    public void displayEmployees() throws SQLException {

        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Employee e = new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                e.display();
            }
        }
    }

    // Search employee by ID
    public void searchEmployee(int id) throws SQLException {

        String sql = "SELECT * FROM employees WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Employee e = new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                e.display();
            } else {
                System.out.println("Employee not found!");
            }
        }
    }

    // Update salary
    public void updateSalary(int id, double salary) throws SQLException {

        String sql = "UPDATE employees SET salary = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Salary updated!");
            else
                System.out.println("Employee not found!");
        }
    }

    // Delete employee
    public void deleteEmployee(int id) throws SQLException {

        String sql = "DELETE FROM employees WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee deleted!");
            else
                System.out.println("Employee not found!");
        }
    }
}
