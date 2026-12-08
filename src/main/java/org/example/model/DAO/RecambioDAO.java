
package org.example.model.DAO;

import org.example.model.connection.MySQLConnection;
import org.example.model.entity.Recambio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.example.model.entity.Reparacion;

public class RecambioDAO {

    private static final String SQL_FIND_ALL =
            "SELECT * FROM recambio";

    private static final String SQL_FIND_BY_ID =
            "SELECT * FROM recambio WHERE id_recambio = ?";

    private static final String SQL_SAVE =
            "INSERT INTO recambio (nombre, referencia, precio, stock) " +
                    "VALUES (?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE recambio SET nombre = ?, referencia = ?, " +
                    "precio = ?, stock = ? WHERE id_recambio = ?";

    private static final String SQL_DELETE =
            "DELETE FROM recambio WHERE id_recambio = ?";

    private static final String SQL_FIND_BY_TEXTO =
            "SELECT * FROM recambio " +
                    "WHERE nombre LIKE ? OR referencia LIKE ?";

    private static final String SQL_FIND_STOCK_BAJO =
            "SELECT * FROM recambio WHERE stock <= ? " +
                    "ORDER BY stock ASC";

    private static final String SQL_FIND_BY_PRECIO =
            "SELECT * FROM recambio WHERE precio BETWEEN ? AND ? " +
                    "ORDER BY precio ASC";

    private static final String SQL_FIND_MAS_UTILIZADOS =
            "SELECT r.* FROM recambio r " +
                    "JOIN detalle_reparacion d " +
                    "ON r.id_recambio = d.id_recambio " +
                    "GROUP BY r.id_recambio " +
                    "ORDER BY SUM(d.cantidad) DESC";

    private static final String SQL_FIND_NUNCA_UTILIZADOS =
            "SELECT r.* FROM recambio r " +
                    "LEFT JOIN detalle_reparacion d " +
                    "ON r.id_recambio = d.id_recambio " +
                    "WHERE d.id_recambio IS NULL";

    private static final String SQL_FIND_BY_REPARACION =
            "SELECT r.* FROM recambio r " +
                    "JOIN detalle_reparacion d " +
                    "ON r.id_recambio = d.id_recambio " +
                    "WHERE d.id_reparacion = ?";

    private static final String SQL_DESCONTAR_STOCK =
            "UPDATE recambio SET stock = stock - ? " +
                    "WHERE id_recambio = ? AND stock >= ?";

    private static final String SQL_AUMENTAR_STOCK =
            "UPDATE recambio SET stock = stock + ? " +
                    "WHERE id_recambio = ?";

    private static final String SQL_FIND_BY_MARCA_VEHICULO =
            "SELECT DISTINCT r.* FROM recambio r " +
                    "JOIN detalle_reparacion d ON r.id_recambio = d.id_recambio " +
                    "JOIN reparacion re ON d.id_reparacion = re.id_reparacion " +
                    "JOIN vehiculo v ON re.id_vehiculo = v.id_vehiculo " +
                    "WHERE v.marca LIKE ?";

    /**
     * Metodo para obtener todos los recambios de la BBDD.
     * @return lista de recambios
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Recambio> findAll() throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Recambio> recambios = new ArrayList<>();

        if (conn == null) {
            return recambios;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Recambio recambio = new Recambio(
                        rs.getInt("id_recambio"),
                        rs.getString("nombre"),
                        rs.getString("referencia"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                );

                recambios.add(recambio);
            }
        }

        return recambios;
    }


    /**
     * Metodo para buscar un recambio por su identificador.
     * @param recambio objeto que contiene el id del recambio
     * @return recambio encontrado o null si no existe
     * @throws SQLException si hay algun error en la consulta
     */
    public Recambio findById(Recambio recambio) throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        Recambio resultado = null;

