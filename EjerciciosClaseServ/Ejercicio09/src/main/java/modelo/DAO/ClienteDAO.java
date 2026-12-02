package modelo.DAO;

import modelo.DAO.interfaces.ConexionBD;
import modelo.entidades.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    private final ConexionBD conexionMariaDB;

    public ClienteDAO( ConexionBD conexionMariaDB) {
        this.conexionMariaDB = conexionMariaDB;
    }

    public List<Cliente> listarClientes() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, email FROM cliente ORDER BY id";
        try (Connection conexion = conexionMariaDB.abrirConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet filas = sentencia.executeQuery()){
            while (filas.next()){
                clientes.add(leerCliente(filas));
            }
            return clientes;
        }

    }


    private Cliente leerCliente( ResultSet filas) throws SQLException{
        Cliente cliente = new Cliente();
                cliente.setId(filas.getLong("id"));
                cliente.setNombre(filas.getString("nombre"));
                cliente.setApellido(filas.getString("apellido"));
                cliente.setEmail(filas.getString("email"));
        return cliente;
    }
}
