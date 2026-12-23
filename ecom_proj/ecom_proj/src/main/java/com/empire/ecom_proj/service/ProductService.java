package com.empire.ecom_proj.service;

import com.empire.ecom_proj.model.Product;
import com.empire.ecom_proj.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;

    public List<Product> getProducts(){
        return productRepo.findAll();
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {


        product.setImageName(imageFile.getName());
        product.setImageType(imageFile.getContentType());
        product.setImageDate(imageFile.getBytes());
        return productRepo.save(product);
    }

    public Product getProduct(int id) {
        return productRepo.findById(id).get();
    }

    public void deleteProduct(int id) {
         productRepo.deleteById(id);
    }

    public Product updateProduct(int id, Product prod) {
        return productRepo.findById(id).map(eProd-> {
            eProd.setName(prod.getName());
            eProd.setPrice(prod.getPrice());
            Product newP = productRepo.save(eProd);
            return newP;
        }).get();
    }

    public List<Product> searchProducts(String keyword) {
        return productRepo.searchProduct(keyword);
    }
}
