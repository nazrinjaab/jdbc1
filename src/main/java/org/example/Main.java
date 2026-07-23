package org.example;

import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main() throws SQLException {
        products();

      Connection connection = DriverManager.getConnection
                ("jdbc:postgresql://localhost:5432/postgres","postgres","Nazrin123");
        System.out.println("connected successfully");

        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("SELECT * FROM STUDENTS");
        while (resultSet.next()){
            System.out.println(
                    resultSet.getInt("id")  + " " +
                    resultSet.getString("name")   + " " +
                            resultSet.getInt("age") + " " +
                            resultSet.getString("city")

            );
        }
    }

    public static void products() throws SQLException {


        String name = "apple"; //bizde evvel category yox idi deye name ile yazdim
        try (
                Connection connection = DriverManager.getConnection
                        ("jdbc:postgresql://localhost:5432/postgres", "postgres", "Nazrin123");
                Statement statement = connection.createStatement();
        ) {

            ResultSet resultSet = statement.executeQuery("SELECT name, price FROM products WHERE name = '" + name + "'");
            while (resultSet.next()){
                System.out.println(resultSet.getString("name")+ " "+
                        resultSet.getInt("price"));
            }
        }

    }


}

