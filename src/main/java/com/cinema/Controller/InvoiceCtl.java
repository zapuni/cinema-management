package com.cinema.Controller;

import com.cinema.DAO.InvoiceDAO;
import com.cinema.Model.Invoice;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet(name = "InvoiceCtl", urlPatterns = {"/invoice"})
public class InvoiceCtl extends HttpServlet {
    private InvoiceDAO dao = new InvoiceDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        double total = Double.parseDouble(req.getParameter("totalAmount"));
        Invoice inv = new Invoice();
        inv.setIssueDate(LocalDate.now());
        inv.setPaymentDetails("Paid");
        inv.setTotalAmount(total);
        int id = dao.createInvoice(inv);
        inv.setId(id);
        req.setAttribute("invoice", inv);
        req.getRequestDispatcher("/views/customer/ETicketScr.jsp").forward(req, resp);
    }
}


