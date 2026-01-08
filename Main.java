import java.sql.Connection;
import java.sql.DriverManager;

public class Main {

    public static void main(String[] args) {

        String mysqlDriver = "com.mysql.cj.jdbc.Driver";
        String mysqlUrl = "jdbc:mysql://localhost:3306/first";
        String userName = "root";
        String password = "tiger";
        try {
//Register Driver
            Class.forName(mysqlDriver);
//Create Connection
            Connection con = DriverManager.getConnection(mysqlUrl, userName, password);
            con.close();
            System.out.println("CONNECTION SUCCESSFUL...");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}