package Backend;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAM {
    // Database connection parameters
    MSAccessDBConnector conn=new MSAccessDBConnector();
    // Add a new user to the database
    public boolean addUser(User user) {
        conn.connect();
        try (Connection connection = conn.getConnection()) {
            String query = "INSERT INTO User (cnic, fullName, username, password, email, dob, country) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setLong(1, user.getCnic());
            statement.setString(2, user.getFullName());
            statement.setString(3, user.getUsername());
            statement.setString(4, user.getPassword());
            statement.setString(5, user.getEmail());
            statement.setString(6, user.getDob());
            statement.setString(7, user.getCountry());
            int rowsInserted = statement.executeUpdate();
            conn.disconnect();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            conn.disconnect();
            return false;
        }
    }

    // Update an existing user in the database
    public boolean updateUser(User user) {
        conn.connect();
        try (Connection connection = conn.getConnection()) {
            String query = "UPDATE User SET fullName=?, username=?, password=?, email=?, dob=?, country=? WHERE cnic=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, user.getFullName());
            statement.setString(2, user.getUsername());
            statement.setString(3, user.getPassword());
            statement.setString(4, user.getEmail());
            statement.setString(5, user.getDob());
            statement.setString(6, user.getCountry());
            statement.setLong(7, user.getCnic());
            int rowsUpdated = statement.executeUpdate();
            conn.disconnect();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            conn.disconnect();
            return false;
        }
    }

    // Delete a user from the database
    public boolean deleteUser(long cnic) {
        conn.connect();
        try (Connection connection =conn.getConnection()) {
            String query = "DELETE FROM User WHERE cnic=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setLong(1, cnic);
            int rowsDeleted = statement.executeUpdate();
            conn.disconnect();
            return rowsDeleted > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            conn.disconnect();
            return false;
        }
    }

    // Get a list of all users in the database
    public List<User> getUsers() {
        conn.connect();
        List<User> userList = new ArrayList<>();
        try (Connection connection = conn.getConnection()) {
            String query = "SELECT * FROM User";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                long cnic = resultSet.getLong("cnic");
                String fullName = resultSet.getString("fullName");
                String username = resultSet.getString("username");
                String password = resultSet.getString("password");
                String email = resultSet.getString("email");
                String dob = resultSet.getString("dob");
                String country = resultSet.getString("country");
                User user = new User(cnic, fullName, username, password, email, dob, country);
                userList.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        conn.disconnect();
        return userList;
    }

    // Search for a user using their CNIC
    public List<User> searchUser(long cnic) {
        conn.connect();
        List<User> userList =new ArrayList() ;
        try (Connection connection = conn.getConnection()) {
            String query = "SELECT * FROM User WHERE cnic=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setLong(1, cnic);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                String fullName = resultSet.getString("fullName");
                String username = resultSet.getString("username");
                String password = resultSet.getString("password");
                String email = resultSet.getString("email");
                String dob = resultSet.getString("dob");
                String country = resultSet.getString("country");
                User user = new User(cnic, fullName, username, password, email, dob, country);
                userList.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        conn.disconnect();
        return userList;
    }
        public User searchUserbyCnic(long cnic) {
        conn.connect();
        User user =null;
        try (Connection connection = conn.getConnection()) {
            String query = "SELECT * FROM User WHERE cnic=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setLong(1, cnic);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                String fullName = resultSet.getString("fullName");
                String username = resultSet.getString("username");
                String password = resultSet.getString("password");
                String email = resultSet.getString("email");
                String dob = resultSet.getString("dob");
                String country = resultSet.getString("country");
                user = new User(cnic, fullName, username, password, email, dob, country);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        conn.disconnect();
        return user;
    }
    public User getUserDetails(String username) {
        conn.connect();
        User user = null;
        
        try (Connection connection = conn.getConnection()) {
            String query = "SELECT * FROM User WHERE username=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, username);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                String fullName = resultSet.getString("fullName");
                long cnic = Long.parseLong(resultSet.getString("cnic"));
                String password = resultSet.getString("password");
                String email = resultSet.getString("email");
                String dob = resultSet.getString("dob");
                String country = resultSet.getString("country");
                user = new User(cnic, fullName, username, password, email, dob, country);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        conn.disconnect();
        return user;
    }
}
