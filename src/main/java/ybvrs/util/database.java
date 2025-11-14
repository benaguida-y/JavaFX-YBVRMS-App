package ybvrs;

import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author Youness Benaguida
 */

public class database {
    
    public static Connection ConnectDb(){
    
        try {
            Class.forName("com.mysql.jdbc.Driver");
            
            Connection connect = DriverManager.getConnection("jdbc:mysql://localhost/rentalcar","root","");
            return connect;
            
        } catch(Exception e){e.printStackTrace();}
            return null;
    }
}
