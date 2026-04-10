package com.edutech.progressive.config;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

import javax.management.RuntimeErrorException;

public class DatabaseConnectionManager {
    private static Properties properties = new Properties(); 

    static{
        try (FileInputStream fis = new FileInputStream("src/main/resources/application.properties")){
                 properties.load(fis);
            }
   
        catch (Exception e) {
            throw new RuntimeException("Error loading properties file",e);
        }
    }
    public static Connection getConnection(){
        try {   String url = properties.getProperty("spring.datasource.url");
                String user = properties.getProperty("spring.datasource.username");
                String password =  properties.getProperty("spring.datasource.password");
                return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            throw new RuntimeException("Database connection failed", e);
        }
    }


}
