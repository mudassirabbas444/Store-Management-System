
package Backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAM {

MSAccessDBConnector conn = new MSAccessDBConnector();

public boolean Login(String username, String password) {
    conn.connect();
    try (Connection connection = conn.getConnection()) {
        String query = "SELECT * FROM User WHERE username=? AND password=?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setString(1, username);
        statement.setString(2, password);
        System.out.println(username + password);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            String fullName = resultSet.getString("fullName");
            long cnic = Long.parseLong(resultSet.getString("cnic"));
            String email = resultSet.getString("email");
            String dob = resultSet.getString("dob");
            String country = resultSet.getString("country");
            User user = new User(cnic, fullName, username, password, email, dob, country);
            conn.disconnect();
            return true;
        }
    } catch (SQLException e) {
        conn.disconnect();
        System.out.println(e);
        return false;
    }
    return false;
}

    public boolean LoginAsAdmin(String username, String password) {
    conn.connect();
    try (Connection connection = conn.getConnection()) {
        String query = "SELECT * FROM Admin WHERE username=? AND password=?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setString(1, username);
        statement.setString(2, password); // Use 2 for the password parameter
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            conn.disconnect();
            return true;
        }
    } catch (SQLException e) {
        conn.disconnect();
        return false;
    }
    conn.disconnect();
    return false;
}
}