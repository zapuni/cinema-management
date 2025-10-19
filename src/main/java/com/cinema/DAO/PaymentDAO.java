package com.cinema.DAO;

import com.cinema.Model.Payment;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class PaymentDAO extends DAO {
    public PaymentDAO() { super(); }

    public boolean validatePayment(Payment paymentDetails) {
        // Simplified: assume payment always valid if amount > 0
        return paymentDetails != null && paymentDetails.getAmount() > 0;
    }

    public int createPayment(Payment p) {
        String sql = "INSERT INTO tblPayment(amount, paymentMethod, transaction, paymentDate, status) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
            ps.setDouble(1, p.getAmount());
            ps.setString(2, p.getPaymentMethod());
            ps.setString(3, p.getTransaction());
            ps.setTimestamp(4, Timestamp.valueOf(p.getPaymentDate()));
            ps.setString(5, p.getStatus());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }
}


