package com.oceanview.resort.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Task B.ii: Database connection factory.
 * Each call to getConnection() returns a FRESH connection so that concurrent
 * Tomcat threads never share the same JDBC connection — sharing a single
 * connection across threads causes race conditions, result-set corruption, and
 * "connection in use" errors under load.
 *
 * Callers MUST close the returned Connection (use try-with-resources).
 */
public class DatabaseConnection {

    // Database credentials based on your 'resort' DB
    // Supports both MySQL and MariaDB on standard port 3306
    private static final String URL  = "jdbc:mysql://localhost:3306/resort"
            + "?useSSL=false"
            + "&serverTimezone=UTC"
            + "&noAccessToProcedureBodies=true"   // skip information_schema lookup for SP params (MariaDB compat)
            + "&useServerPrepStmts=false"          // client-side prepared stmts — more compatible with MariaDB
            + "&allowMultiQueries=true"
            + "&allowPublicKeyRetrieval=true";     // required for newer MySQL versions
    private static final String USER     = "root";
    private static final String PASSWORD = ""; // Set your MySQL password here if needed

    // Private constructor prevents instantiation
    private DatabaseConnection() {}
    
    private static volatile boolean connectionTested = false;
    private static volatile boolean dbAvailable = false;

    /**
     * Opens and returns a brand-new database connection.
     * With improved error handling for common connection issues.
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            if (!connectionTested) {
                connectionTested = true;
                dbAvailable = true;
                System.out.println("--> [DB] Database connection successful!");
            }
            return conn;
        } catch (ClassNotFoundException e) {
            System.err.println("--> [DB ERROR] JDBC Driver not found: " + e.getMessage());
            throw new SQLException("Database driver not installed. Ensure MySQL/MariaDB JDBC is in classpath.", e);
        } catch (SQLException e) {
            String msg = e.getMessage();
            if (msg.contains("Access denied")) {
                System.err.println("--> [DB ERROR] Authentication failed. Check username/password.");
                throw new SQLException("Database authentication failed. Verify root credentials.", e);
            } else if (msg.contains("Unknown database")) {
                System.err.println("--> [DB ERROR] Database 'resort' not found. Run resort.sql schema.");
                throw new SQLException("Database 'resort' not found. Please initialize the database.", e);
            } else if (msg.contains("Connection refused") || msg.contains("refused to connect")) {
                System.err.println("--> [DB ERROR] MySQL/MariaDB server not running. Start the database server.");
                throw new SQLException("Database server not running. Ensure MySQL/MariaDB is started on port 3306.", e);
            } else {
                System.err.println("--> [DB ERROR] Connection failed: " + e.getMessage());
                throw new SQLException("Database connection error: " + msg, e);
            }
        }
    }
    
    /**
     * Check if the database is available (for health checks).
     */
    public static boolean isDatabaseAvailable() {
        if (connectionTested && dbAvailable) {
            return true;
        }
        try {
            Connection conn = getConnection();
            conn.close();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }
}