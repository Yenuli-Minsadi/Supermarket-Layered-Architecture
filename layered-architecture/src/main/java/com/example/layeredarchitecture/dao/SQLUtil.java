package com.example.layeredarchitecture.dao;

import com.example.layeredarchitecture.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SQLUtil {

    //from java 19 it doesnt convert boolean to types-search

//    public static <T>T execute(String sql, Object... obj) throws SQLException, ClassNotFoundException {
//        Connection connection = DBConnection.getDbConnection().getConnection();
//        PreparedStatement pstm = connection.prepareStatement(sql);
//        for(int i=0; i<obj.length; i++) {
//            pstm.setObject(i+1,obj[1]);
//        }
//
//
//        // resultset, bool, void, object(DTO),int,etc - return type (common return type)
//        if (sql.startsWith("SELECT")) {
//            return (T) pstm.executeQuery();
//        } else {
//            return (T) (Boolean)(pstm.executeUpdate()>0);
//        }
//    }

    public static ResultSet executeQuery(String sql, Object... ob) throws SQLException, ClassNotFoundException {
        Connection conn = DBConnection.getDbConnection().getConnection();
        PreparedStatement pstm = conn.prepareStatement(sql);
        for (int i = 0; i < ob.length; i++) {
            pstm.setObject(i + 1, ob[i]);
        }
        return pstm.executeQuery();
    }
    public static boolean executeUpdate(String sql, Object... ob) throws SQLException, ClassNotFoundException {
        Connection conn = DBConnection.getDbConnection().getConnection();
        PreparedStatement pstm = conn.prepareStatement(sql);
        for (int i = 0; i < ob.length; i++) {
            pstm.setObject(i + 1, ob[i]);
        }
        return pstm.executeUpdate()>0;
    }
}
