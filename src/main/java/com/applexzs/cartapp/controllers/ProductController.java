package com.applexzs.cartapp.controllers;


import com.applexzs.cartapp.models.entities.Product;
import com.applexzs.cartapp.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:5173")
public class ProductController {

    @Autowired
    private IProductService service;

    @GetMapping("/products")
    public List<Product> list() {
        return service.findAll();
    }
}
