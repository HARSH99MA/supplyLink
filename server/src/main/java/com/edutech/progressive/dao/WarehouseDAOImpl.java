package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Warehouse;

public class WarehouseDAOImpl implements WarehouseDAO {

    private Connection connection;

    public WarehouseDAOImpl() {
        this.connection = DatabaseConnectionManager.getConnection();
    }

    @Override
    public int addWarehouse(Warehouse warehouse) {
        String query = "INSERT INTO warehouse (supplier_id, warehouse_name, location, capacity) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, warehouse.getSupplierId());
            ps.setString(2, warehouse.getWarehouseName());
            ps.setString(3, warehouse.getLocation());
            ps.setInt(4, warehouse.getCapacity());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    @Override
    public Warehouse getWarehouseById(int warehouseId) {
        String query = "SELECT * FROM warehouse WHERE warehouse_id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, warehouseId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Warehouse(rs.getInt("warehouse_id"), rs.getInt("supplier_id"),
                        rs.getString("warehouse_name"), rs.getString("location"), rs.getInt("capacity"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void updateWarehouse(Warehouse warehouse) {
        String query = "UPDATE warehouse SET supplier_id = ?, warehouse_name = ?, location = ?, capacity = ? WHERE warehouse_id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, warehouse.getSupplierId());
            ps.setString(2, warehouse.getWarehouseName());
            ps.setString(3, warehouse.getLocation());
            ps.setInt(4, warehouse.getCapacity());
            ps.setInt(5, warehouse.getWarehouseId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteWarehouse(int warehouseId) {
        String query = "DELETE FROM warehouse WHERE warehouse_id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, warehouseId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Warehouse> getAllWarehouse() {
        List<Warehouse> list = new ArrayList<>();
        String query = "SELECT * FROM warehouse";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Warehouse(rs.getInt("warehouse_id"), rs.getInt("supplier_id"),
                        rs.getString("warehouse_name"), rs.getString("location"), rs.getInt("capacity")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
