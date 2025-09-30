package com.southwind.util;

import java.sql.*;

/**
 * JDBC 工具类，负责提供数据库连接获取与资源释放的通用方法。
 * <p>
 * 使用前请根据实际环境修改下面的连接配置（驱动、URL、用户名、密码）。
 * 建议将敏感信息通过外部配置或环境变量管理，避免明文存储在代码库中。
 * </p>
 */
public class JDBCUtil {
    /**
     * MySQL JDBC 驱动类名（MySQL 8+ 推荐 com.mysql.cj.jdbc.Driver）。
     */
    private static String driverName = "com.mysql.cj.jdbc.Driver";

    /**
     * 数据库连接 URL。
     * 参数说明：
     * - useUnicode / characterEncoding：设置字符集为 UTF-8，避免中文乱码
     * - useSSL=false：开发环境一般关闭 SSL
     * - serverTimezone：指定时区，避免时区相关警告
     * - allowPublicKeyRetrieval=true：允许在未预先分发公钥的情况下检索公钥（仅在需要时启用）
     */
    private static String url = "jdbc:mysql://localhost:3306/dormitory?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true";

    /**
     * 数据库用户名。
     */
    private static String user = "root";

    /**
     * 数据库密码（建议通过外部配置管理）。
     */
    private static String password = "889006";

    /**
     * 类加载时注册 JDBC 驱动。
     */
    static {
        try {
            Class.forName(driverName);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * 获取数据库连接。
     *
     * @return 成功返回可用的 {@link Connection}，失败返回 {@code null}
     */
    public static Connection getConnection(){
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return connection;
    }

    /**
     * 安全释放 JDBC 资源。各资源非空时将按 Connection、Statement、ResultSet 顺序分别尝试关闭。
     *
     * @param connection 数据库连接，可为 null
     * @param statement  执行语句对象，可为 null
     * @param resultSet  结果集对象，可为 null
     */
    public static void release(Connection connection, Statement statement, ResultSet resultSet){
        try {
            if(connection != null){
                connection.close();
            }
            if(statement != null){
                statement.close();
            }
            if(resultSet != null){
                resultSet.close();
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }
}
