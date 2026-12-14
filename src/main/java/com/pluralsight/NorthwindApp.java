package com.pluralsight;

import java.sql.Connection;
import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.*;
import java.util.Scanner;

public class NorthwindApp {
    public static void main(String[] args) throws SQLException {
        //create the datasource
        BasicDataSource dataSource = new BasicDataSource();
        //set the url for the datasource to connect to
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername(System.getenv("DB_USER"));
        dataSource.setPassword(System.getenv("DB_PASSWORD"));

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            // loop the menu
            System.out.println("\nWhat do you want to do?");
            System.out.println("1) Display all products");
            System.out.println("2) Display all customers");
            System.out.println("0) Exit");
            System.out.print("Select an option: ");
            int choice = scanner.nextInt(); // user input

            switch (choice) {
                case 1:
                    // display all products
                    displayAllProducts(dataSource);
                case 2:
                    // display all customers
                    displayAllCustomers(dataSource);
                case 0:
                    running = false; // break from loop
                    break;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }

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

        public static void displayAllProducts(BasicDataSource dataSource) {
            String query = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock FROM products";

            try (
                    Connection connection = dataSource.getConnection();
                    PreparedStatement statement = connection.prepareStatement(query);
                    ResultSet results = statement.executeQuery()
            ) {
                while (results.next()) {
                    System.out.println("Product Id: " + results.getInt("ProductID"));
                    System.out.println("Name: " + results.getString("ProductName"));
                    System.out.printf("Price: %.2f%n", results.getDouble("UnitPrice"));
                    System.out.println("Stock: " + results.getInt("UnitsInStock"));
                    System.out.println("------------------");
                }
            } catch (SQLException e) {
                System.out.println("Error retrieving products: " + e.getMessage());
            }
        }

        public static void displayAllCustomers(BasicDataSource dataSource) {
            String query = "SELECT ContactName, CompanyName, City, Country, Phone " +
                    "FROM customers ORDER BY Country";

            try (
                    Connection connection = dataSource.getConnection();
                    PreparedStatement statement = connection.prepareStatement(query);
                    ResultSet results = statement.executeQuery()
            ) {
                while (results.next()) {
                    System.out.println("Contact Name: " + results.getString("ContactName"));
                    System.out.println("Company Name: " + results.getString("CompanyName"));
                    System.out.println("City: " + results.getString("City"));
                    System.out.println("Country: " + results.getString("Country"));
                    System.out.println("Phone: " + results.getString("Phone"));
                    System.out.println("------------------");
                }
            } catch (SQLException e) {
                System.out.println("Error retrieving customers: " + e.getMessage());
            }
        }
}