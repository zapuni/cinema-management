package com.cinema.Controller;

import com.cinema.DAO.LoyaltyCardDAO;
import com.cinema.Model.LoyaltyCard;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "ConfirmCtl", urlPatterns = {"/confirm"})
public class ConfirmCtl extends HttpServlet {
    private LoyaltyCardDAO cardDAO = new LoyaltyCardDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Initialize with seat data if available (first time entry from seat selection)
        String[] seatIds = req.getParameterValues("seatId");
        double ticketPrice = 0;
        StringBuilder seatSummary = new StringBuilder();
        if (seatIds != null && seatIds.length > 0) {
            for (int i = 0; i < seatIds.length; i++) {
                String sid = seatIds[i];
                String label = req.getParameter("seatLabel_" + sid);
                String priceStr = req.getParameter("seatPrice_" + sid);
                if (label == null) label = "Seat" + sid;
                double p = 0;
                try { p = Double.parseDouble(priceStr); } catch (Exception ignored) {}
                ticketPrice += p;
                if (i > 0) seatSummary.append(", ");
                seatSummary.append(label);
            }
        }
        if (seatSummary.length() == 0) seatSummary.append("(no seat)");
        double vat = ticketPrice * 0.10;
        double total = ticketPrice + vat;
        
        req.setAttribute("selectedSeatSummary", seatIds != null && seatIds.length == 1 ? ("1 seat selected: " + seatSummary) : (seatIds != null ? (seatIds.length + " seats selected: " + seatSummary) : "0 seat selected"));
        req.setAttribute("ticketPrice", (int)ticketPrice);
        req.setAttribute("vatAmount", (int)vat);
        req.setAttribute("discountAmount", 0);
        req.setAttribute("totalAmount", (int)total);
        
        // Forward movie and showtime information
        req.setAttribute("movieTitle", req.getParameter("title"));
        req.setAttribute("movieGenre", req.getParameter("genre"));
        req.setAttribute("movieDirector", req.getParameter("director"));
        req.setAttribute("movieDuration", req.getParameter("duration"));
        req.setAttribute("showDate", req.getParameter("showDate"));
        req.setAttribute("startHour", req.getParameter("startHour"));
        req.setAttribute("endHour", req.getParameter("endHour"));
        req.setAttribute("theaterName", req.getParameter("theaterName"));
        
        req.getRequestDispatcher("/views/customer/ConfirmationScr.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String code = req.getParameter("cardCode");
        LoyaltyCard card = null;
        if (code != null && !code.isEmpty()) {
            card = cardDAO.validateDiscount(code);
        }
        // Build selected seat summary and price (from posted data without requery)
        String[] seatIds = req.getParameterValues("seatId");
        double ticketPrice = 0;
        StringBuilder seatSummary = new StringBuilder();
        if (seatIds != null && seatIds.length > 0) {
            for (int i = 0; i < seatIds.length; i++) {
                String sid = seatIds[i];
                String label = req.getParameter("seatLabel_" + sid);
                String priceStr = req.getParameter("seatPrice_" + sid);
                if (label == null) {
                    // fallback to data attributes mapping if provided differently
                    label = "Seat" + sid;
                }
                double p = 0;
                try { p = Double.parseDouble(priceStr); } catch (Exception ignored) {}
                ticketPrice += p;
                if (i > 0) seatSummary.append(", ");
                seatSummary.append(label);
            }
        }
        if (seatSummary.length() == 0) seatSummary.append("(no seat)");
        double vat = ticketPrice * 0.10;
        double discount = 0;
        double discountPercent = 0;
        if (card != null) {
            // Map by totalSpent when available; fallback by tier
            double spent = 0;
            try { spent = Double.parseDouble(req.getParameter("totalSpent")); } catch(Exception ignored) {}
            double percent = spent > 0 ? cardDAO.computeDiscountPercentBySpent(spent) :
                    ("Diamond".equalsIgnoreCase(card.getTier()) ? 0.20 :
                     "Platinum".equalsIgnoreCase(card.getTier()) ? 0.15 :
                     "Gold".equalsIgnoreCase(card.getTier()) ? 0.10 : 0.05);
            discount = ticketPrice * percent;
            discountPercent = percent * 100;
        }
        double total = ticketPrice + vat - discount;
        req.setAttribute("card", card);
        req.setAttribute("discountPercent", (int)discountPercent);
        req.setAttribute("selectedSeatSummary", seatIds != null && seatIds.length == 1 ? ("1 seat selected: " + seatSummary) : (seatIds != null ? (seatIds.length + " seats selected: " + seatSummary) : "0 seat selected"));
        req.setAttribute("ticketPrice", (int)ticketPrice);
        req.setAttribute("vatAmount", (int)vat);
        req.setAttribute("discountAmount", (int)discount);
        req.setAttribute("totalAmount", (int)total);
        
        // Forward movie and showtime information
        req.setAttribute("movieTitle", req.getParameter("title"));
        req.setAttribute("movieGenre", req.getParameter("genre"));
        req.setAttribute("movieDirector", req.getParameter("director"));
        req.setAttribute("movieDuration", req.getParameter("duration"));
        req.setAttribute("showDate", req.getParameter("showDate"));
        req.setAttribute("startHour", req.getParameter("startHour"));
        req.setAttribute("endHour", req.getParameter("endHour"));
        req.setAttribute("theaterName", req.getParameter("theaterName"));
        
        req.getRequestDispatcher("/views/customer/ConfirmationScr.jsp").forward(req, resp);
    }
}


