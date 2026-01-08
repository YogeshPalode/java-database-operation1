import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Insert {

    public static void main(String[] args) {

        String mysqlDriver = "com.mysql.cj.jdbc.Driver";
        String mysqlUrl = "jdbc:mysql://localhost:3306/first";
        String userName = "root";
        String password = "tiger";
        try {

            Scanner sc=new Scanner(System.in);
            System.out.println(" enter id");
            int id=sc.nextInt();
            System.out.println(" enter fname");
            String fname=sc.next();
            System.out.println(" enter lname");
            String lname=sc.next();
            System.out.println(" enter age");
            int age=sc.nextInt();

            Class.forName(mysqlDriver);
            Connection con = DriverManager.getConnection(mysqlUrl, userName, password);
            PreparedStatement stml3=con.prepareStatement(" insert into student values (?,?,?,?)");
            stml3.setInt(1,id);
            stml3.setString(2,fname);
            stml3.setString(3,lname);
            stml3.setInt(4,age);
            stml3.executeUpdate();
            System.out.println(" insert successfully");


            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}