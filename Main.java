
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        try {
            while (true) {

                System.out.println("\n1. Add Employee");
                System.out.println("2. Display Employees");
                System.out.println("3. Search Employee");
                System.out.println("4. Update Salary");
                System.out.println("5. Delete Employee");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        sc.nextLine();
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter department: ");
                        String dept = sc.nextLine();

                        System.out.print("Enter salary: ");
                        double salary = sc.nextDouble();

                        service.addEmployee(
                            new Employee(name, dept, salary)
                        );
                        break;

                    case 2:
                        service.showEmployees();
                        break;

                    case 3:
                        System.out.print("Enter employee ID: ");
                        service.findEmployee(sc.nextInt());
                        break;

                    case 4:
                        System.out.print("Enter employee ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter new salary: ");
                        double newSalary = sc.nextDouble();

                        service.changeSalary(id, newSalary);
                        break;

                    case 5:
                        System.out.print("Enter employee ID: ");
                        service.removeEmployee(sc.nextInt());
                        break;

                    case 6:
                        System.out.println("Thank you!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
