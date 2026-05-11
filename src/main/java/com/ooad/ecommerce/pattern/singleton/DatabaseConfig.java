package com.ooad.ecommerce.pattern.singleton;

import org.springframework.stereotype.Component;

/**
 * DESIGN PATTERN: Singleton
 * Ensures only one instance of DatabaseConfig exists throughout application lifetime.
 * Manages database connection pool and configuration settings.
 */
@Component
public class DatabaseConfig {

    private static DatabaseConfig instance;
    private String dbUrl = "jdbc:h2:mem:ecommercedb";
    private String dbUser = "sa";
    private String dbPassword = "";
    private int poolSize = 10;

    // Private constructor to prevent instantiation
    private DatabaseConfig() {
    }

    // Public method to get singleton instance
    public static synchronized DatabaseConfig getInstance() {
        if (instance == null) {
            instance = new DatabaseConfig();
        }
        return instance;
    }

    public String getDbUrl() {
        return dbUrl;
    }

    public void setDbUrl(String dbUrl) {
        this.dbUrl = dbUrl;
    }

    public String getDbUser() {
        return dbUser;
    }

    public void setDbUser(String dbUser) {
        this.dbUser = dbUser;
    }

    public String getDbPassword() {
        return dbPassword;
    }

    public void setDbPassword(String dbPassword) {
        this.dbPassword = dbPassword;
    }

    public int getPoolSize() {
        return poolSize;
    }

    public void setPoolSize(int poolSize) {
        this.poolSize = poolSize;
    }
}
