package com.telusko.service;

import com.telusko.model.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public void addProduct(Product obj){
        System.out.println("method called!");
    }

    public boolean available(){
        return true;
    }
}
