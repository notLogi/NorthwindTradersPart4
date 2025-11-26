package com.pluralsight;

import java.sql.*;
import java.util.Scanner;

public class NorthwindTraders {
    public static void main(String[] args) throws ClassNotFoundException {
        // Check for command line arguments for username and password
        if (args.length != 2) {
            System.out.println("Application needs two arguments to run: " +
                    "java com.pluralsight.Main <username> <password>");
            System.exit(1);
        }

        String username = args[0];
        String password = args[1];

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("What do you want to do?");
            System.out.println("1) Display all products");
            System.out.println("2) Display all customers");
            System.out.println("3) Display products based on category");
            System.out.println("0) Exit");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> displayAllProducts(username, password);
                case 2 -> displayAllCustomers(username, password);
                case 3 -> displayAllCategories(username, password);
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void displayAllProducts(String username, String password) {

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            String query = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock FROM products";
            try (Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/northwind", username, password);
                PreparedStatement statement = connection.prepareStatement(query)){
                try(ResultSet results = statement.executeQuery()) {
                    while (results.next()) {
                        int productId = results.getInt("ProductID");
                        String productName = results.getString("ProductName");
                        double unitPrice = results.getDouble("UnitPrice");
                        int unitsInStock = results.getInt("UnitsInStock");

                        System.out.println("Product ID: " + productId);
                        System.out.println("Product Name: " + productName);
                        System.out.println("Unit Price: " + unitPrice);
                        System.out.println("Units In Stock: " + unitsInStock);
                        System.out.println("-----------------------------------------");
                    }
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    private static void displayAllCustomers(String username, String password) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            String query = "SELECT ContactName, CompanyName, City, Country, Phone FROM Customers ORDER BY Country";
            try (Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/northwind", username, password);
                PreparedStatement statement = connection.prepareStatement(query)){
                try (ResultSet results = statement.executeQuery()) {
                    while (results.next()) {
                        String contactName = results.getString("ContactName");
                        String companyName = results.getString("CompanyName");
                        String city = results.getString("City");
                        String country = results.getString("Country");
                        String phone = results.getString("Phone");

                        System.out.println("Contact Name: " + contactName);
                        System.out.println("Company Name: " + companyName);
                        System.out.println("City: " + city);
                        System.out.println("Country: " + country);
                        System.out.println("Phone: " + phone);
                        System.out.println("-----------------------------------------");
                    }
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
    private static void displayAllCategories(String username, String password){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            String query = "SELECT CategoryID, CategoryName FROM categories";
            try(Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", username, password);
            PreparedStatement statement = connection.prepareStatement(query)){
                try(ResultSet results = statement.executeQuery()){
                    while (results.next()) {
                        int categoryID = results.getInt("CategoryID");
                        String categoryName = results.getString("CategoryName");
                        System.out.println("Category ID: " + categoryID);
                        System.out.println("Category Name: " + categoryName);
                    }
                }
                Scanner scanner = new Scanner(System.in);
                System.out.println("Enter category ID");
                int categoryID = scanner.nextInt();
                displayProductsInCategory(connection, categoryID);
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    private static void displayProductsInCategory(Connection connection, int categoryID){
        String query = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock FROM products WHERE categoryID = ?";
        try(PreparedStatement statement = connection.prepareStatement(query)){
            statement.setInt(1, categoryID);
            try(ResultSet results = statement.executeQuery()){
                while(results.next()){
                    int productId = results.getInt("ProductID");
                    String productName = results.getString("ProductName");
                    double unitPrice = results.getDouble("UnitPrice");
                    int unitsInStock = results.getInt("UnitsInStock");
                    System.out.println("Product ID: " + productId);
                    System.out.println("Product Name: " + productName);
                    System.out.println("Unit Price: " + unitPrice);
                    System.out.println("Units In Stock: " + unitsInStock);
                    System.out.println("-----------------------------------------");
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}