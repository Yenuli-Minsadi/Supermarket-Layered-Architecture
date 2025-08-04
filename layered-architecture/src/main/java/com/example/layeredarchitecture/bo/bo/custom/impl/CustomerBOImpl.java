package com.example.layeredarchitecture.bo.bo.custom.impl;

import com.example.layeredarchitecture.bo.CustomerBO;
import com.example.layeredarchitecture.dao.DAOFactory;
import com.example.layeredarchitecture.dao.custom.CustomerDAO;
import com.example.layeredarchitecture.dto.CustomerDTO;
import com.example.layeredarchitecture.entity.Customer;

import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerBOImpl implements CustomerBO {
    CustomerDAO customerDAO =
            (CustomerDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.CUSTOMER);

    @Override
    public ArrayList<CustomerDTO> getAllCustomer() throws SQLException, ClassNotFoundException {
        ArrayList<Customer> entity = customerDAO.getAll();
        ArrayList<CustomerDTO> customerDTO = new ArrayList<>();
        //for loop
        for(Customer customer: entity) {
            customerDTO.add(new CustomerDTO(customer.getId(),customer.getName(),customer.getAddress()));
        }
        return customerDTO;
    }

    @Override
    public Boolean saveCustomer(CustomerDTO customerDTO) throws SQLException,ClassNotFoundException {
        return customerDAO.save(
                new Customer(
                        customerDTO.getId(),
                        customerDTO.getName(),
                        customerDTO.getAddress()));
    }

    @Override
    public Boolean updateCustomer(CustomerDTO customerDTO) throws SQLException,ClassNotFoundException {
        return customerDAO.update(
                new Customer(
                        customerDTO.getId(),
                        customerDTO.getName(),
                        customerDTO.getAddress()));
    }

    @Override
    public Boolean existCustomer(String id) throws SQLException,ClassNotFoundException {
        return customerDAO.exist(id);
    }

    @Override
    public Boolean deleteCustomer(String id) throws SQLException,ClassNotFoundException {
        return customerDAO.delete(id);
    }

    @Override
    public String generateNewCustomerId() throws SQLException,ClassNotFoundException {
        return customerDAO.generateNewId();
    }

}
