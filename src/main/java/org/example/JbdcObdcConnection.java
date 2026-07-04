package org.example;

import java.sql.*;

public class JbdcObdcConnection {
    String sDBDriver = null;
    String sConnStr = null;
    private static String User = "root";
    private static String Pass = "123456";
    Connection conn = null;
    Statement stmt = null;

    public JbdcObdcConnection() {
        sDBDriver = "com.mysql.cj.jdbc.Driver";  // MySQL 8 驱动，这行必须保留
        sConnStr = "jdbc:mysql://localhost:3306/telephone_book?useSSL=false&serverTimezone=GMT&useUnicode=true&characterEncoding=UTF-8";

        try {
            Class.forName(sDBDriver);
        } catch (ClassNotFoundException classnotfoundexception) {
            System.err.println("加载驱动程序失败：" + classnotfoundexception.getMessage());
        }
    }

    public void getConnection() {
        try {
            conn = DriverManager.getConnection(sConnStr, User, Pass);
            System.out.println("数据库连接成功");
            stmt = conn.createStatement();
        } catch (SQLException sqlexception) {
            System.err.println("获得数据库连接失败：" + sqlexception.getMessage());
        }
    }

    public ResultSet executeQuery(String s) {
        try {
            if (conn == null)
                getConnection();
            if (stmt == null)
                stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(s);
            System.out.println("数据库查询成功");
            return rs;
        } catch (SQLException sqlexception) {
            System.err.println("查询失败" + sqlexception.getMessage());
            return null;
        }
    }

    public boolean executeUpdate(String s) {
        try {
            if (conn == null)
                getConnection();
            if (stmt == null)
                stmt = conn.createStatement();
            stmt.executeUpdate(s);
            return true;
        } catch (SQLException sqlexception) {
            System.err.println("更新操作失败" + sqlexception.getMessage());
            return false;
        }
    }

    public boolean updateBatch(String sql[]) {
        try {
            if (conn == null)
                getConnection();
            if (stmt == null)
                stmt = conn.createStatement();
            for (int i = 0; i < sql.length; i++) {
                if (sql[i] != null)
                    stmt.addBatch(sql[i]);
            }
            stmt.executeBatch();
            return true;
        } catch (Exception e) {
            System.out.println("批处理操作失败" + e.toString());
            return false;
        }
    }

    public void commit() {
        try {
            conn.commit();
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }

    public void close() {
        try {
            if (stmt != null)
                stmt.close();
            if (conn != null)
                conn.close();
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }

    public PreparedStatement prepareStatement(String s) {
        try {
            if (conn == null)
                getConnection();
            if (stmt == null)
                stmt = conn.createStatement();
            PreparedStatement pstmt = conn.prepareStatement(s);
            return pstmt;
        } catch (SQLException sqlexception) {
            System.err.println("查询失败" + sqlexception.getMessage());
            return null;
        }
    }
}