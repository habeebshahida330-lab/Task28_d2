
import java.sql.*;
import java.util.*;

class Student {

    int id;
    String name;
    String department;
    double marks;

    Student(int id, String name, String department, double marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " " + name + " " +
                           department + " " + marks);
    }
}

public class StudentArrayList {

    static ArrayList<Student> students = new ArrayList<>();

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/student_db",
            "root",
            "admin@123"
        );
    }

    // Retrieve records and refresh ArrayList
    static void loadStudents() throws SQLException {

        students.clear();

        String sql = "SELECT * FROM students";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                students.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getDouble("marks")
                ));
            }
        }
    }

    // Display all students
    static void displayStudents() {

        for (Student s : students) {
            s.display();
        }
    }

    // Search by department
    static void searchDepartment(String department) {

        for (Student s : students) {
            if (s.department.equalsIgnoreCase(department)) {
                s.display();
            }
        }
    }

    // Find highest marks
    static void highestMarks() {

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        Student highest = students.get(0);

        for (Student s : students) {
            if (s.marks > highest.marks) {
                highest = s;
            }
        }

        System.out.println("Highest marks student:");
        highest.display();
    }

    // Insert new student
    static void insertStudent(String name, String dept, double marks)
            throws SQLException {

        String sql = "INSERT INTO students(name, department, marks) VALUES (?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, dept);
            ps.setDouble(3, marks);

            ps.executeUpdate();
            System.out.println("Student inserted successfully!");
        }

        // Refresh ArrayList after insertion
        loadStudents();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            loadStudents();

            System.out.println("All Students:");
            displayStudents();

            System.out.print("\nEnter department to search: ");
            String dept = sc.nextLine();

            System.out.println("Students in " + dept + ":");
            searchDepartment(dept);

            highestMarks();

            System.out.print("\nEnter new student name: ");
            String name = sc.nextLine();

            System.out.print("Enter department: ");
            String department = sc.nextLine();

            System.out.print("Enter marks: ");
            double marks = sc.nextDouble();

            insertStudent(name, department, marks);

            System.out.println("\nUpdated Student List:");
            displayStudents();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