        if (conn == null) {
            return resultado;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ID)) {

            ps.setInt(1, recambio.getIdRecambio());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    resultado = new Recambio(
                            rs.getInt("id_recambio"),
                            rs.getString("nombre"),
                            rs.getString("referencia"),
                            rs.getDouble("precio"),
                            rs.getInt("stock")
                    );
                }
            }
        }

        return resultado;
    }


    /**
     * Metodo para guardar un recambio en la BBDD.
     * @param recambio recambio que queremos guardar
     * @return true si se ha guardado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean save(Recambio recambio) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_SAVE)) {

            ps.setString(1, recambio.getNombre());
            ps.setString(2, recambio.getReferencia());
            ps.setDouble(3, recambio.getPrecio());
            ps.setInt(4, recambio.getStock());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para modificar un recambio de la BBDD.
     * @param recambio recambio con los datos modificados
     * @return true si se ha modificado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean update(Recambio recambio) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setString(1, recambio.getNombre());
            ps.setString(2, recambio.getReferencia());
            ps.setDouble(3, recambio.getPrecio());
            ps.setInt(4, recambio.getStock());
            ps.setInt(5, recambio.getIdRecambio());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para eliminar un recambio de la BBDD.
     * @param recambio recambio que queremos eliminar
     * @return true si se ha eliminado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean delete(Recambio recambio) throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, recambio.getIdRecambio());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }


    /**
     * Metodo para buscar recambios por nombre o referencia.
     * @param texto texto que queremos buscar
     * @return lista de recambios encontrados
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Recambio> findByTexto(String texto) throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Recambio> recambios = new ArrayList<>();

        if (conn == null) {
            return recambios;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_TEXTO)) {

            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Recambio recambio = new Recambio(
                            rs.getInt("id_recambio"),
                            rs.getString("nombre"),
                            rs.getString("referencia"),
                            rs.getDouble("precio"),
                            rs.getInt("stock")
                    );

                    recambios.add(recambio);
                }
            }
        }

        return recambios;
    }


    /**
     * Metodo para buscar recambios con pocas existencias.
     * @param stockMaximo cantidad maxima de stock
     * @return lista de recambios con stock bajo
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Recambio> findStockBajo(int stockMaximo)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Recambio> recambios = new ArrayList<>();

        if (conn == null) {
            return recambios;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_STOCK_BAJO)) {

            ps.setInt(1, stockMaximo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Recambio recambio = new Recambio(
                            rs.getInt("id_recambio"),
                            rs.getString("nombre"),
                            rs.getString("referencia"),
                            rs.getDouble("precio"),
                            rs.getInt("stock")
                    );

                    recambios.add(recambio);
                }
            }
        }

        return recambios;
    }


    /**
     * Metodo para buscar recambios entre dos precios.
     * @param precioMinimo precio minimo
     * @param precioMaximo precio maximo
     * @return lista de recambios dentro del intervalo
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Recambio> findByPrecio(double precioMinimo,
                                       double precioMaximo)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Recambio> recambios = new ArrayList<>();

        if (conn == null) {
            return recambios;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_PRECIO)) {

            ps.setDouble(1, precioMinimo);
            ps.setDouble(2, precioMaximo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Recambio recambio = new Recambio(
                            rs.getInt("id_recambio"),
                            rs.getString("nombre"),
                            rs.getString("referencia"),
                            rs.getDouble("precio"),
                            rs.getInt("stock")
                    );

                    recambios.add(recambio);
                }
            }
        }

        return recambios;
    }


    /**
     * Metodo para obtener los recambios utilizados
     * ordenados de mayor a menor cantidad utilizada.
     * @return lista de recambios ordenados por utilizacion
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Recambio> findMasUtilizados() throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Recambio> recambios = new ArrayList<>();

        if (conn == null) {
            return recambios;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_MAS_UTILIZADOS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Recambio recambio = new Recambio(
                        rs.getInt("id_recambio"),
                        rs.getString("nombre"),
                        rs.getString("referencia"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                );

                recambios.add(recambio);
            }
        }

        return recambios;
    }


    /**
     * Metodo para obtener los recambios que nunca se han utilizado.
     * @return lista de recambios sin detalles de reparacion
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Recambio> findNuncaUtilizados() throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Recambio> recambios = new ArrayList<>();

        if (conn == null) {
            return recambios;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_NUNCA_UTILIZADOS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Recambio recambio = new Recambio(
                        rs.getInt("id_recambio"),
                        rs.getString("nombre"),
                        rs.getString("referencia"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                );

                recambios.add(recambio);
            }
        }

        return recambios;
    }

    /**
     * Metodo para obtener los recambios asociados a una reparacion.
     * @param reparacion reparacion que queremos consultar
     * @return lista de recambios asociados
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Recambio> findByReparacion(Reparacion reparacion) throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Recambio> recambios = new ArrayList<>();

        if (conn == null) {
            return recambios;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_REPARACION)) {

            ps.setInt(1, reparacion.getIdReparacion());

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Recambio recambio = new Recambio(
                            rs.getInt("id_recambio"),
                            rs.getString("nombre"),
                            rs.getString("referencia"),
                            rs.getDouble("precio"),
                            rs.getInt("stock")
                    );

                    recambios.add(recambio);
                }
            }
        }

        return recambios;
    }

    /**
     * Metodo para descontar unidades del stock de un recambio.
     * @param recambio recambio que queremos utilizar
     * @param cantidad cantidad de unidades utilizadas
     * @return true si se ha descontado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean descontarStock(Recambio recambio, int cantidad)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null || cantidad <= 0) {
            return false;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_DESCONTAR_STOCK)) {

            ps.setInt(1, cantidad);
            ps.setInt(2, recambio.getIdRecambio());
            ps.setInt(3, cantidad);

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }

    /**
     * Metodo para aumentar las unidades del stock de un recambio.
     * @param recambio recambio que queremos actualizar
     * @param cantidad cantidad de unidades que queremos devolver
     * @return true si se ha actualizado correctamente
     * @throws SQLException si hay algun error en la consulta
     */
    public boolean aumentarStock(Recambio recambio, int cantidad)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();

        if (conn == null || cantidad <= 0) {
            return false;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_AUMENTAR_STOCK)) {

            ps.setInt(1, cantidad);
            ps.setInt(2, recambio.getIdRecambio());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }

    /**
     * Metodo para obtener los recambios utilizados
     * en vehiculos de una determinada marca.
     * @param marca marca del vehiculo
     * @return lista de recambios utilizados
     * @throws SQLException si hay algun error en la consulta
     */
    public List<Recambio> findByMarcaVehiculo(String marca)
            throws SQLException {

        Connection conn = MySQLConnection.getConnection();
        List<Recambio> recambios = new ArrayList<>();

        if (conn == null) {
            return recambios;
        }

        try (PreparedStatement ps =
                     conn.prepareStatement(SQL_FIND_BY_MARCA_VEHICULO)) {

            ps.setString(1, "%" + marca + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Recambio recambio = new Recambio(
                            rs.getInt("id_recambio"),
                            rs.getString("nombre"),
                            rs.getString("referencia"),
                            rs.getDouble("precio"),
                            rs.getInt("stock")
                    );

                    recambios.add(recambio);
                }
            }
        }

        return recambios;
    }
}
