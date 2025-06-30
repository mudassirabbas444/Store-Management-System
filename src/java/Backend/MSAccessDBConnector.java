package Backend;
import java.sql.*;

public class MSAccessDBConnector {
    private static final String DATABASE_URL = "jdbc:ucanaccess://D:\\Documents\\StoreManagement\\StoreManagement.accdb";
    
    private Connection connection;
    
    public void connect() {
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            connection = DriverManager.getConnection(DATABASE_URL);
            System.out.println("Connected to MS Access database!");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
    
    public Connection getConnection() {
        return connection;
    }
    
    public void disconnect() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Disconnected from MS Access database!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
