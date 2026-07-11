package org.example.app.productcatalogueservice_prj.service;

import org.example.app.productcatalogueservice_prj.models.Product;

import java.util.List;

public interface IProductService {
    Product getProductById(Long id);

    List<Product> getAllProducts();

    Product createProduct(Product product);

    Product replaceProduct(Product product,Long id);

    void deleteProduct(Long id);

    List<Product> getAllActiveProducts();
}
