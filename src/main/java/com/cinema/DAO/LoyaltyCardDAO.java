package com.cinema.DAO;

import com.cinema.Model.LoyaltyCard;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoyaltyCardDAO extends DAO {
    public LoyaltyCardDAO() { super(); }

    public LoyaltyCard validateDiscount(String cardCode) {
        String sql = "SELECT * FROM tblLoyaltyCard WHERE code = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cardCode);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    LoyaltyCard c = new LoyaltyCard();
                    c.setId(rs.getInt("id"));
                    c.setCode(rs.getString("code"));
                    c.setPoints(rs.getInt("points"));
                    c.setTier(rs.getString("tier"));
                    return c;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public double computeDiscountPercentBySpent(double totalSpent) {
        if (totalSpent > 5000000) return 0.20;
        if (totalSpent >= 3000000) return 0.15;
        if (totalSpent >= 1000000) return 0.10;
        if (totalSpent >= 0) return 0.05;
        return 0.0;
    }
}


