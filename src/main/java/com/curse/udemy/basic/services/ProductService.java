package com.curse.udemy.basic.services;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import com.curse.udemy.basic.models.Product;
import com.curse.udemy.basic.repositories.ProductRepository;

public class ProductService {

    private ProductRepository repository = new ProductRepository();
    
    public List<Product> findAll(){
        return repository.findAll().stream().map(p -> {
            Double priceImp = p.getPrice() * 1.25d;
            p.setPrice(priceImp.longValue());
        }).collect(Collectors.toList());
    }

    public Product findById(Long id){
        return repository.findById(id);
    }
}
