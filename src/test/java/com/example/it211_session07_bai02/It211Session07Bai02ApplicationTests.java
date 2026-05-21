package com.example.it211_session07_bai02;

import com.example.aopdemo.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class It211Session07Bai02ApplicationTests {

    @Autowired
    private ProductService productService;

    @Test
    void contextLoads() {
    }

    @Test
    void testAddProduct_ShouldThrowException_WhenUserIsNotAdmin() {
        assertThrows(RuntimeException.class, () -> {
            productService.addProduct("Laptop");
        });
    }

    @Test
    void testAddCategory_ShouldThrowException_WhenUserIsNotAdmin() {
        assertThrows(RuntimeException.class, () -> {
            productService.addCategory("Dien thoai");
        });
    }
}
