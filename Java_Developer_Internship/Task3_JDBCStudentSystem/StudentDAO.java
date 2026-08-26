import java.sql.*;
import java.util.*;

public class StudentDAO {

    public static void addStudent(Student student) {
        String query = "INSERT INTO students VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
             
            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());

            ps.executeUpdate();
            System.out.println("Student added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public static void updateStudentName(int id, String newName) {
        String query = "UPDATE students SET name = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
             
             ps.setString(1, newName);
             ps.setInt(2, id);
             int rows = ps.executeUpdate();
             if (rows > 0) {
                 System.out.println("Student updated successfully.");
             } else {
                 System.out.println("Student not found.");
             }
        } catch (Exception e) {
             e.printStackTrace();
        }
    }
    
    public static void deleteStudent(int id) {
        String query = "DELETE FROM students WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
             
             ps.setInt(1, id);
             int rows = ps.executeUpdate();
             if (rows > 0) {
                 System.out.println("Student deleted successfully.");
             } else {
                 System.out.println("Student not found.");
             }
        } catch (Exception e) {
             e.printStackTrace();
        }
    }
}
