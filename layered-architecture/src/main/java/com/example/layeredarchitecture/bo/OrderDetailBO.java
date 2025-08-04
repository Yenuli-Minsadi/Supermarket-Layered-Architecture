package com.example.layeredarchitecture.bo;

import com.example.layeredarchitecture.dto.OrderDetailDTO;
import com.example.layeredarchitecture.entity.OrderDetail;

import java.sql.SQLException;

public interface OrderDetailBO extends SuperBO {

    Boolean saveOrderDetail(OrderDetail entity) throws SQLException,ClassNotFoundException;
}
