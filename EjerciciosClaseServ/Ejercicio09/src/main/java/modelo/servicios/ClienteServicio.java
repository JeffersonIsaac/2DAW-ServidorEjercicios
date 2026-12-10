package modelo.servicios;

import modelo.DAO.ClienteDAO;
import modelo.DAO.ConexionBDMariaDB;
import modelo.entidades.Cliente;

import java.sql.SQLException;
import java.util.List;

public class ClienteServicio {
    private ClienteDAO clienteDAO;

    public ClienteServicio(ConexionBDMariaDB conexionBD) throws SQLException {
     conexionBD.prepararConexion();
        clienteDAO = new ClienteDAO(conexionBD);
    }

    public List<Cliente> listarClientes() throws SQLException {
        return clienteDAO.listarClientes();
    }

    private Cliente validarCliente(Cliente cliente) throws SQLException {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }

        if (cliente.getNombre() == null || cliente.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }

        if (cliente.getApellido() == null || cliente.getApellido().trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido no puede estar vacío");
        }

        if (cliente.getEmail() == null || cliente.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("El email no puede estar vacío");
        }

        cliente.setNombre(cliente.getNombre().trim().toLowerCase());
        cliente.setApellido(cliente.getApellido().trim().toLowerCase());
        cliente.setEmail(cliente.getEmail().trim().toLowerCase());

        return cliente;
    }


}
