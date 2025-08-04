package com.example.layeredarchitecture.entity;

public class Custom {
    //cusstomer details
    private String firstName;
    private String lastName;
    //order details
    private String orderId;
    private String orderDate;
    //item details
    private String itemId;
    private String itemName;

    public Custom(String lastName, String firstName, String orderId, String orderDate, String itemId, String itemName) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.itemId = itemId;
        this.itemName = itemName;
    }

    public Custom() {
    }

    public Custom(String firstName, String itemId, String itemName) {
        this.firstName = firstName;
        this.itemId = itemId;
        this.itemName = itemName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public String getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }
}
