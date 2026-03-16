package com.example.sale_campaign_management.controller;

import com.example.sale_campaign_management.DTO.PageResponse;
import com.example.sale_campaign_management.model.Product;
import com.example.sale_campaign_management.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("products")
public class ProductController {
    @Autowired
    ProductService productService;

    @PostMapping("save-all")
    public void saveAll(@RequestBody List<Product> products) {
        productService.addProducts(products);
    }

    @GetMapping("get")
    public PageResponse get(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productService.getProducts(pageable);
    }
}
