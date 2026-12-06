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



}
