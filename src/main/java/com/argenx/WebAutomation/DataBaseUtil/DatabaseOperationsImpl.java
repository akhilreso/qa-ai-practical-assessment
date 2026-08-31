/**
 * 
 */
package com.argenx.WebAutomation.DataBaseUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author Akhilesh Kumar
 * @apiNote This class is implimentation of IDatabaseOperations where we execute
 *          stablize connection and close connection and run qoury
 * @since 11/02/2024
 */

public class DatabaseOperationsImpl implements IDatabaseOperations {
	private Connection connection;

	@Override
	public Connection connect() throws SQLException {
		if (connection == null || connection.isClosed()) {
			connection = DatabaseConnectionManager.getConnection("jdbc:mysql://localhost:3306/mydb", "user",
					"password");
		}
		return connection;
	}

	@Override
	public void close() throws SQLException {
		DatabaseConnectionManager.closeConnection();
	}

	@Override
	public ResultSet executeSelectQuery(String query, Object... params) throws SQLException {
		return DatabaseQueryExecutor.executeQuery(connect(), query, params);
	}

	@Override
	public int executeUpdateQuery(String query, Object... params) throws SQLException {
		return DatabaseQueryExecutor.executeUpdate(connect(), query, params);
	}
}