package modelo.DAO;

import modelo.DAO.interfaces.ConexionBD;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBDMariaDB implements ConexionBD {
    private static final String URL = "jdbc:mariadb://localhost:3306/dwes_09";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "";

    @Override
    public Connection abrirConexion() throws SQLException {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
        }catch(ClassNotFoundException e){
            throw new SQLException("No se encuentra el controlador de MariaDB.",e);
        }return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }

    @Override
    public void prepararConexion() throws SQLException {
        try (Connection conexion = abrirConexion()) {
            if (!conexion.isValid(5)) {
                throw new SQLException("La conexión con MariaDB no es válida.");
            }
        }
    }
}
