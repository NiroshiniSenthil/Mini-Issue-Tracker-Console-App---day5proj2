package com.day5proj2.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.day5proj2.models.Bug;
import com.day5proj2.util.DBUtil;

public class BugDAO {

    public void addBug(Bug bug) {

        String query =
                "INSERT INTO bugs(title, description, status) VALUES (?, ?, ?)";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, bug.getTitle());
            ps.setString(2, bug.getDescription());
            ps.setString(3, bug.getStatus());

            ps.executeUpdate();

            System.out.println("Bug added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Bug> getAllBugs() {

        List<Bug> bugList = new ArrayList<>();

        String query = "SELECT * FROM bugs";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Bug bug = new Bug(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("status")
                );

                bugList.add(bug);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bugList;
    }

    public void updateBugStatus(int id, String status) {

        String query = "UPDATE bugs SET status=? WHERE id=?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug updated successfully");
            } else {
                System.out.println("Bug ID not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteBug(int id) {

        String query = "DELETE FROM bugs WHERE id=?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug deleted successfully");
            } else {
                System.out.println("Bug ID not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}