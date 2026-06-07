package server;

import java.sql.*;

/**
 * StudentDAO.java
 * Course: SE-409 - Advanced Enterprise Java
 * Student: Fahim Reza | ID: 1032
 *
 * Data Access Object — handles all DB operations for students and marks.
 */
public class StudentDAO {

    // Insert a student name and ID into the students table
    public static void insertStudent(int id, String name) {
        String sql = "INSERT INTO students (student_id, student_name) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.setString(2, name);
            stmt.executeUpdate();
            System.out.println("[DB] Student inserted → ID: " + id + " | Name: " + name);

        } catch (SQLException e) {
            System.err.println("[DB Error - insertStudent]: " + e.getMessage());
        }
    }

    // Insert each mark for a student
    public static void insertMarks(int studentId, Integer[] marks) {
        String sql = "INSERT INTO marks (student_id, subject_no, mark_value) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < marks.length; i++) {
                stmt.setInt(1, studentId);
                stmt.setInt(2, i + 1);          // subject_no starts from 1
                stmt.setInt(3, marks[i]);
                stmt.addBatch();
            }
            stmt.executeBatch();
            System.out.println("[DB] Marks inserted for Student ID: " + studentId);

        } catch (SQLException e) {
            System.err.println("[DB Error - insertMarks]: " + e.getMessage());
        }
    }

    // Display all records from student_summary view
    public static void displayAllFromDB() {
        String sql = "SELECT * FROM student_summary";
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║              DATABASE RECORDS (student_summary view)         ║");
        System.out.println("╠══════════╦════════════════════╦══════════╦═══════════════════╣");
        System.out.printf( "║ %-8s ║ %-18s ║ %-8s ║ %-17s ║%n", "ID", "Name", "Subjects", "Average Marks");
        System.out.println("╠══════════╬════════════════════╬══════════╬═══════════════════╣");

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.printf("║ %-8d ║ %-18s ║ %-8d ║ %-17.2f ║%n",
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getInt("total_subjects"),
                        rs.getDouble("average_marks"));
            }
            System.out.println("╚══════════╩════════════════════╩══════════╩═══════════════════╝");

        } catch (SQLException e) {
            System.err.println("[DB Error - displayAllFromDB]: " + e.getMessage());
        }
    }
}
