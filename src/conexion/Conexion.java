package conexion;
import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/login_db";
    private static final String USER = "root";
    private static final String PASSWORD = "salami123";

    public static Connection conectar() {

        Connection con = null;

        try {

            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexion exitosa");

        } catch (Exception e) {

            System.out.println("Error de conexion");
            e.printStackTrace();

        }

        return con;
    }


    public static void main(String[] args) {
        conectar();
    }
}