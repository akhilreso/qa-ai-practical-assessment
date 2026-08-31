/**
 * 
 */
package com.argenx.WebAutomation.DataBaseUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author Akhilesh Kumar
 * @since 11/02/2025
 * @implNote Executes SQL queries (CRUD operations).
 * 
 */

public class DatabaseQueryExecutor {

	public static ResultSet executeQuery(Connection connection, String query, Object... params) throws SQLException {
		PreparedStatement preparedStatement = connection.prepareStatement(query);
		setParameters(preparedStatement, params);
		return preparedStatement.executeQuery();
	}

	public static int executeUpdate(Connection connection, String query, Object... params) throws SQLException {
		PreparedStatement preparedStatement = connection.prepareStatement(query);
		setParameters(preparedStatement, params);
		return preparedStatement.executeUpdate();
	}

	private static void setParameters(PreparedStatement preparedStatement, Object... params) throws SQLException {
		for (int i = 0; i < params.length; i++) {
			preparedStatement.setObject(i + 1, params[i]);
		}
	}
}