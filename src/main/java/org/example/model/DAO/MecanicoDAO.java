package org.example.model.DAO;

import org.example.model.connection.MySQLConnection;
import org.example.model.entity.Mecanico;
import org.example.model.utils.EstadoReparacion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



public class MecanicoDAO {

    private static final String SQL_FIND_ALL =
            "SELECT * FROM mecanico";

    private static final String SQL_FIND_BY_ID =
            "SELECT * FROM mecanico WHERE id_mecanico = ?";

    private static final String SQL_SAVE =
            "INSERT INTO mecanico (nombre, apellidos, especialidad) " +
                    "VALUES (?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE mecanico SET nombre = ?, apellidos = ?, especialidad = ? " +
                    "WHERE id_mecanico = ?";

    private static final String SQL_DELETE =
            "DELETE FROM mecanico WHERE id_mecanico = ?";

    private static final String SQL_FIND_BY_NOMBRE =
            "SELECT * FROM mecanico " +
                    "WHERE nombre LIKE ? OR apellidos LIKE ?";

    private static final String SQL_FIND_BY_ESPECIALIDAD =
            "SELECT * FROM mecanico WHERE especialidad LIKE ?";

    private static final String SQL_FIND_BY_ESTADO_REPARACION =
            "SELECT DISTINCT m.* FROM mecanico m " +
                    "JOIN reparacion r ON m.id_mecanico = r.id_mecanico " +
                    "WHERE r.estado = ?";

    private static final String SQL_FIND_SIN_REPARACIONES =
            "SELECT m.* FROM mecanico m " +
                    "LEFT JOIN reparacion r ON m.id_mecanico = r.id_mecanico " +
                    "WHERE r.id_reparacion IS NULL";

    private static final String SQL_FIND_CON_MINIMO_REPARACIONES =
            "SELECT m.* FROM mecanico m " +
                    "LEFT JOIN reparacion r ON m.id_mecanico = r.id_mecanico " +
                    "GROUP BY m.id_mecanico " +
                    "HAVING COUNT(r.id_reparacion) >= ? " +
                    "ORDER BY COUNT(r.id_reparacion) DESC";

    /**
     * Metodo para obtener todos los mecanicos de la BBDD.
     * @return lista de mecanicos
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Mecanico> findAll() throws SQLException {

        List<Mecanico> mecanicos = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return mecanicos;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                mecanicos.add(new Mecanico(
                        rs.getInt("id_mecanico"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("especialidad")
                ));
            }
        }

        return mecanicos;
    }


    /**
     * Metodo para obtener un mecanico por su id.
     * @param idMecanico identificador del mecanico
     * @return mecanico encontrado o null
     * @throws SQLException si hay algun error en la consulta
     */
    public Mecanico findById(int idMecanico) throws SQLException {

        Mecanico mecanico = null;
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return mecanico;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ID)) {

            ps.setInt(1, idMecanico);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    mecanico = new Mecanico(
                            rs.getInt("id_mecanico"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("especialidad")
                    );
                }
            }
        }

        return mecanico;
    }


    /**
     * Metodo para guardar un mecanico en la BBDD.
     * @param mecanico mecanico que queremos guardar
     * @return true si se ha guardado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean save(Mecanico mecanico) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_SAVE)) {

            ps.setString(1, mecanico.getNombre());
            ps.setString(2, mecanico.getApellidos());
            ps.setString(3, mecanico.getEspecialidad());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para modificar un mecanico de la BBDD.
     * @param mecanico mecanico con los datos modificados
     * @return true si se ha modificado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean update(Mecanico mecanico) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setString(1, mecanico.getNombre());
            ps.setString(2, mecanico.getApellidos());
            ps.setString(3, mecanico.getEspecialidad());
            ps.setInt(4, mecanico.getIdMecanico());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para eliminar un mecanico de la BBDD.
     * @param idMecanico identificador del mecanico
     * @return true si se ha eliminado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean delete(int idMecanico) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, idMecanico);

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }

    /**
     * Metodo para buscar mecanicos por nombre o apellidos.
     * @param nombre nombre o apellidos que queremos buscar
     * @return lista de mecanicos encontrados
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Mecanico> findByNombre(String nombre) throws SQLException {

        List<Mecanico> mecanicos = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return mecanicos;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_NOMBRE)) {

            ps.setString(1, "%" + nombre + "%");
            ps.setString(2, "%" + nombre + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    mecanicos.add(new Mecanico(
                            rs.getInt("id_mecanico"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("especialidad")
                    ));
                }
            }
        }

        return mecanicos;
    }
    /**
     * Metodo para buscar mecanicos por especialidad.
     * @param especialidad especialidad que queremos buscar
     * @return lista de mecanicos encontrados
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Mecanico> findByEspecialidad(String especialidad)
            throws SQLException {

        List<Mecanico> mecanicos = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return mecanicos;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ESPECIALIDAD)) {

            ps.setString(1, "%" + especialidad + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    mecanicos.add(new Mecanico(
                            rs.getInt("id_mecanico"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("especialidad")
                    ));
                }
            }
        }

        return mecanicos;
    }
    /**
     * Metodo para obtener mecanicos con reparaciones
     * de un estado determinado.
     * @param estado estado de la reparacion
     * @return lista de mecanicos encontrados
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Mecanico> findByEstadoReparacion(EstadoReparacion estado)
            throws SQLException {

        List<Mecanico> mecanicos = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return mecanicos;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ESTADO_REPARACION)) {

            ps.setString(1, estado.name());

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    mecanicos.add(new Mecanico(
                            rs.getInt("id_mecanico"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("especialidad")
                    ));
                }
            }
        }

        return mecanicos;
    }
    /**
     * Metodo para obtener los mecanicos que no tienen
     * ninguna reparacion asignada.
     * @return lista de mecanicos sin reparaciones
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Mecanico> findSinReparaciones() throws SQLException {

        List<Mecanico> mecanicos = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return mecanicos;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_SIN_REPARACIONES);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                mecanicos.add(new Mecanico(
                        rs.getInt("id_mecanico"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("especialidad")
                ));
            }
        }

        return mecanicos;
    }
    /**
     * Metodo para obtener mecanicos con un numero minimo
     * de reparaciones asignadas.
     * @param minimo numero minimo de reparaciones
     * @return lista de mecanicos que cumplen la condicion
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Mecanico> findConMinimoReparaciones(int minimo)
            throws SQLException {

        List<Mecanico> mecanicos = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return mecanicos;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_CON_MINIMO_REPARACIONES)) {

            ps.setInt(1, minimo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    mecanicos.add(new Mecanico(
                            rs.getInt("id_mecanico"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("especialidad")
                    ));
                }
            }
        }

        return mecanicos;
    }
}
