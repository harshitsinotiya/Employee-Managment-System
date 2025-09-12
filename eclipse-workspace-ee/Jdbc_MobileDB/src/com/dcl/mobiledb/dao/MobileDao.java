package com.dcl.mobiledb.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class MobileDao {

    private static  Scanner sc = new Scanner(System.in);

    private Connection getConnection() throws Exception {
        DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jdbc_mobile", "root", "root");
    }

    public void addMobile() {
        try {
            Connection conn = getConnection();
            Statement st = conn.createStatement();

            System.out.println("Enter_mobile_id");
            int mobile_id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter_mobile_model");
            String mobile_model = sc.nextLine();

            System.out.println("Enter_mobile_brand");
            String mobile_brand = sc.nextLine();

            System.out.println("Enter_mobile_color:");
            String mobile_color = sc.nextLine();

            System.out.println("Enter_mobile_price");
            double mobile_price = sc.nextDouble();

            String query = "INSERT INTO jdbc_mobile.mobile VALUES ("
                    + mobile_id + ", '"
                    + mobile_model.toUpperCase() + "', '"
                    + mobile_brand.toUpperCase()  + "', '"
                    + mobile_color.toUpperCase()  + "', "
                    + mobile_price + ")";

            int rows = st.executeUpdate(query);

            if (rows > 0) {
                System.out.println("mobile add successfully!");
                System.out.println("mobile Details");
                System.out.println("mobile_id: " + mobile_id);
                System.out.println("mobile_model: " + mobile_model.toUpperCase());
                System.out.println("mobile_brand: " + mobile_brand);
            } else {
                System.out.println("Account creation failed.");
            }

            conn.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void findMobileById() {
        try {
            Connection conn = getConnection();
            Statement st = conn.createStatement();

            System.out.println("Enter_mobile_id");
            int mobile_id = sc.nextInt();
            sc.nextLine();

            ResultSet resultSet = st.executeQuery(
                    "SELECT * FROM jdbc_mobile.mobile WHERE mobile_id= " + mobile_id);

            if (resultSet.next()) {
                System.out.println("----- mobile----------");
                System.out.print(resultSet.getInt(1) + "\t");
                System.out.print(resultSet.getString(2) + "\t");
                System.out.print(resultSet.getString(3) + "\t");
                System.out.print(resultSet.getString(4) + "\t");
                System.out.print(resultSet.getInt(5) + "\t");
            }

        } catch (Exception e) {
            System.out.println("2nd method: " + e.getMessage());
        }
    }

    public void findAllMobileByBrand() {
        try {
            Connection conn = getConnection();
            Statement st = conn.createStatement();

            System.out.println("Enter_mobile_brand");
            String mobile_brand = sc.nextLine();

            ResultSet resultSet = st.executeQuery(
                    "SELECT * FROM jdbc_mobile.mobile WHERE mobile_brand = '" + mobile_brand + "'");

            System.out.println("----- mobile----------");
            while (resultSet.next()) {
                System.out.print(resultSet.getInt(1) + "\t");
                System.out.print(resultSet.getString(2) + "\t");
                System.out.print(resultSet.getString(3) + "\t");
                System.out.print(resultSet.getString(4) + "\t");
                System.out.print(resultSet.getInt(5) + "\t");
                System.out.println();
            }

        } catch (Exception e) {
            System.out.println("2nd method: " + e.getMessage());
        }
    }

    public void updatedMobileById() {
        try {
            Connection conn = getConnection();
            Statement st = conn.createStatement();

            System.out.println("Enter mobile_id:");
            int mobile_id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter mobile_model:");
            String mobile_model = sc.nextLine();

            System.out.println("Enter mobile_brand:");
            String mobile_brand = sc.nextLine();

            System.out.println("Enter mobile_color:");
            String mobile_color = sc.nextLine();

            System.out.println("Enter mobile_price:");
            double mobile_price = sc.nextDouble();

            String query = "UPDATE jdbc_mobile.mobile SET "
                    + "mobile_model='" + mobile_model.toUpperCase() + "', "
                    + "mobile_brand='" + mobile_brand.toUpperCase()  + "', "
                    + "mobile_colour='" + mobile_color.toUpperCase()  + "', "
                    + "mobile_price=" + mobile_price
                    + " WHERE mobile_id=" + mobile_id;

            int rows = st.executeUpdate(query);

            if (rows > 0) {
                System.out.println("mobile update successfully!");
                System.out.println("mobile Details");
                System.out.println("mobile_id: " + mobile_id);
                System.out.println("mobile_model: " + mobile_model);
            } else {
                System.out.println("Account creation failed.");
            }

            conn.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteMobileByModel() {
        try {
            Connection conn = getConnection();
            Statement st = conn.createStatement();

            System.out.println("Enter mobile_model:");
            String mobile_model = sc.nextLine();

            int b = st.executeUpdate(
                    "DELETE FROM jdbc_mobile.mobile WHERE mobile_model='" + mobile_model + "'");
            if (b > 0) {
                System.out.println("Deleted Successfully");
            }

            conn.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public static void closeScanner() {
        sc.close();
    }
   
}
