package com.shehan.ecom.controller;

import com.shehan.ecom.model.product;
import com.shehan.ecom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service;

    @RequestMapping("/")
    public String greet(){

        return "Hello world";
    }

    @GetMapping("/products")
    public List<product> getAllProduct() {

        return service.getAllProducts();

    }
}
