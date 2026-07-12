package org.example.app.productcatalogueservice_prj.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter

public class Category extends BaseModel{
    private String description;
    private List<Product> products;

}
