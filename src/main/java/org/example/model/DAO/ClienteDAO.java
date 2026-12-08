package org.example.model.DAO;


import org.example.model.connection.MySQLConnection;
import org.example.model.entity.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    private static final String SQL_FIND_ALL =
            "SELECT * FROM cliente";

    private static final String SQL_FIND_BY_ID =
            "SELECT * FROM cliente WHERE id_cliente = ?";

    private static final String SQL_SAVE =
            "INSERT INTO cliente (dni, nombre, apellidos, telefono, email) " +
                    "VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE cliente SET dni = ?, nombre = ?, apellidos = ?, " +
                    "telefono = ?, email = ? WHERE id_cliente = ?";

    private static final String SQL_DELETE =
            "DELETE FROM cliente WHERE id_cliente = ?";

    private static final String SQL_FIND_BY_TEXTO =
            "SELECT * FROM cliente " +
                    "WHERE nombre LIKE ? OR apellidos LIKE ? " +
                    "OR dni LIKE ? OR telefono LIKE ?";

    private static final String SQL_FIND_BY_MATRICULA =
            "SELECT c.* FROM cliente c " +
                    "JOIN vehiculo v ON c.id_cliente = v.id_cliente " +
                    "WHERE v.matricula = ?";

    private static final String SQL_FIND_CON_VARIOS_VEHICULOS =
            "SELECT c.* FROM cliente c " +
                    "JOIN vehiculo v ON c.id_cliente = v.id_cliente " +
                    "GROUP BY c.id_cliente " +
                    "HAVING COUNT(v.id_vehiculo) > 1";

    private static final String SQL_FIND_SIN_VEHICULOS =
            "SELECT c.* FROM cliente c " +
                    "LEFT JOIN vehiculo v ON c.id_cliente = v.id_cliente " +
                    "WHERE v.id_vehiculo IS NULL";


    /***
     * Metodo para obtener la lista de clientes que esta en la BBDD
     * @return List<Cliente> lista de clientes que esta en la BBDD
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Cliente> findAll() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();
        if (conn == null) {
            return clientes;
        }
        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                clientes.add(new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("dni"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("telefono"),
                        rs.getString("email")
                ));

            }

        }


        return clientes;
    }

    /**
     * Metodo para obtener un cliente por su id
     *
     * @param idCliente
     * @return un objeto de tipo Cliente del cliente que se encuentra en la BBDD que el id ha coincidido con el idCliente que se pasa por parametro
     * @throws SQLException
     */
    public Cliente findById(int idCliente) throws SQLException {

        Cliente cliente = null;
        Connection conn = MySQLConnection.getConnection();
        if (conn == null) {
            return cliente;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ID)) {

            ps.setInt(1, idCliente);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("telefono"),
                            rs.getString("email")
                    );
                }
            }

            return cliente;
        }
    }

    /**
     * Metodo para guardar un cliente en la BBDD
     *
     * @param cliente
     * @return boolean true si se ha guardado correctamente, false si no se ha guardado correctamente
     * @throws SQLException
     */
    public boolean save(Cliente cliente) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_SAVE)) {

            ps.setString(1, cliente.getDni());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellidos());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getEmail());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }

    /**
     * Metodo para modificar un cliente de la BBDD.
     *
     * @param cliente cliente con los datos modificados
     * @return true si se ha modificado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean update(Cliente cliente) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setString(1, cliente.getDni());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellidos());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getEmail());
            ps.setInt(6, cliente.getIdCliente());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }

    /**
     * Metodo para eliminar un cliente de la BBDD.
     *
     * @param idCliente identificador del cliente
     * @return true si se ha eliminado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean delete(int idCliente) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, idCliente);

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }

    /**
     * Metodo para buscar clientes por nombre, apellidos,
     * dni o telefono.
     * @param texto texto que queremos buscar
     * @return lista de clientes encontrados
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Cliente> findByTexto(String texto) throws SQLException {

        List<Cliente> clientes = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return clientes;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_TEXTO)) {

            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            ps.setString(3, "%" + texto + "%");
            ps.setString(4, "%" + texto + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    clientes.add(new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("telefono"),
                            rs.getString("email")
                    ));
                }
            }
        }

        return clientes;
    }
    /**
     * Metodo para obtener el propietario de un vehiculo.
     * @param matricula matricula del vehiculo
     * @return cliente propietario del vehiculo o null
     * @throws SQLException si hay algun error en la consulta
     */
    public Cliente findByMatricula(String matricula) throws SQLException {

        Cliente cliente = null;
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return cliente;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_MATRICULA)) {

            ps.setString(1, matricula);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("telefono"),
                            rs.getString("email")
                    );
                }
            }
        }

        return cliente;
    }
    /**
     * Metodo para obtener los clientes que tienen
     * mas de un vehiculo.
     * @return lista de clientes con varios vehiculos
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Cliente> findConVariosVehiculos() throws SQLException {

        List<Cliente> clientes = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return clientes;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_CON_VARIOS_VEHICULOS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                clientes.add(new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("dni"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("telefono"),
                        rs.getString("email")
                ));
            }
        }

        return clientes;
    }
    /**
     * Metodo para obtener los clientes que no tienen vehiculos.
     * @return lista de clientes sin vehiculos
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Cliente> findSinVehiculos() throws SQLException {

        List<Cliente> clientes = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return clientes;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_SIN_VEHICULOS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                clientes.add(new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("dni"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("telefono"),
                        rs.getString("email")
                ));
            }
        }

        return clientes;
    }
}
