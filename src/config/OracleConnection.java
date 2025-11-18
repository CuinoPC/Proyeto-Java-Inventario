package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class OracleConnection {

    private static OracleConnection instance;
    private Connection connection;

    private final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
    private final String USER = "inventario";
    private final String PASSWORD = "inventario";

    private OracleConnection() {
        connect();
    }

    private void connect() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión a Oracle establecida correctamente");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error al conectar con la base de datos " + e.getMessage());
        }
    }

    public static OracleConnection getInstance() {
        if (instance == null) {
            synchronized (OracleConnection.class) {
                if (instance == null) {
                    instance = new OracleConnection();
                }
            }
        }
        return instance;
    }

    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connect();
            }
        } catch (SQLException e) {
            connect();
        }
        return connection;
    }
}
