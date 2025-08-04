package com.example.layeredarchitecture.bo;

import com.example.layeredarchitecture.dto.ItemDTO;
import com.example.layeredarchitecture.entity.Item;

import java.sql.SQLException;
import java.util.ArrayList;

public interface ItemBO extends SuperBO {

    public ArrayList<ItemDTO> getAllItems() throws SQLException, ClassNotFoundException;

    public Boolean saveItem(ItemDTO itemDTO) throws SQLException,ClassNotFoundException;

    public Boolean updateItem(ItemDTO itemDTO) throws SQLException,ClassNotFoundException;

    public Boolean existItem(String id) throws SQLException,ClassNotFoundException;

    public Boolean deleteItem(String id) throws SQLException,ClassNotFoundException;

    public String generateNewItemId() throws SQLException,ClassNotFoundException;

    public Item searchItem(String id) throws SQLException, ClassNotFoundException;
}
