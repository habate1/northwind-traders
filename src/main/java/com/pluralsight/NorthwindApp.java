package com.pluralsight;

import java.sql.Connection;
import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.*;

public class NorthwindApp {
    public static void main(String[] args) {
        //create the datasource
        BasicDataSource dataSource = new BasicDataSource();
        //set the url for the datasource to connect to
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername(System.getenv("DB_USER"));
        dataSource.setPassword(System.getenv("DB_PASSWORD"));

        try (
                Connection connection = dataSource.getConnection();
        ) {
        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }
}
