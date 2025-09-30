package com.southwind.test;

import java.sql.*;
import com.southwind.util.JDBCUtil;

public class MySQLConnectionTest {
    public static void main(String[] args) {
        System.out.println("=== MySQL 连接测试 ===");
        
        // 测试1: 使用JDBCUtil连接
        System.out.println("\n1. 测试JDBCUtil连接:");
        testJDBCUtilConnection();
        
        // 测试2: 直接连接测试
        System.out.println("\n2. 测试直接连接:");
        testDirectConnection();
        
        // 测试3: 测试数据库操作
        System.out.println("\n3. 测试数据库操作:");
        testDatabaseOperations();
    }
    
    private static void testJDBCUtilConnection() {
        Connection connection = null;
        try {
            connection = JDBCUtil.getConnection();
            if (connection != null && !connection.isClosed()) {
                System.out.println("✅ JDBCUtil连接成功!");
                System.out.println("   数据库URL: " + connection.getMetaData().getURL());
                System.out.println("   数据库产品: " + connection.getMetaData().getDatabaseProductName());
                System.out.println("   数据库版本: " + connection.getMetaData().getDatabaseProductVersion());
            } else {
                System.out.println("❌ JDBCUtil连接失败!");
            }
        } catch (SQLException e) {
            System.out.println("❌ JDBCUtil连接异常: " + e.getMessage());
            e.printStackTrace();
        } finally {
            JDBCUtil.release(connection, null, null);
        }
    }
    
    private static void testDirectConnection() {
        String driverName = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/dormitory?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true";
        String user = "root";
        String password = "889006";
        
        Connection connection = null;
        try {
            Class.forName(driverName);
            connection = DriverManager.getConnection(url, user, password);
            if (connection != null && !connection.isClosed()) {
                System.out.println("✅ 直接连接成功!");
                System.out.println("   数据库URL: " + connection.getMetaData().getURL());
                System.out.println("   数据库产品: " + connection.getMetaData().getDatabaseProductName());
                System.out.println("   数据库版本: " + connection.getMetaData().getDatabaseProductVersion());
            } else {
                System.out.println("❌ 直接连接失败!");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("❌ 驱动类未找到: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("❌ 直接连接异常: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    private static void testDatabaseOperations() {
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        
        try {
            connection = JDBCUtil.getConnection();
            if (connection == null) {
                System.out.println("❌ 无法获取数据库连接!");
                return;
            }
            
            statement = connection.createStatement();
            
            // 测试查询系统管理员表
            System.out.println("   测试查询system_admin表:");
            resultSet = statement.executeQuery("SELECT COUNT(*) as count FROM system_admin");
            if (resultSet.next()) {
                int count = resultSet.getInt("count");
                System.out.println("   ✅ system_admin表存在，记录数: " + count);
            }
            
            // 测试查询宿舍管理员表
            System.out.println("   测试查询dormitory_admin表:");
            resultSet = statement.executeQuery("SELECT COUNT(*) as count FROM dormitory_admin");
            if (resultSet.next()) {
                int count = resultSet.getInt("count");
                System.out.println("   ✅ dormitory_admin表存在，记录数: " + count);
            }
            
            // 测试查询学生表
            System.out.println("   测试查询student表:");
            resultSet = statement.executeQuery("SELECT COUNT(*) as count FROM student");
            if (resultSet.next()) {
                int count = resultSet.getInt("count");
                System.out.println("   ✅ student表存在，记录数: " + count);
            }
            
        } catch (SQLException e) {
            System.out.println("❌ 数据库操作异常: " + e.getMessage());
            e.printStackTrace();
        } finally {
            JDBCUtil.release(connection, statement, resultSet);
        }
    }
} 