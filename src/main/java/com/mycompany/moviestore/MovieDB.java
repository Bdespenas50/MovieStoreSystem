package com.mycompany.moviestore;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MovieDB {

    public static ArrayList<Movie> getMovies() {

        ArrayList<Movie> movies = new ArrayList<>();

        String sql = "SELECT * FROM movies";

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Movie movie = new Movie(
                    rs.getInt("movie_id"),
                    rs.getString("title"),
                    rs.getString("genre"),
                    rs.getInt("year"),
                    rs.getBoolean("available")
                );

                movies.add(movie);
            }

            conn.close();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return movies;
    }
}