import java.sql.*;
public class Fetch {
    public static void main(String[] args) {
        String mysqlDriver = "com.mysql.cj.jdbc.Driver";
        String mysqlUrl = "jdbc:mysql://localhost:3306/first";
        String userName = "root";
        String password = "tiger";
        try {
            Class.forName(mysqlDriver);
            Connection con = DriverManager.getConnection(mysqlUrl, userName, password);
            PreparedStatement stml1=con.prepareStatement("select * from student");
            ResultSet rs=stml1.executeQuery();
            while (rs.next())
            {
                System.out.print(rs.getInt("id")+"\t");
                System.out.print(rs.getString("fname")+"\t");
                System.out.print(rs.getString("lname")+"\n");
            }
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}