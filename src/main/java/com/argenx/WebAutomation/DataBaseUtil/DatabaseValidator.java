/**
 * 
 */
package com.argenx.WebAutomation.DataBaseUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author Akhilesh Kumar
 * @since 11/02/2025
 * 
 */
public class DatabaseValidator {

	public static boolean isRecordExist(Connection connection, String table, String column, String value)
			throws SQLException {
		String query = "SELECT COUNT(*) FROM " + table + " WHERE " + column + " = ?";
		ResultSet resultSet = DatabaseQueryExecutor.executeQuery(connection, query, value);
		if (resultSet.next()) {
			return resultSet.getInt(1) > 0;
		}
		return false;
	}
}
