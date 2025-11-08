package kelas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {
    
    private Connection mysqlconfig;
    
    public Connection configDB(){
        try {
            String url = "jdbc:mysql://localhost:3306/crudoop_202457201034";
            String user = "root";
            String pass = "";
            
            mysqlconfig = DriverManager.getConnection(url, user, pass);
        } catch (SQLException sQLException) {
            System.err.println(sQLException.getMessage());
        }
        
        return  mysqlconfig;   
    }
    
}

    
    

