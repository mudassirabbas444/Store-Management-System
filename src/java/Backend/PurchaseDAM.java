package Backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PurchaseDAM {
    // Database connection parameters
   MSAccessDBConnector conn=new MSAccessDBConnector();
    // Add a new purchase to the database
   public boolean addPurchase(Purchase purchase) {
       conn.connect();
        try (Connection connection = conn.getConnection()) {
            String query = "INSERT INTO Purchase (id, cnic, personName, address, productName, quantity,amount) VALUES (?, ?, ?, ?, ?, ?,?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, purchase.getId());
            statement.setLong(2, purchase.getCnic());
            statement.setString(3, purchase.getPersonName());
            statement.setString(4, purchase.getAddress());
            statement.setString(5, purchase.getProductName());
            statement.setInt(6, purchase.getQuantity());
            statement.setDouble(7, purchase.getAmount());
            int rowsInserted = statement.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Update an existing purchase in the database
   public boolean updatePurchase(Purchase purchase) {
          System.out.println(purchase.getId());
       conn.connect();
        try (Connection connection = conn.getConnection()) {
         
            String query = "UPDATE Purchase SET cnic=?, personName=?, address=?, productName=?, quantity=? , amount=?WHERE id=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setLong(1, purchase.getCnic());
            statement.setString(2, purchase.getPersonName());
            statement.setString(3, purchase.getAddress());
            statement.setString(4, purchase.getProductName());
            statement.setInt(5, purchase.getQuantity());
            statement.setDouble(6, purchase.getAmount());
            statement.setInt(7, purchase.getId());
            int rowsUpdated = statement.executeUpdate();
            conn.disconnect();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            conn.disconnect();
            return false;
        }
    }

    // Delete a purchase from the database
     public boolean deletePurchase(int id) {
         conn.connect();
        try (Connection connection = conn.getConnection()) {
            String query = "DELETE FROM Purchase WHERE id=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1,id);
            int rowsDeleted = statement.executeUpdate();
            conn.disconnect();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            conn.disconnect();
            return false;
        }
    }

    // Get a list of all purchases in the database
    public List<Purchase> getPurchases() {
        conn.connect();
        List<Purchase> purchaseList = new ArrayList<>();
        try (Connection connection = conn.getConnection()) {
            String query = "SELECT * FROM Purchase";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                long cnic = resultSet.getLong("cnic");
                String personName = resultSet.getString("personName");
                String address = resultSet.getString("address");
                String productName = resultSet.getString("productName");
                int quantity = resultSet.getInt("quantity");
                 double amount = resultSet.getDouble("amount");
                Purchase purchase = new Purchase();
                purchase.setId(id);
                purchase.setCnic(cnic);
                purchase.setPersonName(personName);
                purchase.setAddress(address);
                purchase.setProductName(productName);
                purchase.setQuantity(quantity);
                purchase.setAmount(amount);
                purchaseList.add(purchase);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        conn.disconnect();
        return purchaseList;
    }

    // Search for a purchase using its ID
    public List<Purchase> searchPurchase(int id) {
        conn.connect();
        List<Purchase> purchases = new ArrayList();
        try (Connection connection = conn.getConnection()) {
            String query = "SELECT * FROM Purchase WHERE id=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                long cnic = resultSet.getLong("cnic");
                String personName = resultSet.getString("personName");
                String address = resultSet.getString("address");
                String productName = resultSet.getString("productName");
                int quantity = resultSet.getInt("quantity");
                double amount = resultSet.getDouble("amount");
               Purchase purchase = new Purchase();
                purchase.setId(id);
                purchase.setCnic(cnic);
                purchase.setPersonName(personName);
                purchase.setAddress(address);
                purchase.setProductName(productName);
                purchase.setQuantity(quantity);
                purchase.setAmount(amount);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        conn.disconnect();
        return purchases;
    }
    public Purchase searchPurchaseById(int id) {
        conn.connect();
        Purchase purchase = null;
        try (Connection connection = conn.getConnection()) {
            String query = "SELECT * FROM Purchase WHERE id=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                long cnic = resultSet.getLong("cnic");
                String personName = resultSet.getString("personName");
                String address = resultSet.getString("address");
                String productName = resultSet.getString("productName");
                int quantity = resultSet.getInt("quantity");
                double amount = resultSet.getDouble("amount");
               purchase = new Purchase();
                purchase.setId(id);
                purchase.setCnic(cnic);
                purchase.setPersonName(personName);
                purchase.setAddress(address);
                purchase.setProductName(productName);
                purchase.setQuantity(quantity);
                purchase.setAmount(amount);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        conn.disconnect();
        return purchase;
    }
}
