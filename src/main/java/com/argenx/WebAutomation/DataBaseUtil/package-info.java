/**
 * 
 * This package contains utility classes and interfaces for handling database
 * operations. It provides a structured approach to managing database
 * connectivity, executing queries, and performing data validation within the
 * automation framework.
 * 
 * <h2>Key Components:</h2>
 * <ul>
 * <li>{@link DatabaseConnectionManager} - Manages database connections using
 * JDBC.</li>
 * <li>{@link DatabaseQueryExecutor} - Provides methods for executing SQL
 * queries securely.</li>
 * <li>{@link DatabaseConfigReader} - Reads database configuration from
 * properties files.</li>
 * <li>{@link DatabaseValidator} - Helps validate database records.</li>
 * <li>{@link DatabaseHelper} - Utility methods for processing database query
 * results.</li>
 * <li>{@link IDatabaseOperations} - Interface defining database
 * operations.</li>
 * <li>{@link DatabaseOperationsImpl} - Implements database operations using
 * JDBC.</li>
 * <li>{@link DatabaseHealthCheck} - Verifies database connectivity.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * {@code
 * Connection conn = DatabaseConnectionManager.getConnection("jdbc:mysql://localhost:3306/mydb", "user", "password");
 * ResultSet rs = DatabaseQueryExecutor.executeQuery(conn, "SELECT * FROM users WHERE id = ?", 1);
 * if (rs.next()) {
 * 	System.out.println("User found: " + rs.getString("username"));
 * }
 * DatabaseConnectionManager.closeConnection();
 * }
 * </pre>
 * 
 * <h2>Dependencies:</h2>
 * <ul>
 * <li>JDBC Driver </li>
 * <li>Apache Commons DBUtils for simplified query execution</li>
 * <li>HikariCP for efficient connection pooling</li>
 * <li>Log4J for logging database operations</li>
 * </ul>
 * 
 * @since 1.0
 * @version 1.0
 * @author Akhilesh Kumar
 */

package com.argenx.WebAutomation.DataBaseUtil;