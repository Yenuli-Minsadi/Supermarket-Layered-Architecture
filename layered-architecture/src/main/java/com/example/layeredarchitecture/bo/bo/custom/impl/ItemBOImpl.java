package com.example.layeredarchitecture.bo.bo.custom.impl;

import com.example.layeredarchitecture.bo.ItemBO;
import com.example.layeredarchitecture.dao.DAOFactory;
import com.example.layeredarchitecture.dao.custom.ItemDAO;
import com.example.layeredarchitecture.dto.ItemDTO;
import com.example.layeredarchitecture.entity.Item;

import java.sql.SQLException;
import java.util.ArrayList;

public class ItemBOImpl implements ItemBO {
//    ItemDAO itemDAO = new ItemDAOImpl();
ItemDAO itemDAO =
        (ItemDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.ITEM);

    @Override
    public ArrayList<ItemDTO> getAllItems() throws SQLException, ClassNotFoundException {
        ArrayList<Item> entity = itemDAO.getAll();
        ArrayList<ItemDTO> itemDTO = new ArrayList<>();
        //for loop
        for(Item items: entity) {
            itemDTO.add(new ItemDTO(items.getCode(), items.getDescription(), items.getUnitPrice(), items.getQtyOnHand()));
        }
        return itemDTO;
    }

    @Override
    public Boolean saveItem(ItemDTO itemDTO) throws SQLException,ClassNotFoundException {
        return itemDAO.save(
                new Item(
                        itemDTO.getCode(),
                        itemDTO.getDescription(),
                        itemDTO.getUnitPrice(),
                        itemDTO.getQtyOnHand()));

    }

    @Override
    public Boolean updateItem(ItemDTO itemDTO) throws SQLException,ClassNotFoundException {
        return itemDAO.update(
                new Item(
                        itemDTO.getCode(),
                        itemDTO.getDescription(),
                        itemDTO.getUnitPrice(),
                        itemDTO.getQtyOnHand()));
    }

    @Override
    public Boolean existItem(String id) throws SQLException,ClassNotFoundException {
        return itemDAO.exist(id);
    }

    @Override
    public Boolean deleteItem(String id) throws SQLException,ClassNotFoundException {
        return itemDAO.delete(id);
    }

    @Override
    public String generateNewItemId() throws SQLException,ClassNotFoundException {
        return itemDAO.generateNewId();
    }

    @Override
    public Item searchItem(String id) throws SQLException, ClassNotFoundException {
        return itemDAO.search(id);
    }


}
