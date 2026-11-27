package com.example.demo;

import java.util.List;

public class OrderPayloadModel {

    private String customerName;

    private String phone;

    private String address;

    private List<OrderItemPayloadModel> items;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<OrderItemPayloadModel> getItems() {
        return items;
    }

    public void setItems(List<OrderItemPayloadModel> items) {
        this.items = items;
    }
}