package com.cinema.Controller;

import com.cinema.DAO.TicketDAO;
import com.cinema.DAO.ShowtimeSeatDAO;
import com.cinema.DAO.InvoiceDAO;
import com.cinema.Model.Ticket;
import com.cinema.Model.Seat;
import com.cinema.Model.Showtime;
import com.cinema.Model.Invoice;
import com.cinema.Model.Payment;
import com.cinema.Model.Booking;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "TicketCtl", urlPatterns = {"/ticket"})
public class TicketCtl extends HttpServlet {
    private TicketDAO ticketDAO = new TicketDAO();
    private ShowtimeSeatDAO seatDAO = new ShowtimeSeatDAO();
    private InvoiceDAO invoiceDAO = new InvoiceDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Get data from PaymentCtl
        Payment payment = (Payment) req.getAttribute("payment");
        Booking booking = (Booking) req.getAttribute("booking");
        
        String[] seatIds = req.getParameterValues("seatId");
        int showtimeId = Integer.parseInt(req.getParameter("showtimeId"));
        double totalAmount = Double.parseDouble(req.getParameter("amount"));
        
        // Calculate price per seat
        double pricePerSeat = seatIds != null && seatIds.length > 0 ? totalAmount / seatIds.length : totalAmount;
        
        List<Ticket> tickets = new ArrayList<>();
        List<String> seatLabels = new ArrayList<>();
        StringBuilder seatSummary = new StringBuilder();
        
        // Build ticket list
        if (seatIds != null && seatIds.length > 0) {
            for (int i = 0; i < seatIds.length; i++) {
                String sid = seatIds[i];
                Seat s = new Seat();
                s.setId(Integer.parseInt(sid));
                Showtime st = new Showtime();
                st.setId(showtimeId);
                Ticket t = new Ticket();
                t.setSeat(s);
                t.setSt(st);
                t.setPrice(pricePerSeat);
                tickets.add(t);
                
                // Build seat summary and labels
                String label = req.getParameter("seatLabel_" + sid);
                seatLabels.add(label);
                if (i > 0) seatSummary.append(", ");
                seatSummary.append(label);
            }
        }
        
        // Create all tickets at once using createTickets
        boolean success = ticketDAO.createTickets(tickets);
        
        if (!success) {
            req.setAttribute("error", "Failed to create tickets");
            req.getRequestDispatcher("/views/customer/PaymentScr.jsp").forward(req, resp);
            return;
        }
        
        // Update seat status to sold and generate ticket IDs
        LocalDate now = LocalDate.now();
        String dateStr = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        List<String> ticketIdList = new ArrayList<>();
        
        for (int i = 0; i < tickets.size(); i++) {
            Ticket t = tickets.get(i);
            // Update seat status to sold
            seatDAO.updateStatusToSold(showtimeId, t.getSeat().getId());
            // Generate ticket ID for each ticket
            String ticketIdStr = String.format("%s-%06d", dateStr, t.getId());
            ticketIdList.add(ticketIdStr);
        }
        
        // Create invoice
        Invoice invoice = new Invoice();
        invoice.setPaymentDetails(payment.getPaymentMethod() + " - " + payment.getTransaction());
        invoice.setIssueDate(LocalDate.now());
        invoice.setTotalAmount(totalAmount);
        int invoiceId = invoiceDAO.createInvoice(invoice);
        invoice.setId(invoiceId);
        
        // Forward data to ETicketScr
        req.setAttribute("ticketIdList", ticketIdList);
        req.setAttribute("seatLabels", seatLabels);
        req.setAttribute("movieTitle", req.getParameter("title"));
        req.setAttribute("movieGenre", req.getParameter("genre"));
        req.setAttribute("movieDirector", req.getParameter("director"));
        req.setAttribute("movieDuration", req.getParameter("duration"));
        req.setAttribute("showDate", req.getParameter("showDate"));
        req.setAttribute("startHour", req.getParameter("startHour"));
        req.setAttribute("endHour", req.getParameter("endHour"));
        req.setAttribute("theaterName", req.getParameter("theaterName"));
        req.setAttribute("selectedSeatSummary", seatIds != null && seatIds.length == 1 ? ("1 seat selected: " + seatSummary) : (seatIds != null ? (seatIds.length + " seats selected: " + seatSummary) : "0 seat selected"));
        req.setAttribute("totalAmount", (int)totalAmount);
        req.setAttribute("pricePerSeat", (int)pricePerSeat);
        req.setAttribute("tickets", tickets);
        req.setAttribute("invoice", invoice);
        
        req.getRequestDispatcher("/views/customer/ETicketScr.jsp").forward(req, resp);
    }
}


