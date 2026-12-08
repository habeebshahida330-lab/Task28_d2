
import java.sql.SQLException;

public class EmployeeService {

    EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee e) throws SQLException {
        dao.insertEmployee(e);
    }

    public void showEmployees() throws SQLException {
        dao.displayEmployees();
    }

    public void findEmployee(int id) throws SQLException {
        dao.searchEmployee(id);
    }

    public void changeSalary(int id, double salary) throws SQLException {
        dao.updateSalary(id, salary);
    }

    public void removeEmployee(int id) throws SQLException {
        dao.deleteEmployee(id);
    }
}
