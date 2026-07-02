package com.sms.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Centralised JDBC connection utility.
 * Reads DB credentials from db.properties (kept out of version control via
 * .gitignore) so no secrets are hard-coded or pushed to GitHub.
 */
public final class DBUtil {

    private static final String CONFIG_FILE = "db.properties";
    private static String url;
    private static String username;
    private static String password;

    static {
        loadConfig();
    }

    private DBUtil() {
        // utility class — prevent instantiation
    }

    private static void loadConfig() {
        Properties props = new Properties();
        try (InputStream input = DBUtil.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new RuntimeException(
                        "db.properties not found on classpath. " +
                        "Copy src/main/resources/db.properties.example to " +
                        "src/main/resources/db.properties and fill in your credentials.");
            }
            props.load(input);
            url = props.getProperty("db.url");
            username = props.getProperty("db.username");
            password = props.getProperty("db.password");
        } catch (IOException e) {
            throw new RuntimeException("Failed to load database configuration.", e);
        }
    }

    /**
     * Opens a fresh JDBC connection. Callers are responsible for closing it
     * (try-with-resources is used throughout the DAO layer).
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}
