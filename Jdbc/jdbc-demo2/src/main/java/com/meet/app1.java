package com.meet;
import java.sql.*;
public class app1{
    public static void main(String[] args) throws SQLException , Exception {
        String url = "jdbc:mysql://localhost:3306/startersql";
        String uname = "root";
        String pass = "root123";

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);

        String query = "SELECT * FROM users";

        PreparedStatement pst = con.prepareStatement(query);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            System.out.println(rs.getInt("id")+" "+rs.getString("name"));
        }

        con.close();
        rs.close();
    }
}

