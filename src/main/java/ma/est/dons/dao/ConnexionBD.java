package ma.est.dons.dao;

import java.sql.*;

public class ConnexionBD {
    public static Connection ouvrir() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("JAR MySQL manquant", e);
        }
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/dons", "root", "");
    }
}
