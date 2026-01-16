package com.telusko;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Product {

    @Autowired
    Alien alien;

    public void order(){
        alien.placeOrder();
    }

}
