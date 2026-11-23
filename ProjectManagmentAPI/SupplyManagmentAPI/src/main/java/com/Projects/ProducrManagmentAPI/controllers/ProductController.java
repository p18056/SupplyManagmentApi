package com.Projects.ProducrManagmentAPI.controllers;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Projects.ProducrManagmentAPI.DtoObjects.ProductDto;
import com.Projects.ProducrManagmentAPI.models.Product;
import com.Projects.ProducrManagmentAPI.reposetory.ProductRepo;


@RestController 
public class ProductController {

    @GetMapping("/products")
    public List<ProductDto> Products()
    {   
        ProductRepo repo = new ProductRepo();
        List<Product> products = repo.getProducts();
        List<ProductDto> productDtos = new ArrayList<ProductDto>();
        for(Product product: products)
        {
            productDtos.add(new ProductDto(product));
        }
        return productDtos;
    }

    @GetMapping("products/{id}")
    public ProductDto getProduct(@PathVariable int id)
    {   
        ProductRepo repo = new ProductRepo();
        return new ProductDto(repo.getProduct(id));
    }
    
    @PostMapping("createproduct")
    public void createProduct(@RequestBody Product product)
    {   
        ProductRepo repo =  new ProductRepo();
        repo.addProduct(product);
    }

    @PostMapping("updateproduct")
    public void updateProduct(@RequestBody Product product)
    {   
        ProductRepo repo =  new ProductRepo();
        repo.updateProduct(product);
    }
    @PostMapping("deleteproduct")
    public void deleteProduct(@PathVariable int id)
    {
        ProductRepo repo =  new ProductRepo();
        Product product = repo.getProduct(id);
        repo.DeleteProduct(product);
    }
}
