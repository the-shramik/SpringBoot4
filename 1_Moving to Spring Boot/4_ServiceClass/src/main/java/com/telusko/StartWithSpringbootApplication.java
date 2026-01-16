package com.telusko;

import com.telusko.model.Alien;
import com.telusko.model.Product;
import com.telusko.service.ProductService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StartWithSpringbootApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(StartWithSpringbootApplication.class, args);

        Product obj = context.getBean(Product.class);
        System.out.println(obj.getProductName());
        obj.order();

        ProductService service = context.getBean(ProductService.class);
        service.addProduct(obj);


    }

}
