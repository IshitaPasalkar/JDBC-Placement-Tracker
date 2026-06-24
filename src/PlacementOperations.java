import java.sql.*;
import java.util.Scanner;

public class PlacementOperations {
    public void addStudent() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        String query =
                "INSERT INTO students(student_name) VALUES(?)";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(query);
            ps.setString(1, name);
            int rows = ps.executeUpdate();
            if(rows > 0) {
                System.out.println("Student Added Successfully");
            }
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void viewStudents() {
        String query = "SELECT * FROM students";
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            System.out.println("\nStudent List");
            while(rs.next()) {
                System.out.println(
                        rs.getInt("student_id")
                                + " | "
                                + rs.getString("student_name")
                );
            }
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void addProgress() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();
        System.out.print("Enter Completion Percentage: ");
        int percentage = sc.nextInt();
        String query =
                "INSERT INTO progress(student_id,subject_name,completion_percentage) VALUES(?,?,?)";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(query);
            ps.setInt(1, studentId);
            ps.setString(2, subject);
            ps.setInt(3, percentage);
            int rows = ps.executeUpdate();
            if(rows > 0) {
                System.out.println("Progress Added Successfully");
            }
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void viewProgressReport() {
        String query =
                "SELECT s.student_name, p.subject_name, p.completion_percentage " +
                        "FROM students s " +
                        "JOIN progress p " +
                        "ON s.student_id = p.student_id";
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            System.out.println("\nProgress Report");
            while(rs.next()) {
                System.out.println(
                        rs.getString("student_name")
                                + " | "
                                + rs.getString("subject_name")
                                + " | "
                                + rs.getInt("completion_percentage")
                                + "%"
                );
            }
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void updateProgress() {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DBConnection.getConnection();
            String studentQuery =
                    "SELECT * FROM students";
            Statement st =
                    con.createStatement();
            ResultSet rs =
                    st.executeQuery(studentQuery);
            System.out.println("\nAvailable Students:");
            while(rs.next()) {
                System.out.println(
                        rs.getInt("student_id")
                                + " | "
                                + rs.getString("student_name")
                );
            }
            System.out.print("\nEnter Student ID: ");
            int studentId = sc.nextInt();
            String progressQuery =
                    "SELECT * FROM progress WHERE student_id=?";
            PreparedStatement ps1 =
                    con.prepareStatement(progressQuery);
            ps1.setInt(1, studentId);
            ResultSet progressRs =
                    ps1.executeQuery();
            System.out.println("\nSubjects:");
            while(progressRs.next()) {
                System.out.println(
                        progressRs.getInt("progress_id")
                                + " | "
                                + progressRs.getString("subject_name")
                                + " | "
                                + progressRs.getInt("completion_percentage")
                                + "%"
                );
            }
            System.out.print("\nEnter Progress ID to Update: ");
            int progressId = sc.nextInt();
            System.out.print("Enter New Percentage: ");
            int newPercentage = sc.nextInt();
            String updateQuery =
                    "UPDATE progress SET completion_percentage=? WHERE progress_id=?";
            PreparedStatement ps2 =
                    con.prepareStatement(updateQuery);
            ps2.setInt(1, newPercentage);
            ps2.setInt(2, progressId);
            int rows =
                    ps2.executeUpdate();
            if(rows > 0) {
                System.out.println("\nProgress Updated Successfully");
                String verifyQuery =
                        "SELECT * FROM progress WHERE progress_id=?";
                PreparedStatement ps3 =
                        con.prepareStatement(verifyQuery);
                ps3.setInt(1, progressId);
                ResultSet verifyRs =
                        ps3.executeQuery();
                while(verifyRs.next()) {
                    System.out.println(
                            verifyRs.getString("subject_name")
                                    + " | "
                                    + verifyRs.getInt("completion_percentage")
                                    + "%"
                    );
                }
            }
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void weakSubjects() {

        String query =
                "SELECT * FROM progress WHERE completion_percentage < 50";

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while(rs.next()) {

                System.out.println(
                        rs.getString("subject_name")
                                + " | "
                                + rs.getInt("completion_percentage")
                                + "%"
                );
            }

        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void strongSubjects() {

        String query =
                "SELECT * FROM progress WHERE completion_percentage >= 80";

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while(rs.next()) {

                System.out.println(
                        rs.getString("subject_name")
                                + " | "
                                + rs.getInt("completion_percentage")
                                + "%"
                );
            }

        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteProgress() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Progress ID: ");

        int id = sc.nextInt();

        String query =
                "DELETE FROM progress WHERE progress_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Deleted Successfully");
            }

        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }

}