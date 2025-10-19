package com.cinema.Controller;

import com.cinema.DAO.PaymentDAO;
import com.cinema.DAO.BookingDAO;
import com.cinema.Model.Payment;
import com.cinema.Model.Booking;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;

@WebServlet(name = "PaymentCtl", urlPatterns = {"/payment"})
public class PaymentCtl extends HttpServlet {
    private PaymentDAO paymentDAO = new PaymentDAO();
    private BookingDAO bookingDAO = new BookingDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if ("showPayment".equals(action)) {
            // Forward movie and showtime information to PaymentScr
            req.setAttribute("movieTitle", req.getParameter("title"));
            req.setAttribute("movieGenre", req.getParameter("genre"));
            req.setAttribute("movieDirector", req.getParameter("director"));
            req.setAttribute("movieDuration", req.getParameter("duration"));
            req.setAttribute("showDate", req.getParameter("showDate"));
            req.setAttribute("startHour", req.getParameter("startHour"));
            req.setAttribute("endHour", req.getParameter("endHour"));
            req.setAttribute("theaterName", req.getParameter("theaterName"));
            
            // Forward seat and price info
            String[] seatIds = req.getParameterValues("seatId");
            StringBuilder seatSummary = new StringBuilder();
            if (seatIds != null && seatIds.length > 0) {
                for (int i = 0; i < seatIds.length; i++) {
                    String sid = seatIds[i];
                    String label = req.getParameter("seatLabel_" + sid);
                    if (i > 0) seatSummary.append(", ");
                    seatSummary.append(label);
                }
            }
            req.setAttribute("selectedSeatSummary", seatIds != null && seatIds.length == 1 ? ("1 seat selected: " + seatSummary) : (seatIds != null ? (seatIds.length + " seats selected: " + seatSummary) : "0 seat selected"));
            req.setAttribute("totalAmount", req.getParameter("amount"));
            
            req.getRequestDispatcher("/views/customer/PaymentScr.jsp").forward(req, resp);
        } else {
            // Process payment
            double amount = Double.parseDouble(req.getParameter("amount"));
            String method = req.getParameter("paymentMethod");
            double discountAmount = 0;
            try {
                discountAmount = Double.parseDouble(req.getParameter("discountAmount"));
            } catch (Exception ignored) {}

            Payment p = new Payment();
            p.setAmount(amount);
            p.setPaymentMethod(method);
            p.setTransaction("TXN-" + System.currentTimeMillis());
            p.setPaymentDate(LocalDateTime.now());
            p.setStatus("completed");

            // Validate payment (giả lập thanh toán bên thứ 3)
            if (!paymentDAO.validatePayment(p)) {
                req.setAttribute("error", "Invalid payment");
                req.getRequestDispatcher("/views/customer/PaymentScr.jsp").forward(req, resp);
                return;
            }
            
            // Create payment
            int paymentId = paymentDAO.createPayment(p);
            p.setId(paymentId);

            // Create booking
            Booking booking = new Booking();
            booking.setBookingTime(LocalDateTime.now());
            booking.setStatus("confirmed");
            booking.setDiscountApplied(discountAmount);
            booking.setTotalAmount(amount);
            booking.setPay(p);
            int bookingId = bookingDAO.createBooking(booking);
            booking.setId(bookingId);

            // Forward to ticket controller
            req.setAttribute("payment", p);
            req.setAttribute("booking", booking);
            req.getRequestDispatcher("/ticket").forward(req, resp);
        }
    }
}


