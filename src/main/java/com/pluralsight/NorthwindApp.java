package com.pluralsight;

import java.sql.Connection;
import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.*;

public class NorthwindApp {
    public static void main(String[] args) throws SQLException {
        //create the datasource
        BasicDataSource dataSource = new BasicDataSource();
        //set the url for the datasource to connect to
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername(System.getenv("DB_USER"));
        dataSource.setPassword(System.getenv("DB_PASSWORD"));

        String query = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock FROM products";

        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet results = statement.executeQuery()
        ) {
            while (results.next()) {
                int id = results.getInt("ProductID");
                String name = results.getString("ProductName");
                double price = results.getDouble("UnitPrice");
                int stock = results.getInt("UnitsInStock");

                System.out.println("Product Id: " + id);
                System.out.println("Name: " + name);
                System.out.printf("Price: %.2f%n", price);
                System.out.println("Stock: " + stock);
                System.out.println("------------------");
            }
        }catch(Exception e) {

                System.out.println(e.getMessage());
            }

        }
}