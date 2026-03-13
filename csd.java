public class csd {
 import java.sql.*;

    public class EmployeeManager {
        // Database credentials
        private static final String URL = "jdbc:mysql://localhost:3306/TEST";
        private static final String USER = "root"; // Change to your username
        private static final String PASS = "password"; // Change to your password

        public static void main(String[] args) {
            Connection conn = null;
            PreparedStatement pstmt = null;
            Statement stmt = null;
            ResultSet rs = null;

            try {
                // 1. Connect to TEST database
                conn = DriverManager.getConnection(URL, USER, PASS);
                System.out.println("Connected to database successfully.");

                // 2. Insert two employee records using PreparedStatement
                String insertSQL = "INSERT INTO employee (id, name, department, salary) VALUES (?, ?, ?, ?)";
                pstmt = conn.prepareStatement(insertSQL);

                // Employee 1
                pstmt.setInt(1, 101);
                pstmt.setString(2, "Amit Sharma");
                pstmt.setString(3, "IT");
                pstmt.setInt(4, 50000);
                pstmt.executeUpdate();

                // Employee 2
                pstmt.setInt(1, 102);
                pstmt.setString(2, "Priya Rai");
                pstmt.setString(3, "HR");
                pstmt.setInt(4, 45000);
                pstmt.executeUpdate();
                System.out.println("Two records inserted successfully.");

                // 3. Update salary of any one employee
                String updateSQL = "UPDATE employee SET salary = ? WHERE id = ?";
                pstmt = conn.prepareStatement(updateSQL);
                pstmt.setInt(1, 55000); // New salary
                pstmt.setInt(2, 101);   // Employee ID
                pstmt.executeUpdate();
                System.out.println("Salary updated for Employee ID 101.");

                // 4. Retrieve and display all employees
                stmt = conn.createStatement();
                rs = stmt.executeQuery("SELECT * FROM employee");

                System.out.println("\n--- Employee List ---");
                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id") +
                            " | Name: " + rs.getString("name") +
                            " | Dept: " + rs.getString("department") +
                            " | Salary: " + rs.getInt("salary"));
                }

            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                // 5. Close all connections and statements properly
                try {
                    if (rs != null) rs.close();
                    if (stmt != null) stmt.close();
                    if (pstmt != null) pstmt.close();
                    if (conn != null) conn.close();
                    System.out.println("\nAll resources closed.");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

}
