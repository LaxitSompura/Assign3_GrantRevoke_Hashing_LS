package com.assign3.util;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * DBUtil centralizes JDBC connection logic.
 * In demo: explain you avoid repeating connection code in every DAO method.
 */
public class DBUtil {

    // Change these values based on your MySQL setup.
    // For demo: use the restricted user created by GRANT.
	private static final String URL =
			"jdbc:mysql://localhost:3306/assign3_security?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "comp3026_w2026_ls"; // <-- your initials
    private static final String PASS = "Class@123";

    /**
     * Returns a new DB connection each time it is called.
     * DAO methods will use try-with-resources to auto-close it.
     */
    public static Connection getConnection() throws Exception {
        // Load MySQL driver (Connector/J 8+ uses com.mysql.cj.jdbc.Driver)
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
