package com.srinivas.ecommerce.service;

import com.srinivas.ecommerce.model.Product;
import com.srinivas.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo){
        this.repo = repo;
    }

    public List<Product> getByCategory(int category){
        System.out.println("Category received: " + category);
        List<Product> list = repo.getByCategory(category);
        System.out.println("Fetched size: " + list.size());
        return list;
    }

    public List<Product> getAll(){
        return repo.findAll();
    }
}