/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;
import javax.swing.JOptionPane;
import java.sql.*;
/**
 *
 * @author asus
 */
public class tables {
    public static void main(String[] args)
    {
        try{
           String userTable="create table user(id int AUTO_INCREMENT primary key,name varchar(200),email varchar(200),mobileNumber varchar(20),password varchar(200),UNIQUE (email))";
           //String adminDetails="insert into user(name,email,mobileNumber,password,status) values('Admin',admin)"
           dbOperations.setDataOrDelete(userTable,"User table created successsfully.");
           
            
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,e);
        }
    }
    
}
