
package org.example.model.connection;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class MySQLConnection {

    private static Connection conn = null;

    private MySQLConnection() {
    }

    public static synchronized Connection getConnection()
            throws SQLException {

        if (conn == null || conn.isClosed()) {

            Properties properties = new Properties();

            try (FileInputStream file =
                         new FileInputStream("config.properties")) {

                properties.load(file);

                String url = properties.getProperty("db.url");
                String user = properties.getProperty("db.user");
                String password = properties.getProperty("db.password");

                conn = DriverManager.getConnection(url, user, password);

            } catch (IOException ex) {
                throw new SQLException(
                        "Error al leer el archivo de configuración", ex);
            }
        }

        return conn;
    }

    public static synchronized void close() {

        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            } finally {
                conn = null;
            }
        }
    }
}
