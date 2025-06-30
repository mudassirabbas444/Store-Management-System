package Backend;

import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAM {
     MSAccessDBConnector connection=new MSAccessDBConnector();
    // Database connection parameters
     // Add a new product to the database
    public boolean addProduct(Product product) {
        boolean result=false;
         connection.connect();
        try (Connection conn = connection.getConnection()) {
            
            String sql = "INSERT INTO Product (productId, productName, category, description, price, stock) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setInt(1, product.getId());
            statement.setString(2, product.getName());
            statement.setString(3, product.getCategory());
            statement.setString(4, product.getDescription());
            statement.setDouble(5, product.getPrice());
            statement.setInt(6, product.getStock());
            conn.commit();
            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
               result=true;
            } else {
          
                result=false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        connection.disconnect();
        return result;
    }

    // Update an existing product in the database
    public boolean updateProduct(Product product) {
         boolean result=false;
          connection.connect();
        try (Connection conn = connection.getConnection()) {
            String sql = "UPDATE Product SET productName=?, category=?, description=?, price=?, stock=? WHERE productId=?";
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setString(1, product.getName());
            statement.setString(2, product.getCategory());
            statement.setString(3, product.getDescription());
            statement.setDouble(4, product.getPrice());
            statement.setInt(5, product.getStock());
            statement.setInt(6, product.getId());
           
            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated > 0) {

                result=true;
            } else {
     
                result=false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        connection.disconnect();
        return result;
    }

    // Delete a product from the database using its ID
    public boolean deleteProduct(int id) {
         connection.connect();
        try (Connection conn = connection.getConnection()) {
            String sql = "DELETE FROM Product WHERE productId=?";
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setInt(1, id);

            int rowsDeleted = statement.executeUpdate();
            if (rowsDeleted > 0) {
                connection.disconnect();
               return true;
            } 
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        connection.disconnect();
        return false;
    }

    // Search for products with a given name
    public List<Product> searchProducts(String name) {
    List<Product> products = new ArrayList<>();
     connection.connect();
    try (Connection conn = connection.getConnection()) {
        String sql = "SELECT * FROM Product WHERE productName LIKE ?";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setString(1, "%" + name + "%");

        ResultSet resultSet = statement.executeQuery();
        while (resultSet.next()) {
            Product product = new Product();
            product.setId(resultSet.getInt("productId"));
            product.setName(resultSet.getString("productName"));
            product.setCategory(resultSet.getString("category"));
            product.setDescription(resultSet.getString("description"));
            product.setPrice(resultSet.getDouble("price"));
            product.setStock(resultSet.getInt("stock"));
            products.add(product);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    connection.disconnect();
    return products;
}

    // Get a list of all products in the database
    public List<Product> getProducts() {
        List<Product> products = new ArrayList<>();
        connection.connect();
        try (Connection conn = connection.getConnection()) {
            String sql = "SELECT * FROM Product";
            PreparedStatement statement = conn.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Product product = new Product();
                product.setId(resultSet.getInt("productId"));
                product.setName(resultSet.getString("productName"));
                product.setCategory(resultSet.getString("category"));
                product.setDescription(resultSet.getString("description"));
                product.setPrice(resultSet.getDouble("price"));
                product.setStock(resultSet.getInt("stock"));
                products.add(product);
            }
        } catch (SQLException  e) {
            e.printStackTrace();
        }
        connection.disconnect();
        return products;
    }

    // Search for a product using its ID
    public Product searchProduct(int id) {
         connection.connect();
        try (Connection conn = connection.getConnection()) {
            String sql = "SELECT * FROM Product WHERE productId=?";
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setInt(1, id);

            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Product product = new Product();
                product.setId(resultSet.getInt("productId"));
                product.setName(resultSet.getString("productName"));
                product.setCategory(resultSet.getString("category"));
                product.setDescription(resultSet.getString("description"));
                product.setPrice(resultSet.getDouble("price"));
                product.setStock(resultSet.getInt("stock"));
                connection.disconnect();
                return product;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
