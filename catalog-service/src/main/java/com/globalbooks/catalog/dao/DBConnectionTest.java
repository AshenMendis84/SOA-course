package com.globalbooks.catalog.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnectionTest {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/globalbooks_catalog";
        String user = "catalog_user";
        String password = "catalog_pass";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            if (conn != null) {
                System.out.println("✅ Connected to PostgreSQL successfully!");
            } else {
                System.out.println("❌ Failed to connect.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
