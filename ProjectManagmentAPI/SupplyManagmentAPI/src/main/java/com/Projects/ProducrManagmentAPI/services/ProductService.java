package com.Projects.ProducrManagmentAPI.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.Projects.ProducrManagmentAPI.DtoObjects.ProductDto;
import com.Projects.ProducrManagmentAPI.models.Product;
import com.Projects.ProducrManagmentAPI.reposetory.ProductRepo;

@Service 
public class ProductService {

    private ProductRepo repo;

    public ProductService(ProductRepo repo)
    {
        this.repo = repo;
    }

    public List<ProductDto> getProducts()
    {   
        List<Product> products = repo.getProducts();
        List<ProductDto> productDtos = new ArrayList<ProductDto>();
        for(Product product: products)
        {
            productDtos.add(new ProductDto(product));
        }
        return productDtos;
    }

    public ProductDto getProduct(int id)
    {   
        return new ProductDto(repo.getProduct(id));
    }
    
    public void addProduct(Product product)
    {   
        repo.addProduct(product);
    }

    @PostMapping("updateproduct")
    public void updateProduct( Product product)
    {   
        repo.updateProduct(product);
    }
    public void deleteProduct( int id)
    {
        Product product = repo.getProduct(id);
        repo.DeleteProduct(product);
    }
    
}
