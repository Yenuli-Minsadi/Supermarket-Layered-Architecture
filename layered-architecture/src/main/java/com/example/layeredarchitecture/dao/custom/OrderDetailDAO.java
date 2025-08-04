package com.example.layeredarchitecture.dao.custom;

import com.example.layeredarchitecture.dao.CrudDAO;
import com.example.layeredarchitecture.dao.SQLUtil;
import com.example.layeredarchitecture.dto.OrderDetailDTO;
import com.example.layeredarchitecture.entity.OrderDetail;

import java.sql.SQLException;
import java.util.ArrayList;

public interface OrderDetailDAO extends CrudDAO<OrderDetail> {
//    boolean update(OrderDetailDTO dto) throws SQLException, ClassNotFoundException;
//
//    boolean save(OrderDetailDTO orderDetailDTO) throws SQLException, ClassNotFoundException;
//    public boolean saveOrderDetail(OrderDetail orderDetailDTO) throws SQLException, ClassNotFoundException;

    public ArrayList<OrderDetail> getAll() throws SQLException, ClassNotFoundException;
    public boolean update(OrderDetail dto) throws SQLException, ClassNotFoundException;
    public boolean exist(String id) throws SQLException, ClassNotFoundException;
    public boolean delete(String id) throws SQLException, ClassNotFoundException;
    public String generateNewId() throws SQLException, ClassNotFoundException;
    public OrderDetail search(String id) throws SQLException, ClassNotFoundException;
    public boolean save(OrderDetail orderDetailDTO) throws SQLException, ClassNotFoundException;
}
