
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;
import java.util.Scanner;

public class Update{

    public static void main(String[] args) {

        String mysqlDriver = "com.mysql.cj.jdbc.Driver";
        String mysqlUrl = "jdbc:mysql://localhost:3306/first";
        String userName = "root";
        String password = "tiger";
        try {

            Scanner sc=new Scanner(System.in);
            System.out.println(" enter your id");
            int id=sc.nextInt();
            System.out.println(" enter your mark");
            int mark=sc.nextInt();

            Class.forName(mysqlDriver);
            Connection con = DriverManager.getConnection(mysqlUrl, userName, password);
            PreparedStatement stml5=con.prepareStatement(" update student set mark=? where id=?");
            stml5.setInt(1,mark);
            stml5.setInt(2,id);
           int count =stml5.executeUpdate();
            if(count > 0)
            {
                System.out.println(" successfully update");
            }

            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}