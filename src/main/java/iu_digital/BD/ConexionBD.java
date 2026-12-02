package iu_digital.BD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {

    private static final String URL = "jdbc:sqlite:pedidos.db";

    public static String conectarYVerificar() {
        try (Connection conn = obtenerConexion(URL);
             Statement stmt = conn.createStatement()) {

            if (conn != null && !conn.isClosed()) {
                stmt.execute("CREATE TABLE IF NOT EXISTS pedidos (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "monto_original REAL, " +
                        "monto_final REAL)");
                return "✅ Conexión exitosa a la base de datos local (pedidos.db).\n";
            }
            return "⚠️ No se pudo establecer la conexión.\n";

        } catch (ClassNotFoundException ex) {
            return "❌ Fallo del driver: no se encontró el controlador JDBC.\n" + ex.getMessage() + "\n";
        } catch (SQLException ex) {
            return "❌ Fallo de conexión SQL: " + ex.getMessage() + "\n";
        }
    }

    private static Connection obtenerConexion(String url)
            throws ClassNotFoundException, SQLException {
        if (url.startsWith("jdbc:sqlite:")) {
            Class.forName("org.sqlite.JDBC");
        }
        return DriverManager.getConnection(url);
    }
}