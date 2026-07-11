package org.example.app.productcatalogueservice_prj.controller;
import org.example.app.productcatalogueservice_prj.dtos.ProductDto;
import org.example.app.productcatalogueservice_prj.models.Product;
import org.example.app.productcatalogueservice_prj.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private IProductService productService;

    @GetMapping("/allProducts")
    public List<ProductDto> getAllProducts() {
        return null;
    }

    @GetMapping("/id")
    public ProductDto getProductbyId(@PathVariable Long id) {
        return null;
    }

    @PostMapping("/product")
    public ProductDto createProduct(@RequestParam ProductDto productDto) {
        return null;
    }


}
