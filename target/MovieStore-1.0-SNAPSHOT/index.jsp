<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String movie1 = "The Batman";
    String genre1 = "Action";

    String movie2 = "Toy Story";
    String genre2 = "Animation";

    String movie3 = "Jurassic Park";
    String genre3 = "Adventure";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Movie Store</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<header>
    <h1>Movie Store</h1>

    <nav>
        <a href="index.jsp">Home</a>
        <a href="movies">Movies</a>
        <a href="#">Contact</a>
    </nav>
</header>


<main>

    <section class="hero">
        <h2>Welcome to the Movie Store</h2>
        <p>Find your favorite movies all in one place.</p>

        <form action="movies" method="get">
            <button type="submit">Browse Movies</button>
        </form>

    </section>


    <section class="movies">

        <div class="card">
            <h3><%= movie1 %></h3>
            <p><%= genre1 %> movie description.</p>
        </div>


        <div class="card">
            <h3><%= movie2 %></h3>
            <p><%= genre2 %> movie description.</p>
        </div>


        <div class="card">
            <h3><%= movie3 %></h3>
            <p><%= genre3 %> movie description.</p>
        </div>

    </section>

</main>


<footer>
    <p>© 2026 Movie Store</p>
</footer>


</body>
</html>