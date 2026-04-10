package com.edutech.progressive.service.impl;

import java.util.List;

import com.edutech.progressive.dao.ProductDAO;
import com.edutech.progressive.entity.Product;

public class ProductServiceImplJdbc implements ProductDAO {
    ProductDAO productDAO;

    public ProductServiceImplJdbc(ProductDAO productDAO ){
        this.productDAO = productDAO;
    }

    @Override
    public int addProduct(Product product) {
        return productDAO.addProduct(product);
    }

    @Override
    public Product getProductById(int productId) {
        return productDAO.getProductById(productId);
    }

    @Override
    public void updateProduct(Product product) {
        productDAO.updateProduct(product);
        ;
    }

    @Override
    public void deleteProduct(int productId) {
        productDAO.deleteProduct(productId);
    }

    @Override
    public List<Product> getAllProducts() {
        return productDAO.getAllProducts();
    }

}