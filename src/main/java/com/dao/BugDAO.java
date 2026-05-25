package com.issue.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.issue.model.Bug;
import com.issue.util.DBConnection;

public class BugDAO {

    public void addBug(Bug bug) {

        String sql =
                "INSERT INTO bugs(title, description, status) VALUES(?,?,?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, bug.getTitle());
            ps.setString(2, bug.getDescription());
            ps.setString(3, bug.getStatus());

            ps.executeUpdate();

            System.out.println("Bug Added");

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void viewBugs() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM bugs");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("id") + " "
                        + rs.getString("title") + " "
                        + rs.getString("status")
                );
            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}