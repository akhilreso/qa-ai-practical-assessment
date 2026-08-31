/**
 * 
 */
package com.argenx.WebAutomation.DataBaseUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * @author Akhilesh Kumar
 * @since 11/02/2025
 * @implNote Manages database connections (establish, close, manage connection
 *           pools).
 * 
 * 
 */

public class DatabaseConnectionManager {
	private static Connection connection;

	private DatabaseConnectionManager() {
	}

	public static Connection getConnection(String dbURL, String user, String password) throws SQLException {
		if (connection == null || connection.isClosed()) {
			connection = DriverManager.getConnection(dbURL, user, password);
		}
		return connection;
	}

	public static void closeConnection() throws SQLException {
		if (connection != null && !connection.isClosed()) {
			connection.close();
		}
	}
}
