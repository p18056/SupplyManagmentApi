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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Projects.ProducrManagmentAPI.DtoObjects.ProductDto;
import com.Projects.ProducrManagmentAPI.models.Product;
import com.Projects.ProducrManagmentAPI.reposetory.ProductRepo;
import com.Projects.ProducrManagmentAPI.services.ProductService;


@RestController 
@RequestMapping ("/products")
public class ProductController {

    private ProductService service;

    public ProductController(ProductService productService)
    {
        this.service = productService;
    }

    @GetMapping("/getproducts")
    public List<ProductDto> Products()
    {   
        return service.getProducts();
    }

    @GetMapping("getproducts/{id}")
    public ProductDto getProduct(@PathVariable int id)
    {   
        return service.getProduct(id);
    }
    
    @PostMapping("createproduct")
    public void createProduct(@RequestBody Product product)
    {   
        service.addProduct(product);
    }

    @PostMapping("updateproduct")
    public void updateProduct(@RequestBody Product product)
    {   
        service.updateProduct(product);
    }
    @PostMapping("deleteproduct")
    public void deleteProduct(@PathVariable int id)
    {
        service.deleteProduct(id);
    }
}
