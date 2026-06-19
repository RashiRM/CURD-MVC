package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import model.User;
import util.DBConnection;

public class UserDao {

    public boolean register(User user) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "INSERT INTO users(username,email,password,role) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRole());

            int rows = ps.executeUpdate();

            if(rows > 0) {
                status = true;
                System.out.println("Inserted Successfully");
            }

            ps.close();
            con.close();

        } catch(Exception e) {

            System.out.println("Registration Error:");
            e.printStackTrace();

        }

        return status;
    }
}