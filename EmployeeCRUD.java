import java.sql.*;
import java.util.Scanner;

public class EmployeeCRUD {
    static final String JDBC_URL = "jdbc:mysql://localhost:3306/companydb";
    static final String USER = "root";
    static final String PASS = "yash";  // replace with your actual MySQL password

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(JDBC_URL, USER, PASS)) {
            int choice;

            do {
                System.out.println("\n===== EMPLOYEE MANAGEMENT MENU =====");
                System.out.println("1. Add Employee");
                System.out.println("2. View All Employees");
                System.out.println("3. Update Employee Salary");
                System.out.println("4. Delete Employee");
                System.out.println("5. Search Employee by ID");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        addEmployee(con, sc);
                        break;
                    case 2:
                        viewEmployees(con);
                        break;
                    case 3:
                        updateSalary(con, sc);
                        break;
                    case 4:
                        deleteEmployee(con, sc);
                        break;
                    case 5:
                        searchEmployee(con, sc);
                        break;
                    case 6:
                        System.out.println("Exiting... Thank you!");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } while (choice != 6);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 1️⃣ ADD EMPLOYEE
    private static void addEmployee(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        String sql = "INSERT INTO Employee (Name, Salary) VALUES (?, ?)";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, name);
            pst.setDouble(2, salary);
            int rows = pst.executeUpdate();
            System.out.println(rows + " employee(s) added successfully!");
        }
    }

    // 2️⃣ VIEW EMPLOYEES
    private static void viewEmployees(Connection con) throws SQLException {
        String sql = "SELECT * FROM Employee";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\nEmpID\tName\t\tSalary");
            System.out.println("------------------------------------");
            while (rs.next()) {
                System.out.printf("%d\t%-15s\t%.2f\n",
                        rs.getInt("EmpID"),
                        rs.getString("Name"),
                        rs.getDouble("Salary"));
            }
        }
    }

    // 3️⃣ UPDATE SALARY
    private static void updateSalary(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();
        System.out.print("Enter new Salary: ");
        double salary = sc.nextDouble();

        String sql = "UPDATE Employee SET Salary = ? WHERE EmpID = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setDouble(1, salary);
            pst.setInt(2, id);
            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Salary updated successfully!");
            else
                System.out.println("Employee not found.");
        }
    }

    // 4️⃣ DELETE EMPLOYEE
    private static void deleteEmployee(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM Employee WHERE EmpID = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Employee deleted successfully!");
            else
                System.out.println("Employee not found.");
        }
    }

    // 5️⃣ SEARCH EMPLOYEE
    private static void searchEmployee(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();

        String sql = "SELECT * FROM Employee WHERE EmpID = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    System.out.println("EmpID: " + rs.getInt("EmpID"));
                    System.out.println("Name: " + rs.getString("Name"));
                    System.out.println("Salary: " + rs.getDouble("Salary"));
                } else {
                    System.out.println("Employee not found.");
                }
            }
        }
    }
}
