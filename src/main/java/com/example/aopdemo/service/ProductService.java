package com.example.aopdemo.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public void addProduct(String productName) {
        System.out.println("Da them san pham: " + productName);
    }

    public void addCategory(String categoryName) {
        System.out.println("Da them danh muc: " + categoryName);
    }
}
