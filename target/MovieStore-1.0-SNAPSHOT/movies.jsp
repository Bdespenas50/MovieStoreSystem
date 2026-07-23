<%@page import="java.util.ArrayList"%>
<%@page import="com.mycompany.moviestore.Movie"%>

<!DOCTYPE html>
<html>
<head>
    <title>Movie Store</title>
    <meta charset="UTF-8">
</head>

<body>

<h1>Available Movies</h1>

<table border="1">
    <tr>
        <th>Title</th>
        <th>Genre</th>
        <th>Year</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

<%
    ArrayList<Movie> movies = (ArrayList<Movie>) request.getAttribute("movies");

    for(Movie movie : movies) {
%>

    <tr>
        <td><%= movie.getTitle() %></td>
        <td><%= movie.getGenre() %></td>
        <td><%= movie.getYear() %></td>

        <td>
            <%= movie.isAvailable() ? "Available" : "Rented" %>
        </td>

        <td>

            <% if(movie.isAvailable()) { %>

                <form action="rent" method="post">
                    <input type="hidden" name="movieId" value="<%= movie.getMovieId() %>">
                    <input type="hidden" name="customerId" value="1">
                    <button type="submit">Rent</button>
                </form>

            <% } else { %>

                <form action="return" method="post">
                    <input type="hidden" name="movieId" value="<%= movie.getMovieId() %>">
                    <button type="submit">Return</button>
                </form>

            <% } %>

        </td>

    </tr>

<%
    }
%>

</table>

</body>
</html>