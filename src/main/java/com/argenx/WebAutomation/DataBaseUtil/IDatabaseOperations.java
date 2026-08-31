/**
 * 
 */
package com.argenx.WebAutomation.DataBaseUtil;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author Akhilesh Kumar
 * @since 
 */


public interface IDatabaseOperations {
    Connection connect() throws SQLException;
    void close() throws SQLException;
    ResultSet executeSelectQuery(String query, Object... params) throws SQLException;
    int executeUpdateQuery(String query, Object... params) throws SQLException;
}
