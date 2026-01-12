import java.sql.PreparedStatement;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Scanner;

public class Login {
    public static void main(String args[]){
        String oracleDriver="oracle.jdbc.driver.OracleDriver";
        String oracleUrl="jdbc:oracle:thin:@localhost:1521:xe";
        String userName="SYSTEM";
        String password="manu24";

        try{
            //1.Register Driver
            Class.forName(oracleDriver);
            //2.Connection Establish
            Connection con=DriverManager.getConnection(oracleUrl,userName,password);
            System.out.println("Connection Successfully....");
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter UserName: ");
            String Username=sc.next();
            System.out.println("Enter Password:");
            String passWord=sc.next();
            PreparedStatement stmt=con.prepareStatement("select * from users where uname=? and password=?");{
                stmt.setString(1,Username);
                stmt.setString(2,passWord);
            }
            ResultSet rs=stmt.executeQuery();
            if(rs.next()){
                System.out.println("Login Successfully..!");
            }else{
                System.out.println("Invalid Username & Password");
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}