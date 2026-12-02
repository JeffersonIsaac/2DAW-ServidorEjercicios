package modelo.DAO.interfaces;

import java.sql.Connection;
import java.sql.SQLException;

public interface ConexionBD {

    Connection abrirConexion() throws SQLException;

    void prepararConexion() throws SQLException;
 //   void cerrarConexion() throws SQLException;

}
