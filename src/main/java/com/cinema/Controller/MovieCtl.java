package com.cinema.Controller;

import com.cinema.DAO.MovieDAO;
import com.cinema.Model.Movie;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet(name = "MovieCtl", urlPatterns = {"/movie", "/movies"})
public class MovieCtl extends HttpServlet {
    private MovieDAO movieDAO = new MovieDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();
        String action = req.getParameter("action");
        
        // Customer path: /movies -> Show only NOW SHOWING movies
        if ("/movies".equals(path)) {
            List<Movie> list = movieDAO.getNowShowingMovies();
            req.setAttribute("listMovie", list);
            req.getRequestDispatcher("/views/customer/MovieListScr.jsp").forward(req, resp);
        }
        // Management path: /movie
        else if ("/movie".equals(path)) {
            if ("addForm".equals(action)) {
                // Show add movie form
                req.getRequestDispatcher("/views/management/AddMovieScr.jsp").forward(req, resp);
            } else {
                // Show ALL movies for management
                List<Movie> list = movieDAO.getAllMovies();
                req.setAttribute("listMovie", list);
                req.getRequestDispatcher("/views/management/MovieManagementScr.jsp").forward(req, resp);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String title = req.getParameter("title");
        String genre = req.getParameter("genre");
        int duration = Integer.parseInt(req.getParameter("duration"));
        String rating = req.getParameter("rating");
        String director = req.getParameter("director");
        String actors = req.getParameter("actors");
        LocalDateTime releaseDate = LocalDateTime.parse(req.getParameter("releaseDate"));
        String ageLimit = req.getParameter("ageLimit");
        String poster = req.getParameter("poster");
        String status = req.getParameter("status");
        String description = req.getParameter("description");

        Movie m = new Movie();
        m.setTitle(title);
        m.setGenre(genre);
        m.setDuration(duration);
        m.setRating(rating);
        m.setDirector(director);
        m.setActors(actors);
        m.setReleaseDate(releaseDate);
        m.setAgeLimit(ageLimit);
        m.setPoster(poster);
        m.setStatus(status);
        m.setDescription(description);
        boolean ok = movieDAO.saveMovie(m);
        if (ok) {
            resp.sendRedirect(req.getContextPath() + "/movie");
        } else {
            req.setAttribute("error", "Cannot save movie");
            req.getRequestDispatcher("/views/management/AddMovieScr.jsp").forward(req, resp);
        }
    }
}


