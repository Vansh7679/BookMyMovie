package config;

import com.mysql.cj.result.BufferedRowList;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConfig {

     static String url = "jdbc:mysql://localhost:3306/bookmymovie";

     static String username="root";
    static  String password="KUMar@1234";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url,username,password);
    }

};
