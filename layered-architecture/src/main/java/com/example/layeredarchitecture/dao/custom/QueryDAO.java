package com.example.layeredarchitecture.dao.custom;

import com.example.layeredarchitecture.dao.SuperDAO;
import com.example.layeredarchitecture.dto.CustomDTO;

import java.sql.SQLException;
import java.util.List;

//join query implementations

public interface QueryDAO extends SuperDAO {
    List<CustomDTO> getAllCustomersByOrderCount() throws SQLException,ClassNotFoundException;
    List<CustomDTO> getAllCustomersItems() throws SQLException,ClassNotFoundException;
}
