import java.sql.*;

public class JDBCInsert {
    public static void main(String[] args) {
        String krishnaDBData = "Krishna Jain";

        String url = "jdbc:mysql://localhost:3306/your_database_name";
        String user = "your_username";
        String password = "your_password";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connection Successful");

            String sql = "INSERT INTO students (name, rollNo) VALUES (?, ?)";
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setString(1, krishnaDBData);
            pstmt.setInt(2, 35109);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Record Inserted");
            }

            pstmt.close();
            con.close();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}
