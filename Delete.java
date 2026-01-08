import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;
import java.util.Scanner;

public class Delete {

    public static void main(String[] args) {

        String mysqlDriver = "com.mysql.cj.jdbc.Driver";
        String mysqlUrl = "jdbc:mysql://localhost:3306/first";
        String userName = "root";
        String password = "tiger";
        try {

            Class.forName(mysqlDriver);
            Connection con = DriverManager.getConnection(mysqlUrl, userName, password);
            Scanner sc=new Scanner(System.in);
            System.out.println(" enter your id");
            int id=sc.nextInt();
            PreparedStatement stml6=con.prepareStatement(" delete from student where id=?");
            stml6.setInt(1,id);
            int count=stml6.executeUpdate();
            if(count > 0)
            {
                System.out.println(" delete successfully");
            }

            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}