/**
 * 
 */
package com.argenx.WebAutomation.DataBaseUtil;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
/**
 * @author Akhilesh Kumar
 * Basiclyy thiis class have behaviour to connvert any result into map 
 * @since 11/02/2025
 * 
 */

public class DatabaseHelper {

    public static Map<String, Object> convertResultSetToMap(ResultSet resultSet) throws SQLException {
        Map<String, Object> resultData = new HashMap<>();
        if (resultSet.next()) {
            int columnCount = resultSet.getMetaData().getColumnCount();
            for (int i = 1; i <= columnCount; i++) {
                resultData.put(resultSet.getMetaData().getColumnName(i), resultSet.getObject(i));
            }
        }
        return resultData;
    }
}