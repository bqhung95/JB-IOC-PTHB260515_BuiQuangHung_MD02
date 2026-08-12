package Business;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {

    private static final String DRIVER = "org.postgresql.Driver";
    private static final String URL = "jdbc:postgresql://localhost:5432/db_library_management";
    private static final String USER = "postgres";
    private  static final String PASSWORD = "hung123";

    public static Connection getConnection() throws SQLException {
        try{
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL,USER,PASSWORD);
        }catch (ClassNotFoundException | SQLException e){
            throw new SQLException(e);
        }
    }
}
