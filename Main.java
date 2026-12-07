import java.sql.*;

public class InsertStudent {

    public static void main(String[] args) {

        try {

            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "password"
            );

            // Step 3: Create Statement
            Statement stmt = con.createStatement();

            // Step 4: Insert Record
            String query =
                "INSERT INTO Student VALUES (1, 'Ravi', 20)";

            int result = stmt.executeUpdate(query);

            // Step 5: Display Result
            if (result > 0) {
                System.out.println(
                    "Record Inserted Successfully"
                );
            }

            // Step 6: Close Connection
            stmt.close();
            con.close();

        }
        catch (Exception e) {

            System.out.println(e);
        }
    }
}