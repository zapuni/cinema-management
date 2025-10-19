package com.cinema.Controller;

import com.cinema.DAO.ShowtimeSeatDAO;
import com.cinema.Model.Seat;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ShowtimeSeatCtl", urlPatterns = {"/seats"})
public class ShowtimeSeatCtl extends HttpServlet {
    private ShowtimeSeatDAO dao = new ShowtimeSeatDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int showtimeId = Integer.parseInt(req.getParameter("showtimeId"));
        List<Seat> list = dao.getSeatForShowtime(showtimeId);
        req.setAttribute("listSeat", list);
        // pass-through movie and showtime info
        req.setAttribute("movieTitle", req.getParameter("title"));
        req.setAttribute("movieGenre", req.getParameter("genre"));
        req.setAttribute("movieDirector", req.getParameter("director"));
        req.setAttribute("movieDuration", req.getParameter("duration"));
        req.setAttribute("showDate", req.getParameter("showDate"));
        req.setAttribute("startHour", req.getParameter("startHour"));
        req.setAttribute("endHour", req.getParameter("endHour"));
        req.setAttribute("theaterName", req.getParameter("theaterName"));
        req.getRequestDispatcher("/views/customer/SeatSelScr.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Get selected seats
        String[] seatIds = req.getParameterValues("seatId");
        int showtimeId = Integer.parseInt(req.getParameter("showtimeId"));
        
        if (seatIds != null && seatIds.length > 0) {
            // Update status to 'selected' for all selected seats
            for (String sid : seatIds) {
                int seatId = Integer.parseInt(sid);
                dao.updateStatusToSelected(showtimeId, seatId);
            }
        }
        
        // Forward to confirmation with GET method (to show confirmation page)
        req.getRequestDispatcher("/confirm").forward(req, resp);
    }
}


