package com.example.SimpleWebApp.Service;

import com.example.SimpleWebApp.Model.Product;
import com.example.SimpleWebApp.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class ProductService {

//    List<Product> productList = new ArrayList<>(Arrays.asList(
//            new Product(101 ,"Iphone17" ,150000),
//            new Product(102,"Canon Camera", 65000),
//            new Product(103,"Thar Camera", 233000)));

    @Autowired
    ProductRepo productRepo;

    public Product getproductById(int productId) {
        return productRepo.findById(productId).orElse(new Product());
    };
    public List<Product> getProducts(){
        return productRepo.findAll();
    }
    public void addProduct( Product product){
        productRepo.save(product);
    }
    public void updateProduct( Product product){
        productRepo.save(product);
    }
    public void deleteProduct(int productID){
       productRepo.deleteById(productID);
    }
}
