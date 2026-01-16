package com.telusko.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Product {

    @Value("Laptop")
    private String productName;

    private User user;

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public User getUser() {
        return user;
    }

    @Autowired
    @Qualifier("alien")
    public void setUser(User user) {
        this.user = user;
    }

    public void order(){
        user.placeOrder();
    }

}
