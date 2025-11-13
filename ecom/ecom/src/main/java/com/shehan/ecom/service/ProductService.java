package com.shehan.ecom.service;

import com.shehan.ecom.model.product;
import com.shehan.ecom.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;
    public List<product> getAllProducts() {

        return repo.findAll();
    }
}
