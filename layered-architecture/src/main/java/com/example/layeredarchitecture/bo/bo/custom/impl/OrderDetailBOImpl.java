package com.example.layeredarchitecture.bo.bo.custom.impl;

import com.example.layeredarchitecture.bo.OrderDetailBO;
import com.example.layeredarchitecture.dao.DAOFactory;
import com.example.layeredarchitecture.dao.custom.OrderDetailDAO;
import com.example.layeredarchitecture.entity.OrderDetail;

import java.sql.SQLException;

public class OrderDetailBOImpl implements OrderDetailBO {

//    OrderDetailDAO orderDetailDAO = new OrderDetailDAOImpl();
OrderDetailDAO orderDetailDAO =
        (OrderDetailDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.ORDER_DETAIL);

    @Override
    public Boolean saveOrderDetail(OrderDetail entity) throws SQLException,ClassNotFoundException {
        return orderDetailDAO.save(entity);
    }
}
