package com.mycompany.moviestore;

import java.sql.*;

public class RentalDB {

    public static void addRental(int customerId, int movieId) {

        String rentalSql = 
        "INSERT INTO rentals (customer_id, movie_id, rental_date) "
        + "VALUES (?, ?, CURDATE())";

        String updateMovieSql =
        "UPDATE movies SET available = 0 WHERE movie_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            // Add rental record
            PreparedStatement ps = con.prepareStatement(rentalSql);

            ps.setInt(1, customerId);
            ps.setInt(2, movieId);

            ps.executeUpdate();

            ps.close();

            // Mark movie as unavailable
            PreparedStatement updatePs = con.prepareStatement(updateMovieSql);

            updatePs.setInt(1, movieId);

            updatePs.executeUpdate();

            updatePs.close();

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}