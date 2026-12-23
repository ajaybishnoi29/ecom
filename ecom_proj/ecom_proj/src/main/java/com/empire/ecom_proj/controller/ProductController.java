package com.empire.ecom_proj.controller;

import com.empire.ecom_proj.model.Product;
import com.empire.ecom_proj.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts(){
        List<Product>  prods=service.getProducts();
        return new ResponseEntity<>(prods, HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id){
        Product prod=service.getProduct(id);
        return ResponseEntity.ok().body(prod);
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart  Product product, @RequestPart MultipartFile imageFile){
        try {
            return new ResponseEntity<>(service.addProduct(product, imageFile), HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable int id){
        service.deleteProduct(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/Product/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id, @RequestBody Product prod){
        return new ResponseEntity<>(service.updateProduct(id, prod),HttpStatus.OK);
    }


    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte []> getImage(@PathVariable int productId){
        byte [] img =service.getProduct(productId).getImageDate();
        return new ResponseEntity<>(img, HttpStatus.OK);
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
        return new ResponseEntity<>(service.searchProducts(keyword), HttpStatus.OK);
    }

}
