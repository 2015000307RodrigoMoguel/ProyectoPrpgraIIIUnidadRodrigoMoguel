
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;


public class conexion {
    public static Connection connect(){
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/CompuMax","root","");
            JOptionPane.showMessageDialog(null, "conexion exitosa");
            return conn;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "conexion fallida");
            return null;
        }
    }
}
