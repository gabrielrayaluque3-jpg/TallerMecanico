
package org.example.model.DAO;

import org.example.model.connection.MySQLConnection;
import org.example.model.entity.Cliente;
import org.example.model.entity.Vehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO {

    private static final String SQL_FIND_ALL =
            "SELECT v.*, c.dni, c.nombre, c.apellidos, c.telefono, c.email " +
                    "FROM vehiculo v " +
                    "JOIN cliente c ON v.id_cliente = c.id_cliente";

    private static final String SQL_FIND_BY_ID =
            SQL_FIND_ALL + " WHERE v.id_vehiculo = ?";

    private static final String SQL_SAVE =
            "INSERT INTO vehiculo " +
                    "(id_cliente, matricula, marca, modelo, kilometraje) " +
                    "VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE vehiculo SET id_cliente = ?, matricula = ?, " +
                    "marca = ?, modelo = ?, kilometraje = ? " +
                    "WHERE id_vehiculo = ?";

    private static final String SQL_DELETE =
            "DELETE FROM vehiculo WHERE id_vehiculo = ?";

    private static final String SQL_FIND_BY_MATRICULA =
            SQL_FIND_ALL + " WHERE v.matricula = ?";

    private static final String SQL_FIND_BY_MARCA =
            SQL_FIND_ALL + " WHERE v.marca LIKE ?";

    private static final String SQL_FIND_BY_CLIENTE =
            SQL_FIND_ALL + " WHERE c.id_cliente = ?";

    private static final String SQL_FIND_BY_KILOMETRAJE =
            SQL_FIND_ALL +
                    " WHERE v.kilometraje BETWEEN ? AND ? " +
                    "ORDER BY v.kilometraje ASC";

    private static final String SQL_FIND_SIN_REPARACIONES =
            SQL_FIND_ALL +
                    " LEFT JOIN reparacion r ON v.id_vehiculo = r.id_vehiculo " +
                    "WHERE r.id_reparacion IS NULL";

    private static final String SQL_FIND_BY_FILTROS =
            SQL_FIND_ALL +
                    " WHERE v.marca LIKE ? AND v.modelo LIKE ? " +
                    "AND v.kilometraje BETWEEN ? AND ?";


    /**
     * Metodo para obtener todos los vehiculos de la BBDD
     * junto con los datos de sus propietarios.
     * @return lista de vehiculos
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Vehiculo> findAll() throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Vehiculo> vehiculos = new ArrayList<>();

        if (conn == null) {
            return vehiculos;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("dni"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("telefono"),
                        rs.getString("email")
                );

                Vehiculo vehiculo = new Vehiculo(
                        rs.getInt("id_vehiculo"),
                        cliente,
                        rs.getString("matricula"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("kilometraje")
                );

                vehiculos.add(vehiculo);
            }
        }

        return vehiculos;
    }


    /**
     * Metodo para buscar un vehiculo por su identificador.
     * @param vehiculo objeto que contiene el id del vehiculo
     * @return vehiculo encontrado o null
     * @throws SQLException si hay algun error en la consulta
     */
    public Vehiculo findById(Vehiculo vehiculo) throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        Vehiculo resultado = null;

        if (conn == null) {
            return resultado;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ID)) {

            ps.setInt(1, vehiculo.getIdVehiculo());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Cliente cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("telefono"),
                            rs.getString("email")
                    );

                    resultado = new Vehiculo(
                            rs.getInt("id_vehiculo"),
                            cliente,
                            rs.getString("matricula"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("kilometraje")
                    );
                }
            }
        }

        return resultado;
    }


    /**
     * Metodo para guardar un vehiculo en la BBDD.
     * @param vehiculo vehiculo que queremos guardar
     * @return true si se ha guardado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean save(Vehiculo vehiculo) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_SAVE)) {

            ps.setInt(1, vehiculo.getCliente().getIdCliente());
            ps.setString(2, vehiculo.getMatricula());
            ps.setString(3, vehiculo.getMarca());
            ps.setString(4, vehiculo.getModelo());
            ps.setInt(5, vehiculo.getKilometraje());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para modificar un vehiculo de la BBDD.
     * @param vehiculo vehiculo con los datos modificados
     * @return true si se ha modificado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean update(Vehiculo vehiculo) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setInt(1, vehiculo.getCliente().getIdCliente());
            ps.setString(2, vehiculo.getMatricula());
            ps.setString(3, vehiculo.getMarca());
            ps.setString(4, vehiculo.getModelo());
            ps.setInt(5, vehiculo.getKilometraje());
            ps.setInt(6, vehiculo.getIdVehiculo());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para eliminar un vehiculo de la BBDD.
     * @param vehiculo vehiculo que queremos eliminar
     * @return true si se ha eliminado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean delete(Vehiculo vehiculo) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, vehiculo.getIdVehiculo());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para buscar un vehiculo por su matricula.
     * @param matricula matricula del vehiculo
     * @return vehiculo encontrado o null
     * @throws SQLException si hay algun error en la consulta
     */
    public Vehiculo findByMatricula(String matricula)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        Vehiculo vehiculo = null;

        if (conn == null) {
            return vehiculo;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_MATRICULA)) {

            ps.setString(1, matricula);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Cliente cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("telefono"),
                            rs.getString("email")
                    );

                    vehiculo = new Vehiculo(
                            rs.getInt("id_vehiculo"),
                            cliente,
                            rs.getString("matricula"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("kilometraje")
                    );
                }
            }
        }

        return vehiculo;
    }


    /**
     * Metodo para buscar vehiculos por su marca.
     * @param marca marca que queremos buscar
     * @return lista de vehiculos encontrados
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Vehiculo> findByMarca(String marca) throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Vehiculo> vehiculos = new ArrayList<>();

        if (conn == null) {
            return vehiculos;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_MARCA)) {

            ps.setString(1, "%" + marca + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cliente cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("telefono"),
                            rs.getString("email")
                    );

                    Vehiculo vehiculo = new Vehiculo(
                            rs.getInt("id_vehiculo"),
                            cliente,
                            rs.getString("matricula"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("kilometraje")
                    );

                    vehiculos.add(vehiculo);
                }
            }
        }

        return vehiculos;
    }


    /**
     * Metodo para obtener los vehiculos de un cliente.
     * @param cliente cliente propietario de los vehiculos
     * @return lista de vehiculos del cliente
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Vehiculo> findByCliente(Cliente cliente)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Vehiculo> vehiculos = new ArrayList<>();

        if (conn == null) {
            return vehiculos;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_CLIENTE)) {

            ps.setInt(1, cliente.getIdCliente());

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cliente propietario = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("telefono"),
                            rs.getString("email")
                    );

                    Vehiculo vehiculo = new Vehiculo(
                            rs.getInt("id_vehiculo"),
                            propietario,
                            rs.getString("matricula"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("kilometraje")
                    );

                    vehiculos.add(vehiculo);
                }
            }
        }

        return vehiculos;
    }


    /**
     * Metodo para buscar vehiculos por un intervalo de kilometraje.
     * @param minimo kilometraje minimo
     * @param maximo kilometraje maximo
     * @return lista de vehiculos dentro del intervalo
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Vehiculo> findByKilometraje(int minimo, int maximo)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Vehiculo> vehiculos = new ArrayList<>();

        if (conn == null) {
            return vehiculos;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_KILOMETRAJE)) {

            ps.setInt(1, minimo);
            ps.setInt(2, maximo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cliente cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("telefono"),
                            rs.getString("email")
                    );

                    Vehiculo vehiculo = new Vehiculo(
                            rs.getInt("id_vehiculo"),
                            cliente,
                            rs.getString("matricula"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("kilometraje")
                    );

                    vehiculos.add(vehiculo);
                }
            }
        }

        return vehiculos;
    }


    /**
     * Metodo para obtener los vehiculos que nunca se han reparado.
     * @return lista de vehiculos sin reparaciones
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Vehiculo> findSinReparaciones() throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Vehiculo> vehiculos = new ArrayList<>();

        if (conn == null) {
            return vehiculos;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_SIN_REPARACIONES);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("dni"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("telefono"),
                        rs.getString("email")
                );

                Vehiculo vehiculo = new Vehiculo(
                        rs.getInt("id_vehiculo"),
                        cliente,
                        rs.getString("matricula"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("kilometraje")
                );

                vehiculos.add(vehiculo);
            }
        }

        return vehiculos;
    }


    /**
     * Metodo para buscar vehiculos mediante varios filtros.
     * @param marca marca del vehiculo
     * @param modelo modelo del vehiculo
     * @param minimo kilometraje minimo
     * @param maximo kilometraje maximo
     * @return lista de vehiculos que cumplen los filtros
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Vehiculo> findByFiltros(String marca, String modelo,
                                        int minimo, int maximo)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Vehiculo> vehiculos = new ArrayList<>();

        if (conn == null) {
            return vehiculos;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_FILTROS)) {

            ps.setString(1, "%" + marca + "%");
            ps.setString(2, "%" + modelo + "%");
            ps.setInt(3, minimo);
            ps.setInt(4, maximo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cliente cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("telefono"),
                            rs.getString("email")
                    );

                    Vehiculo vehiculo = new Vehiculo(
                            rs.getInt("id_vehiculo"),
                            cliente,
                            rs.getString("matricula"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("kilometraje")
                    );

                    vehiculos.add(vehiculo);
                }
            }
        }

        return vehiculos;
    }
}
