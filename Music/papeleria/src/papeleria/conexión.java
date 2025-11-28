package papeleria;

import java.sql.Connection;
import java.sql.DriverManager;

public class conexión {

    private static final String URL = "jdbc:mysql://localhost:3306/Tienda";
    private static final String USER = "root";
    private static final String PASS = "";  // Tu contraseña de MySQL

    public static Connection conectar() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexión exitosa.");
        } catch (Exception e) {
            System.out.println("Error en conexión: " + e.getMessage());
        }
        return con;
    }

    // ----------------------------
    // MÉTODO MAIN AGREGADO AQUÍ
    // ----------------------------
    public static void main(String[] args) {
        conectar();  // Solo probamos la conexión
    }
}

