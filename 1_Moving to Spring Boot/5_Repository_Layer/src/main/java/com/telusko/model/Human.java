package com.telusko.model;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Human implements User {

    public void placeOrder(){
        System.out.println("Human Product Placed!");
    }

}
