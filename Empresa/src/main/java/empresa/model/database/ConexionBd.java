package empresa.model.database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBd {
    public static Connection getConnection() throws SQLException {
        final String USER = "root";
        final String PASS = "1234";
        final String DB_NAME = "empleado_bd";
        final String CONN_URL = "jdbc:mariadb://localhost:3306/" + DB_NAME;

        Connection conn = null;
        try {
            Class.forName("org.mariadb.jdbc.Driver"); //Aseguro que se encuentre el driver
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver de MariaDB no encontrado", e);
        }

        conn = DriverManager.getConnection(CONN_URL, USER, PASS);
        return conn;

    }

    public static void close(Connection conn) throws SQLException {
        if (conn != null)
            conn.close();
    }

    public static void close(Statement st) throws SQLException {
        if (st != null)
            st.close();
    }

    public static void close(ResultSet rs) throws SQLException {
        if (rs != null)
            rs.close();
    }
}
