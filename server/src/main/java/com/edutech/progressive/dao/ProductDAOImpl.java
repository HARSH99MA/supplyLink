package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Product;

public class ProductDAOImpl implements ProductDAO {
    private Connection connection;

    public ProductDAOImpl() {
        this.connection = DatabaseConnectionManager.getConnection();
    }

    @Override
    public int addProduct(Product product) {
        String query = "INSERT INTO product (warehouse_id , product_name , product_description , quantity , price ) values (? , ? , ? , ? ,?)";
        try {
            PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, product.getWarehouseId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getProductDescription());
            ps.setInt(4, product.getQuantity());
            ps.setLong(5, product.getPrice());
             ps.executeUpdate();
             ResultSet rs = ps.getGeneratedKeys();
             if(rs.next()){
                return rs.getInt(1);
             }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    @Override
    public Product getProductById(int productId) {
        String query = "Select * from product where product_id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                return new Product(rs.getInt("product_id"), rs.getInt("warehouse_id"), rs.getString("product_name"),
                        rs.getString("product_description"), rs.getInt("quantity"), rs.getLong("price"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void updateProduct(Product product) {
        String query = "UPDATE product set product_name = ? , product_description =? , quantity = ? , price = ?  where product_id =?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, product.getProductName());
            ps.setString(2, product.getProductDescription());
            ps.setInt(3, product.getQuantity());
            ps.setLong(4, product.getPrice());
            ps.setInt(5, product.getProductId());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteProduct(int productId) {
        String query = "Delete from product where product_id =?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, productId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        String query = "Select * from product";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getInt("product_id"), rs.getInt("warehouse_id"), rs.getString("product_name"),
                        rs.getString("product_description"), rs.getInt("quantity"), rs.getLong("price")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

}
