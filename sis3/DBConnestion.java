package sis3;

import java.sql.*;

public class DBConnestion {
    private static final String url = "jdbc:postgresql://localhost:5432/users";
    private static final String username = "public1";
    private static final String password = "tiger";



    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }


}
