/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;
import javax.swing.JOptionPane;
import model.user;
import java.sql.*;

/**
 *
 * @author asus
 */
public class UserDao {
    public static void save(user User)
    {
        String query="insert into user(name,email,mobileNumber,password,gender,age,address)values('"+User.getName()+"','"+User.getEmail()+"','"+User.getMobile()+"','"+User.getPassword()+"','"+User.getGender()+"','"+User.getAge()+"','"+User.getAddress()+"')";
        dbOperations.setDataOrDelete(query,"Registered Successfully! Wait for Admin Approval.");
        
    }
    public static user login(String email,String password)
    {
        user User=null;
        try
        {
            ResultSet rs=dbOperations.getData("select *from user where email='"+email+"' and password='"+password+"'");
            while(rs.next())
            {
                User=new user();
                //User.setStatus(rs.getString("status"));
            }
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,e);
        }
        return User;
    }
}
