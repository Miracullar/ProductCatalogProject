package org.example.app.productcatalogueservice_prj.service;

import org.example.app.productcatalogueservice_prj.models.Product;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductService implements IProductService {
    
    @GetMapping("https://fakestoreapi.com/products/{id}")
    public Product getProductById(@Pathvariable Long id) {
        return null;
    }
    //Working push??

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }


    @Override
    public Product createProduct(Product product) {
        return null;
    }

    @Override
    public Product replaceProduct(Product product, Long id) {
        return null;
    }

    @Override
    public void deleteProduct(Long id) {

    }

    @Override
    public List<Product> getAllActiveProducts() {
        return List.of();
    }
}
