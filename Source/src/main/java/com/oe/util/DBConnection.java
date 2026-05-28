package com.oe.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Tiện ích kết nối CSDL SQL Server
 */
public class DBConnection {

    private static final String DRIVER   = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    private static final String URL      = "jdbc:sqlserver://localhost:1433;"
                                         + "databaseName=OE_Entertainment;"
                                         + "encrypt=false;"
                                         + "trustServerCertificate=true;";
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "hieu150807";   // <-- đổi password của bạn

    static {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError("Không tìm thấy SQL Server JDBC Driver: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    public static void close(Connection conn) {
        if (conn != null) {
            try { conn.close(); } catch (SQLException ignored) {}
        }
    }
}
