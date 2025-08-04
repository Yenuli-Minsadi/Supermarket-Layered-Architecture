package com.example.layeredarchitecture.dao.impl;

import com.example.layeredarchitecture.dao.SQLUtil;
import com.example.layeredarchitecture.dao.custom.OrderDAO;
import com.example.layeredarchitecture.dto.OrderDTO;
import com.example.layeredarchitecture.entity.Order;

import java.sql.*;
import java.util.ArrayList;

public class OrderDAOImpl implements OrderDAO {
    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
//        Connection connection = DBConnection.getDbConnection().getConnection();
//        Statement stm = connection.createStatement();
//        ResultSet rst = stm.executeQuery("SELECT oid FROM `Orders` ORDER BY oid DESC LIMIT 1;");
//        return rst.next() ? String.format("OID-%03d", (Integer.parseInt(rst.getString("oid").replace("OID-", "")) + 1)) : "OID-001";
        ResultSet rst = SQLUtil.executeQuery("SELECT oid FROM `Orders` ORDER BY oid DESC LIMIT 1;");
        return rst.next() ? String.format("OID-%03d", (Integer.parseInt(rst.getString("oid").replace("OID-", "")) + 1)) : "OID-001";
    }

    @Override
    public Order search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public ArrayList<Order> getAll() throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public boolean update(Order entity) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean exist(String orderId) throws SQLException, ClassNotFoundException {
//        Connection connection = DBConnection.getDbConnection().getConnection();
//        PreparedStatement stm = connection.prepareStatement("SELECT oid FROM `Orders` WHERE oid=?");
//        stm.setString(1, orderId);
//        return stm.executeQuery().next();
        return SQLUtil.executeQuery("SELECT oid FROM Orders WHERE oid=?", orderId).next();

    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean save(Order entity) throws SQLException, ClassNotFoundException {
//        Connection connection = DBConnection.getDbConnection().getConnection();
//        PreparedStatement stm = connection.prepareStatement("SELECT oid FROM `Orders` WHERE oid=?");
//        stm = connection.prepareStatement("INSERT INTO `Orders` (oid, date, customerID) VALUES (?,?,?)");
//        stm.setString(1, orderDTO.getOrderId());
//        stm.setDate(2, Date.valueOf(orderDTO.getOrderDate()));
//        stm.setString(3, orderDTO.getCustomerId());
//        return stm.executeQuery().next();
        return SQLUtil.executeUpdate("INSERT INTO Orders (oid,date,customerID) VALUES (?,?,?)"
                ,entity.getOrderId(),entity.getOrderDate(),entity.getCustomerId());
    }

//    // implemented other methods too but why?
//    @Override
//    public ArrayList<Order> getAll() throws SQLException, ClassNotFoundException {
//        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Orders");
//        ArrayList<Order> all = new ArrayList<>();
//        while (rst.next()) {
//            all.add(new Order(rst.getString("oid"), rst.getDate("date").toLocalDate(), rst.getString("customerID")));
//        }
//        return all;
//    }
//
//    @Override
//    public boolean update(Order dto) throws SQLException, ClassNotFoundException {
//        return SQLUtil.executeUpdate("UPDATE Orders SET date=?, customerID=? WHERE oid=?",
//                dto.getOrderDate(), dto.getCustomerId(), dto.getOrderId());
//    }
//
//    @Override
//    public boolean delete(String id) throws SQLException, ClassNotFoundException {
//        return SQLUtil.executeUpdate("DELETE FROM Orders WHERE oid=?", id);
//    }
//
//    @Override
//    public Order search(String id) throws SQLException, ClassNotFoundException {
//        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Orders WHERE oid=?", id);
//        if (rst.next()) {
//            return new Order(rst.getString("oid"), rst.getDate("date").toLocalDate(), rst.getString("customerID"));
//        }
//        return null;
//    }


}
