import java.sql.*;

public class DatabaseHelper {
    // CAMBIAR ESTOS DATOS
    private static final String URL = "jdbc:mysql://localhost:3306/mi_base_datos";
    private static final String USER = "root";
    private static final String PASS = "";

    public Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // EJEMPLO DE CONSULTA (SELECT)
    public void buscarUsuario(int id) {
        String sql = "SELECT * FROM usuarios WHERE id = ?";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id); // Reemplaza el primer '?'
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("Usuario: " + rs.getString("nombre"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // EJEMPLO DE MODIFICACIÓN (INSERT/UPDATE/DELETE) CON TRANSACCIÓN
    public void insertarUsuario(String nombre) {
        String sql = "INSERT INTO usuarios (nombre) VALUES (?)";

        try (Connection conn = conectar()) {
            conn.setAutoCommit(false); // Inicio Transacción

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, nombre);
                stmt.executeUpdate();
                conn.commit(); // Confirmar cambios
            } catch (SQLException ex) {
                conn.rollback(); // Deshacer si falla
                ex.printStackTrace();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}