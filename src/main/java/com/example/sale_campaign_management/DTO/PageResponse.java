package com.example.sale_campaign_management.DTO;

import com.example.sale_campaign_management.model.Product;
import org.springframework.http.HttpStatus;

import java.util.List;

public class PageResponse {
    private List<Product> products;
    private int page;
    private int size;
    private int totalPages;
    private long totalProducts;
    private HttpStatus status;
    private String message;

    public PageResponse() {}

    public PageResponse(List<Product> products, int page, int size, int totalPages, long totalProducts, HttpStatus status, String message) {
        this.products = products;
        this.page = page;
        this.size = size;
        this.totalPages = totalPages;
        this.totalProducts = totalProducts;
        this.status = status;
        this.message = message;
    }

    public List<Product> getProducts() {
        return products;
    }

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public long getTotalProducts() {
        return totalProducts;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
