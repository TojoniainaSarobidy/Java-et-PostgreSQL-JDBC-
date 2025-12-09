import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        try {
            Connection connection = DBConnection.getDBConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT id, name FROM product_category;");
                while (resultSet.next()) {
                    Category category = new Category(
                            resultSet.getInt("id"),
                            resultSet.getString("name")
                    );
                    categories.add(category);
                }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la récupération : " + e.getMessage());
        }
        return categories;
    }

    public List<Product> getProductList(int page, int size) {
        List<Product> products = new ArrayList<>();
        int offset = (page - 1) * size;
        try {
            Connection connection = DBConnection.getDBConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT p.id, p.name, p.price, p.creation_datetime, c.id AS category_id, c.name AS category_name FROM product p LEFT JOIN product_category c ON p.id = c.id ORDER BY p.id LIMIT ? OFFSET ?"
            );
            preparedStatement.setInt(1, size);
            preparedStatement.setInt(2, offset);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Product product = new Product();
                Category category = new Category(
                  resultSet.getInt("category_id") ,
                  resultSet.getString("category_name")
                );
                product.setId(resultSet.getInt("id"));
                product.setName(resultSet.getString("name"));
                product.setCreationDateTime(resultSet.getTimestamp("creation_datetime").toInstant());
                product.setCategory(category);

                products.add(product);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la récupération : " + e.getMessage());
        }
        return products;
    }

    public List<Product> getProductsByCriteria(String productName, String categoryName, Instant creationMin, Instant creationMax) {
        List<Product> products = new ArrayList<>();
        try {
            Connection connection = DBConnection.getDBConnection();
            String query = "SELECT p.id, p.name, p.price, p.creation_datetime, c.id AS category_id, c.name AS category_name FROM product p LEFT JOIN product_category c ON p.id = c.product_id WHERE 1=1 ";

            if (productName != null && !productName.isEmpty()) {
                query += "AND p.name ILIKE ? ";
            }
            if (categoryName != null && !categoryName.isEmpty()) {
                query += "AND c.name ILIKE ? ";
            }
            if (creationMin != null) {
                query += "AND p.creation_datetime >= ? ";
            }
            if (creationMax != null) {
                query += "AND p.creation_datetime <= ? ";
            }

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            int index = 1;
            if (productName != null && !productName.isEmpty()) {
                preparedStatement.setString(index++, "%" + productName + "%");
            }
            if (categoryName != null && !categoryName.isEmpty()) {
                preparedStatement.setString(index++, "%" + categoryName + "%");
            }
            if (creationMin != null) {
                preparedStatement.setTimestamp(index++, Timestamp.from(creationMin));
            }
            if (creationMax != null) {
                preparedStatement.setTimestamp(index++, Timestamp.from(creationMax));
            }
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Product product = new Product();

                Category category = new Category(
                        resultSet.getInt("category_id"),
                        resultSet.getString("category_name")
                );
                product.setId(resultSet.getInt("id"));
                product.setName(resultSet.getString("name"));
                product.setCreationDateTime(resultSet.getTimestamp("creation_datetime").toInstant());
                product.setCategory(category);

                products.add(product);
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la récupération : " + e.getMessage());
        }
        return products;
    }

    public List<Product> getProductsByCriteria(String productName, String categoryName, Instant creationMin, Instant creationMax, int page, int size) {
        List<Product> products = new ArrayList<>();
        try {
            Connection connection = DBConnection.getDBConnection();

            String query = "SELECT p.id, p.name, p.price, p.creation_datetime, c.id AS category_id, c.name AS category_name FROM product p LEFT JOIN product_category c ON p.id = c.product_id WHERE 1=1 ";
            if (productName != null && !productName.isEmpty()) {
                query += "AND p.name ILIKE ? ";
            }
            if (categoryName != null && !categoryName.isEmpty()) {
                query += "AND c.name ILIKE ? ";
            }
            if (creationMin != null) {
                query += "AND p.creation_datetime >= ? ";
            }
            if (creationMax != null) {
                query += "AND p.creation_datetime <= ? ";
            }

            query += "ORDER BY p.id LIMIT ? OFFSET ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            int index = 1;

            if (productName != null && !productName.isEmpty()) {
                preparedStatement.setString(index++, "%" + productName + "%");
            }
            if (categoryName != null && !categoryName.isEmpty()) {
                preparedStatement.setString(index++, "%" + categoryName + "%");
            }
            if (creationMin != null) {
                preparedStatement.setTimestamp(index++, Timestamp.from(creationMin));
            }
            if (creationMax != null) {
                preparedStatement.setTimestamp(index++, Timestamp.from(creationMax));
            }

            preparedStatement.setInt(index++, size);
            preparedStatement.setInt(index, (page - 1) * size);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Product product = new Product();

                Category category = new Category(
                        resultSet.getInt("category_id"),
                        resultSet.getString("category_name")
                );

                product.setId(resultSet.getInt("id"));
                product.setName(resultSet.getString("name"));
                product.setCreationDateTime(resultSet.getTimestamp("creation_datetime").toInstant());
                product.setCategory(category);
                products.add(product);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la récupération : " + e.getMessage());
        }
        return products;
    }
}