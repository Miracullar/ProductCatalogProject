package org.example.app.productcatalogueservice_prj.controller;
import org.example.app.productcatalogueservice_prj.dtos.CategoryDto;
import org.example.app.productcatalogueservice_prj.dtos.FakeStoreProductDto;
import org.example.app.productcatalogueservice_prj.dtos.ProductDto;
import org.example.app.productcatalogueservice_prj.models.Category;
import org.example.app.productcatalogueservice_prj.models.Product;
import org.example.app.productcatalogueservice_prj.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private IProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductbyId(@PathVariable Long productId) {
        if (productId <= 0L) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.BAD_REQUEST);
        }

        Product product = from(productService.getProductById(productId));
        if (product !=null) {
            ProductDto productDto = from(product);
            return new ResponseEntity<>(productDto, HttpStatus.OK);
        }
        return new ResponseEntity<>((HttpHeaders)null,HttpStatus.NOT_FOUND);
    }


    @PutMapping("/products/{productId}")
    public ProductDto replaceProduct(@PathVariable Long productId,
                                     @RequestBody ProductDto inputProductDto)
    {
        Product inputProduct = from(inputProductDto);
        Product response = productService.replaceProduct(inputProduct,productId);
        if(response !=null) {
            return from(response);
        }

        return null;
    }

    @GetMapping("/allProducts")
    public List<ProductDto> getAllProducts() {
        return null;
    }




    @PostMapping("/products")
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto input) {
        Product inputProduct = from(input);
        try {
            Product output = productService.createProduct(inputProduct);
            ProductDto response = from(output);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception exception) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.CONFLICT);
        }
    }




    private Product from(ProductDto productDto) {
        Product product = new Product();
        product.setId(productDto.getId());
        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setImageUrl(productDto.getImageUrl());
        product.setDescription(productDto.getDescription());
        if (productDto.getCategory() != null) {
            Category category = new Category();
            category.setName(productDto.getCategory().getName());
            category.setId(productDto.getCategory().getId());
            product.setCategory(category);
        }
        return product;
    }
    private ProductDto from(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setName(product.getName());
        productDto.setId(product.getId());
        productDto.setDescription(product.getDescription());
        productDto.setPrice(product.getPrice());
        productDto.setImageUrl(product.getImageUrl());
        if(product.getCategory() != null) {
            CategoryDto categoryDto = new CategoryDto();
            categoryDto.setDescription(product.getCategory().getDescription());
            categoryDto.setName(product.getCategory().getName());
            categoryDto.setId(product.getCategory().getId());
            productDto.setCategory(categoryDto);
        }

        return productDto;
    }


}
