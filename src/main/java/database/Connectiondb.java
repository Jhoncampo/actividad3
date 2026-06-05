package database;


import java.sql.Connection;
import java.sql.DriverManager;

public class Connectiondb {

    public static final String URL = "jdbc:mysql://localhost:3306/actividad3";
    public static final String USER = "root";
    public static final String PASSWORD = "root";

    public Connection getConnectiondb(){
        Connection conn = null;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Successful connection");
        }catch (Exception e){
            System.out.println("Error: "+ e.toString());
        }
        return conn;
    }
}
