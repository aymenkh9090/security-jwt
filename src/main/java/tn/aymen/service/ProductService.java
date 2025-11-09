package tn.aymen.service;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.aymen.model.Product;
import tn.aymen.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // Get All Product
    public List<Product> getAllProduct(){
        return productRepository.findAll();
    }
    // Get product By id
    public Optional<Product> getProductById(Long id){
        return productRepository.findById(id);
    }
    // Save/Update product
    public Product saveProduct(Product product){
        return productRepository.save(product);
    }
    //Delete Product
    public void deleteById(Long id){
        productRepository.deleteById(id);
    }





}
