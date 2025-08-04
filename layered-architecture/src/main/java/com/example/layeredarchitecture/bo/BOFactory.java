package com.example.layeredarchitecture.bo;

import com.example.layeredarchitecture.bo.bo.custom.impl.CustomerBOImpl;
import com.example.layeredarchitecture.bo.bo.custom.impl.ItemBOImpl;
import com.example.layeredarchitecture.bo.bo.custom.impl.OrderDetailBOImpl;
import com.example.layeredarchitecture.bo.bo.custom.impl.PlaceOrderBOImpl;
import com.example.layeredarchitecture.dao.DAOFactory;
import com.example.layeredarchitecture.dao.SuperDAO;
import com.example.layeredarchitecture.dao.impl.*;

public class BOFactory {
    private static BOFactory boFactory;

    private BOFactory() {

    }

    public static BOFactory getBoFactory() {
        return (boFactory == null) ? boFactory = new BOFactory() : boFactory;
    }

    public enum BOTypes {
        CUSTOMER,
        ITEM,
        ORDER,
        ORDER_DETAIL
//        QUERY
    }

    public SuperBO getBo(BOFactory.BOTypes boType) {
        switch(boType) {
            case CUSTOMER:
                return new CustomerBOImpl();
            case ITEM:
                return new ItemBOImpl();
            case ORDER:
                return new PlaceOrderBOImpl();
            case ORDER_DETAIL:
                return new OrderDetailBOImpl();
//            case QUERY:
//                return new QueryBOImpl();
            default:
                return null;
        }
    }
}
