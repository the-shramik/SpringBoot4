package com.telusko.model;

import org.springframework.stereotype.Component;

@Component
public class Alien implements User {

    public void placeOrder(){
        System.out.println("Alien Product Placed!");
    }

    
}
