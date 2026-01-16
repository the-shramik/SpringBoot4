package com.telusko.service;

import com.telusko.model.Product;
import com.telusko.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public void addProduct(Product obj){
        productRepository.save(obj);
    }
}
