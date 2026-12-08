package org.example.model.DAO;

import org.example.model.connection.MySQLConnection;
import org.example.model.entity.Cliente;
import org.example.model.entity.Vehiculo;
import org.example.model.entity.Mecanico;
import org.example.model.entity.Reparacion;
import org.example.model.utils.EstadoReparacion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReparacionDAO {

    private static final String SQL_FIND_ALL =
            "SELECT r.*, v.id_cliente, v.matricula, v.marca, " +
                    "v.modelo, v.kilometraje, " +
                    "c.dni, c.nombre AS nombre_cliente, " +
                    "c.apellidos AS apellidos_cliente, " +
                    "c.telefono, c.email, " +
                    "m.nombre AS nombre_mecanico, " +
                    "m.apellidos AS apellidos_mecanico, m.especialidad " +
                    "FROM reparacion r " +
                    "JOIN vehiculo v ON r.id_vehiculo = v.id_vehiculo " +
                    "JOIN cliente c ON v.id_cliente = c.id_cliente " +
                    "JOIN mecanico m ON r.id_mecanico = m.id_mecanico";

    private static final String SQL_FIND_BY_ID =
            SQL_FIND_ALL + " WHERE r.id_reparacion = ?";

    private static final String SQL_SAVE =
            "INSERT INTO reparacion " +
                    "(id_vehiculo, id_mecanico, fecha_entrada, " +
                    "fecha_salida, descripcion, estado, coste_mano_obra) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE reparacion SET id_vehiculo = ?, id_mecanico = ?, " +
                    "fecha_entrada = ?, fecha_salida = ?, descripcion = ?, " +
                    "estado = ?, coste_mano_obra = ? " +
                    "WHERE id_reparacion = ?";

    private static final String SQL_DELETE =
            "DELETE FROM reparacion WHERE id_reparacion = ?";

    private static final String SQL_FIND_BY_ESTADO =
            SQL_FIND_ALL + " WHERE r.estado = ?";

    private static final String SQL_FIND_BY_VEHICULO =
            SQL_FIND_ALL + " WHERE r.id_vehiculo = ? " +
                    "ORDER BY r.fecha_entrada DESC";

    private static final String SQL_FIND_BY_MECANICO =
            SQL_FIND_ALL + " WHERE r.id_mecanico = ?";

    private static final String SQL_FIND_BY_FECHAS =
            SQL_FIND_ALL + " WHERE r.fecha_entrada BETWEEN ? AND ?";

    private static final String SQL_FIND_BY_CLIENTE =
            SQL_FIND_ALL + " WHERE c.id_cliente = ?";

    private static final String SQL_GET_COSTE_TOTAL =
            "SELECT r.coste_mano_obra + " +
                    "COALESCE(SUM(d.cantidad * d.precio_unitario), 0) AS total " +
                    "FROM reparacion r " +
                    "LEFT JOIN detalle_reparacion d " +
                    "ON r.id_reparacion = d.id_reparacion " +
                    "WHERE r.id_reparacion = ? " +
                    "GROUP BY r.id_reparacion, r.coste_mano_obra";


    /**
     * Metodo para obtener todas las reparaciones de la BBDD.
     * @return lista de reparaciones
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Reparacion> findAll() throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Reparacion> reparaciones = new ArrayList<>();

        if (conn == null) {
            return reparaciones;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("dni"),
                        rs.getString("nombre_cliente"),
                        rs.getString("apellidos_cliente"),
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

                Mecanico mecanico = new Mecanico(
                        rs.getInt("id_mecanico"),
                        rs.getString("nombre_mecanico"),
                        rs.getString("apellidos_mecanico"),
                        rs.getString("especialidad")
                );

                Reparacion reparacion = new Reparacion(
                        rs.getInt("id_reparacion"),
                        vehiculo,
                        mecanico,
                        rs.getObject("fecha_entrada", LocalDate.class),
                        rs.getObject("fecha_salida", LocalDate.class),
                        rs.getString("descripcion"),
                        EstadoReparacion.valueOf(rs.getString("estado")),
                        rs.getDouble("coste_mano_obra")
                );

                reparaciones.add(reparacion);
            }
        }

        return reparaciones;
    }


    /**
     * Metodo para buscar una reparacion por su identificador.
     * @param reparacion reparacion que queremos buscar
     * @return reparacion encontrada o null
     * @throws SQLException si hay algun error en la consulta
     */
    public Reparacion findById(Reparacion reparacion)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        Reparacion resultado = null;

        if (conn == null) {
            return resultado;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_ID)) {

            ps.setInt(1, reparacion.getIdReparacion());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Cliente cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre_cliente"),
                            rs.getString("apellidos_cliente"),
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

                    Mecanico mecanico = new Mecanico(
                            rs.getInt("id_mecanico"),
                            rs.getString("nombre_mecanico"),
                            rs.getString("apellidos_mecanico"),
                            rs.getString("especialidad")
                    );

                    resultado = new Reparacion(
                            rs.getInt("id_reparacion"),
                            vehiculo,
                            mecanico,
                            rs.getObject("fecha_entrada", LocalDate.class),
                            rs.getObject("fecha_salida", LocalDate.class),
                            rs.getString("descripcion"),
                            EstadoReparacion.valueOf(rs.getString("estado")),
                            rs.getDouble("coste_mano_obra")
                    );
                }
            }
        }

        return resultado;
    }


    /**
     * Metodo para guardar una reparacion en la BBDD.
     * @param reparacion reparacion que queremos guardar
     * @return true si se ha guardado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean save(Reparacion reparacion) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_SAVE)) {

            ps.setInt(1, reparacion.getVehiculo().getIdVehiculo());
            ps.setInt(2, reparacion.getMecanico().getIdMecanico());
            ps.setDate(3, Date.valueOf(reparacion.getFechaEntrada()));

            if (reparacion.getFechaSalida() == null) {
                ps.setNull(4, java.sql.Types.DATE);
            } else {
                ps.setDate(4, Date.valueOf(reparacion.getFechaSalida()));
            }

            ps.setString(5, reparacion.getDescripcion());
            ps.setString(6, reparacion.getEstado().name());
            ps.setDouble(7, reparacion.getCosteManoObra());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para modificar una reparacion.
     * @param reparacion reparacion con los datos modificados
     * @return true si se ha modificado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean update(Reparacion reparacion) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setInt(1, reparacion.getVehiculo().getIdVehiculo());
            ps.setInt(2, reparacion.getMecanico().getIdMecanico());
            ps.setDate(3, Date.valueOf(reparacion.getFechaEntrada()));

            if (reparacion.getFechaSalida() == null) {
                ps.setNull(4, java.sql.Types.DATE);
            } else {
                ps.setDate(4, Date.valueOf(reparacion.getFechaSalida()));
            }

            ps.setString(5, reparacion.getDescripcion());
            ps.setString(6, reparacion.getEstado().name());
            ps.setDouble(7, reparacion.getCosteManoObra());
            ps.setInt(8, reparacion.getIdReparacion());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para eliminar una reparacion.
     * @param reparacion reparacion que queremos eliminar
     * @return true si se ha eliminado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean delete(Reparacion reparacion) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, reparacion.getIdReparacion());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para buscar reparaciones por su estado.
     * @param estado estado de las reparaciones
     * @return lista de reparaciones encontradas
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Reparacion> findByEstado(EstadoReparacion estado)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Reparacion> reparaciones = new ArrayList<>();

        if (conn == null) {
            return reparaciones;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_ESTADO)) {

            ps.setString(1, estado.name());

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cliente cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre_cliente"),
                            rs.getString("apellidos_cliente"),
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

                    Mecanico mecanico = new Mecanico(
                            rs.getInt("id_mecanico"),
                            rs.getString("nombre_mecanico"),
                            rs.getString("apellidos_mecanico"),
                            rs.getString("especialidad")
                    );

                    Reparacion reparacion = new Reparacion(
                            rs.getInt("id_reparacion"),
                            vehiculo,
                            mecanico,
                            rs.getObject("fecha_entrada", LocalDate.class),
                            rs.getObject("fecha_salida", LocalDate.class),
                            rs.getString("descripcion"),
                            EstadoReparacion.valueOf(rs.getString("estado")),
                            rs.getDouble("coste_mano_obra")
                    );

                    reparaciones.add(reparacion);
                }
            }
        }

        return reparaciones;
    }


    /**
     * Metodo para obtener el historial de reparaciones de un vehiculo.
     * @param vehiculo vehiculo que queremos consultar
     * @return lista de reparaciones del vehiculo
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Reparacion> findByVehiculo(Vehiculo vehiculo)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Reparacion> reparaciones = new ArrayList<>();

        if (conn == null) {
            return reparaciones;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_VEHICULO)) {

            ps.setInt(1, vehiculo.getIdVehiculo());

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cliente cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre_cliente"),
                            rs.getString("apellidos_cliente"),
                            rs.getString("telefono"),
                            rs.getString("email")
                    );

                    Vehiculo vehiculoEncontrado = new Vehiculo(
                            rs.getInt("id_vehiculo"),
                            cliente,
                            rs.getString("matricula"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("kilometraje")
                    );

                    Mecanico mecanico = new Mecanico(
                            rs.getInt("id_mecanico"),
                            rs.getString("nombre_mecanico"),
                            rs.getString("apellidos_mecanico"),
                            rs.getString("especialidad")
                    );

                    Reparacion reparacion = new Reparacion(
                            rs.getInt("id_reparacion"),
                            vehiculoEncontrado,
                            mecanico,
                            rs.getObject("fecha_entrada", LocalDate.class),
                            rs.getObject("fecha_salida", LocalDate.class),
                            rs.getString("descripcion"),
                            EstadoReparacion.valueOf(rs.getString("estado")),
                            rs.getDouble("coste_mano_obra")
                    );

                    reparaciones.add(reparacion);
                }
            }
        }

        return reparaciones;
    }


    /**
     * Metodo para obtener las reparaciones asignadas a un mecanico.
     * @param mecanico mecanico que queremos consultar
     * @return lista de reparaciones del mecanico
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Reparacion> findByMecanico(Mecanico mecanico)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Reparacion> reparaciones = new ArrayList<>();

        if (conn == null) {
            return reparaciones;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_MECANICO)) {

            ps.setInt(1, mecanico.getIdMecanico());

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cliente cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre_cliente"),
                            rs.getString("apellidos_cliente"),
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

                    Mecanico mecanicoEncontrado = new Mecanico(
                            rs.getInt("id_mecanico"),
                            rs.getString("nombre_mecanico"),
                            rs.getString("apellidos_mecanico"),
                            rs.getString("especialidad")
                    );

                    Reparacion reparacion = new Reparacion(
                            rs.getInt("id_reparacion"),
                            vehiculo,
                            mecanicoEncontrado,
                            rs.getObject("fecha_entrada", LocalDate.class),
                            rs.getObject("fecha_salida", LocalDate.class),
                            rs.getString("descripcion"),
                            EstadoReparacion.valueOf(rs.getString("estado")),
                            rs.getDouble("coste_mano_obra")
                    );

                    reparaciones.add(reparacion);
                }
            }
        }

        return reparaciones;
    }


    /**
     * Metodo para obtener reparaciones entre dos fechas de entrada.
     * @param inicio fecha inicial
     * @param fin fecha final
     * @return lista de reparaciones dentro del intervalo
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Reparacion> findByFechas(LocalDate inicio, LocalDate fin)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Reparacion> reparaciones = new ArrayList<>();

        if (conn == null) {
            return reparaciones;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_FECHAS)) {

            ps.setDate(1, Date.valueOf(inicio));
            ps.setDate(2, Date.valueOf(fin));

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cliente cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre_cliente"),
                            rs.getString("apellidos_cliente"),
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

                    Mecanico mecanico = new Mecanico(
                            rs.getInt("id_mecanico"),
                            rs.getString("nombre_mecanico"),
                            rs.getString("apellidos_mecanico"),
                            rs.getString("especialidad")
                    );

                    Reparacion reparacion = new Reparacion(
                            rs.getInt("id_reparacion"),
                            vehiculo,
                            mecanico,
                            rs.getObject("fecha_entrada", LocalDate.class),
                            rs.getObject("fecha_salida", LocalDate.class),
                            rs.getString("descripcion"),
                            EstadoReparacion.valueOf(rs.getString("estado")),
                            rs.getDouble("coste_mano_obra")
                    );

                    reparaciones.add(reparacion);
                }
            }
        }

        return reparaciones;
    }


    /**
     * Metodo para obtener las reparaciones de un cliente.
     * @param cliente cliente que queremos consultar
     * @return lista de reparaciones de sus vehiculos
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Reparacion> findByCliente(Cliente cliente)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Reparacion> reparaciones = new ArrayList<>();

        if (conn == null) {
            return reparaciones;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_CLIENTE)) {

            ps.setInt(1, cliente.getIdCliente());

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cliente propietario = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("dni"),
                            rs.getString("nombre_cliente"),
                            rs.getString("apellidos_cliente"),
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

                    Mecanico mecanico = new Mecanico(
                            rs.getInt("id_mecanico"),
                            rs.getString("nombre_mecanico"),
                            rs.getString("apellidos_mecanico"),
                            rs.getString("especialidad")
                    );

                    Reparacion reparacion = new Reparacion(
                            rs.getInt("id_reparacion"),
                            vehiculo,
                            mecanico,
                            rs.getObject("fecha_entrada", LocalDate.class),
                            rs.getObject("fecha_salida", LocalDate.class),
                            rs.getString("descripcion"),
                            EstadoReparacion.valueOf(rs.getString("estado")),
                            rs.getDouble("coste_mano_obra")
                    );

                    reparaciones.add(reparacion);
                }
            }
        }

        return reparaciones;
    }


    /**
     * Metodo para calcular el coste total de una reparacion.
     * Incluye la mano de obra y los recambios utilizados.
     * @param reparacion reparacion que queremos consultar
     * @return coste total
     * @throws SQLException si hay algun error en la consulta
     */
    public double getCosteTotal(Reparacion reparacion)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        double total = 0.0;

        if (conn == null) {
            return total;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_GET_COSTE_TOTAL)) {

            ps.setInt(1, reparacion.getIdReparacion());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    total = rs.getDouble("total");
                }
            }
        }

        return total;
    }
}