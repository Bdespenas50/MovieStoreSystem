package com.mycompany.moviestore;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ReturnDB {

    public static void returnMovie(int movieId) {

        try {
            Connection con = DBConnection.getConnection();

            // Remove rental record
            String deleteSql = 
                "DELETE FROM rentals WHERE movie_id = ?";

            PreparedStatement deletePs = con.prepareStatement(deleteSql);

            deletePs.setInt(1, movieId);

            deletePs.executeUpdate();

            deletePs.close();


            // Make movie available again
            String updateSql =
                "UPDATE movies SET available = 1 WHERE movie_id = ?";

            PreparedStatement updatePs = con.prepareStatement(updateSql);

            updatePs.setInt(1, movieId);

            updatePs.executeUpdate();

            updatePs.close();

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}