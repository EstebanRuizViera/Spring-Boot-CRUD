package com.spring.crud.service;

import com.spring.crud.model.Product;
import com.spring.crud.repository.ProductRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService{
    
    private final ProductRepository productRepository;
    
    @Autowired
    public ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }
    
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    
    public Optional<Product> getProduct(Long id){
       return productRepository.findById(id);
    }
    
    public Product saveProduct(Product product){
        return productRepository.save(product);
    }
    
    public Product updateProduct(Product product, Long id){
        
        Optional<Product> optionalProduct = productRepository.findById(id);
        
        if(optionalProduct.isPresent()){
            Product existingProduct = optionalProduct.get();
            
            existingProduct.setName(product.getName());
            existingProduct.setDescription(product.getDescription());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setStock(product.getStock());
            
            return existingProduct;
        }else{
           return null; 
        }
    }
    
    public boolean deleteProduct(Long id){
        if(productRepository.existsById(id)){
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
}
