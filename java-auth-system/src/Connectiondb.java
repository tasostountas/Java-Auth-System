import java.sql.Connection;
import java.sql.DriverManager; //Διαχειριζεται τους drivers και δημιουργει τις συνδεσεις
import java.sql.SQLException; // Εξαιρεσεις


public class Connectiondb {
    private static final String URL = "jdbc:mysql://localhost:3308/javasystemdb"; // πρωτοκολλο επικοινωνιας
    private static final String USER = "root";
    private static final String PASSWORD = "";


    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
