package bank.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class com {
    Connection connection;
    Statement statement;
    public com(){
        try{
            connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/banksys","root","@Avinash79");
            statement=connection.createStatement();

        }catch(Exception e){
            e.printStackTrace();

        }
    }
}
