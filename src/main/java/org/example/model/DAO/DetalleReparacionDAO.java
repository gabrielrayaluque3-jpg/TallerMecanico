package org.example.model.DAO;

import org.example.model.connection.MySQLConnection;
import org.example.model.entity.DetalleReparacion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DetalleReparacionDAO {

    private static final String SQL_FIND_ALL =
            "SELECT * FROM detalle_reparacion";

    private static final String SQL_FIND_BY_ID =
            "SELECT * FROM detalle_reparacion " +
                    "WHERE id_reparacion = ? AND id_recambio = ?";

    private static final String SQL_SAVE =
            "INSERT INTO detalle_reparacion " +
                    "(id_reparacion, id_recambio, cantidad, precio_unitario) " +
                    "VALUES (?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE detalle_reparacion SET cantidad = ?, precio_unitario = ? " +
                    "WHERE id_reparacion = ? AND id_recambio = ?";

    private static final String SQL_DELETE =
            "DELETE FROM detalle_reparacion " +
                    "WHERE id_reparacion = ? AND id_recambio = ?";

    private static final String SQL_FIND_BY_REPARACION =
            "SELECT * FROM detalle_reparacion WHERE id_reparacion = ?";

    private static final String SQL_FIND_BY_MATRICULA =
            "SELECT d.* FROM detalle_reparacion d " +
                    "JOIN reparacion r ON d.id_reparacion = r.id_reparacion " +
                    "JOIN vehiculo v ON r.id_vehiculo = v.id_vehiculo " +
                    "WHERE v.matricula = ?";

    private static final String SQL_FIND_BY_REFERENCIA =
            "SELECT d.* FROM detalle_reparacion d " +
                    "JOIN recambio r ON d.id_recambio = r.id_recambio " +
                    "WHERE r.referencia = ?";

    private static final String SQL_GET_TOTAL_RECAMBIOS =
            "SELECT COALESCE(SUM(cantidad * precio_unitario), 0) AS total " +
                    "FROM detalle_reparacion WHERE id_reparacion = ?";
    /**
     * Metodo para obtener todos los detalles de reparacion de la BBDD.
     * @return lista de detalles de reparacion
     * @throws SQLException si hay algun error en la consulta
     */
    public List<DetalleReparacion> findAll() throws SQLException {

        List<DetalleReparacion> detalles = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return detalles;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                detalles.add(new DetalleReparacion(
                        rs.getInt("id_reparacion"),
                        rs.getInt("id_recambio"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precio_unitario")
                ));
            }
        }

        return detalles;
    }


    /**
     * Metodo para obtener un detalle por su clave primaria compuesta.
     * @param idReparacion identificador de la reparacion
     * @param idRecambio identificador del recambio
     * @return detalle encontrado o null
     * @throws SQLException si hay algun error en la consulta
     */
    public DetalleReparacion findById(int idReparacion, int idRecambio)
            throws SQLException {

        DetalleReparacion detalle = null;
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return detalle;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ID)) {

            ps.setInt(1, idReparacion);
            ps.setInt(2, idRecambio);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    detalle = new DetalleReparacion(
                            rs.getInt("id_reparacion"),
                            rs.getInt("id_recambio"),
                            rs.getInt("cantidad"),
                            rs.getDouble("precio_unitario")
                    );
                }
            }
        }

        return detalle;
    }


    /**
     * Metodo para guardar un detalle de reparacion en la BBDD.
     * @param detalle detalle que queremos guardar
     * @return true si se ha guardado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean save(DetalleReparacion detalle) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_SAVE)) {

            ps.setInt(1, detalle.getIdReparacion());
            ps.setInt(2, detalle.getIdRecambio());
            ps.setInt(3, detalle.getCantidad());
            ps.setDouble(4, detalle.getPrecioUnitario());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para modificar un detalle de reparacion.
     * @param detalle detalle con los datos modificados
     * @return true si se ha modificado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean update(DetalleReparacion detalle) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setInt(1, detalle.getCantidad());
            ps.setDouble(2, detalle.getPrecioUnitario());
            ps.setInt(3, detalle.getIdReparacion());
            ps.setInt(4, detalle.getIdRecambio());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para eliminar un detalle de reparacion.
     * @param idReparacion identificador de la reparacion
     * @param idRecambio identificador del recambio
     * @return true si se ha eliminado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean delete(int idReparacion, int idRecambio)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, idReparacion);
            ps.setInt(2, idRecambio);

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }

    }
    /**
     * Metodo para obtener todos los detalles de una reparacion.
     * @param idReparacion identificador de la reparacion
     * @return lista de detalles de la reparacion
     * @throws SQLException si hay algun error en la consulta
     */
    public List<DetalleReparacion> findByReparacion(int idReparacion)
            throws SQLException {

        List<DetalleReparacion> detalles = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return detalles;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_REPARACION)) {

            ps.setInt(1, idReparacion);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    detalles.add(new DetalleReparacion(
                            rs.getInt("id_reparacion"),
                            rs.getInt("id_recambio"),
                            rs.getInt("cantidad"),
                            rs.getDouble("precio_unitario")
                    ));
                }
            }
        }

        return detalles;
    }
    /**
     * Metodo para obtener los detalles de las reparaciones
     * de un vehiculo a partir de su matricula.
     * @param matricula matricula del vehiculo
     * @return lista de detalles de reparacion
     * @throws SQLException si hay algun error en la consulta
     */
    public List<DetalleReparacion> findByMatricula(String matricula)
            throws SQLException {

        List<DetalleReparacion> detalles = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return detalles;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_MATRICULA)) {

            ps.setString(1, matricula);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    detalles.add(new DetalleReparacion(
                            rs.getInt("id_reparacion"),
                            rs.getInt("id_recambio"),
                            rs.getInt("cantidad"),
                            rs.getDouble("precio_unitario")
                    ));
                }
            }
        }

        return detalles;
    }
    /**
     * Metodo para obtener los detalles de reparacion
     * asociados a un recambio.
     * @param referencia referencia del recambio
     * @return lista de detalles encontrados
     * @throws SQLException si hay algun error en la consulta
     */
    public List<DetalleReparacion> findByReferencia(String referencia)
            throws SQLException {

        List<DetalleReparacion> detalles = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return detalles;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_REFERENCIA)) {

            ps.setString(1, referencia);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    detalles.add(new DetalleReparacion(
                            rs.getInt("id_reparacion"),
                            rs.getInt("id_recambio"),
                            rs.getInt("cantidad"),
                            rs.getDouble("precio_unitario")
                    ));
                }
            }
        }

        return detalles;
    }
    /**
     * Metodo para calcular el coste total de los recambios
     * utilizados en una reparacion.
     * @param idReparacion identificador de la reparacion
     * @return coste total de los recambios
     * @throws SQLException si hay algun error en la consulta
     */
    public double getTotalRecambios(int idReparacion)
            throws SQLException {

        double total = 0.0;
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return total;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_GET_TOTAL_RECAMBIOS)) {

            ps.setInt(1, idReparacion);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    total = rs.getDouble("total");
                }
            }
        }

        return total;
    }



}
