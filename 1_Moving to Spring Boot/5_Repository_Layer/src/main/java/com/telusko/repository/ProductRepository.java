package com.telusko.repository;

import com.telusko.model.Product;
import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {

    public void save(Product obj){
        System.out.println("product saved!");
    }
}
