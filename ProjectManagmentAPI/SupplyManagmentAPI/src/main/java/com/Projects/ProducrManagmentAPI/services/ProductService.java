package com.Projects.ProducrManagmentAPI.services;

import java.util.ArrayList;
import java.util.List;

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

    public List<ProductDto> getProducts()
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

    public ProductDto getProduct(int id)
    {   
        ProductRepo repo = new ProductRepo();
        return new ProductDto(repo.getProduct(id));
    }
    
    public void addProduct(Product product)
    {   
        ProductRepo repo =  new ProductRepo();
        repo.addProduct(product);
    }

    @PostMapping("updateproduct")
    public void updateProduct( Product product)
    {   
        ProductRepo repo =  new ProductRepo();
        repo.updateProduct(product);
    }
    public void deleteProduct( int id)
    {
        ProductRepo repo =  new ProductRepo();
        Product product = repo.getProduct(id);
        repo.DeleteProduct(product);
    }
    
}
