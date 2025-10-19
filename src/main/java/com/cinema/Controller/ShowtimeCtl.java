package com.cinema.Controller;

import com.cinema.DAO.ShowtimeDAO;
import com.cinema.Model.Showtime;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ShowtimeCtl", urlPatterns = {"/showtimes"})
public class   ShowtimeCtl extends HttpServlet {
    private ShowtimeDAO dao = new ShowtimeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int movieId = Integer.parseInt(req.getParameter("movieId"));
        List<Showtime> list = dao.getShowtimesForMovie(movieId);
        req.setAttribute("listShowtime", list);
        // Pass through selected movie info from query (avoid extra DB read)
        req.setAttribute("movieTitle", req.getParameter("title"));
        req.setAttribute("movieGenre", req.getParameter("genre"));
        req.setAttribute("movieDirector", req.getParameter("director"));
        req.setAttribute("movieDuration", req.getParameter("duration"));
        req.getRequestDispatcher("/views/customer/ShowtimeSelScr.jsp").forward(req, resp);
    }
}


