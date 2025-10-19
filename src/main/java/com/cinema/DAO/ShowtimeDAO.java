package com.cinema.DAO;

import com.cinema.Model.Showtime;
import com.cinema.Model.Movie;
import com.cinema.Model.Theater;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ShowtimeDAO extends DAO {
    public ShowtimeDAO() { super(); }

    public List<Showtime> getShowtimesForMovie(int movieId) {
        List<Showtime> list = new ArrayList<>();
        String sql = "SELECT st.id, st.showDate, st.startTime, st.endTime, th.id as thId, th.name as thName, th.roomType as roomType, " +
                "(SELECT COUNT(*) FROM tblShowtimeSeatPrice ssp WHERE ssp.tblShowtimeid = st.id AND ssp.status = 'available') AS availableSeats " +
                "FROM tblShowtime st JOIN tblTheater th ON st.tblTheaterid = th.id WHERE st.tblMovieid = ? ORDER BY st.showDate, st.startTime";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, movieId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Showtime s = new Showtime();
                    s.setId(rs.getInt("id"));
//                    Timestamp stt = rs.getTimestamp("startTime"); // Lỗi múi giờ
//                    Timestamp edt = rs.getTimestamp("endTime");
//                    if (stt != null) s.setStartTime(stt.toLocalDateTime());
//                    if (edt != null) s.setEndTime(edt.toLocalDateTime());
                    s.setStartTime(rs.getObject("startTime", LocalDateTime.class));
                    s.setEndTime(rs.getObject("endTime", LocalDateTime.class));
                    Theater t = new Theater();
                    t.setId(rs.getInt("thId"));
                    t.setName(rs.getString("thName"));
                    t.setStatus(rs.getString("roomType"));
                    s.setTheater(t);
                    Movie mv = new Movie();
                    mv.setId(movieId);
                    s.setMovie(mv);
                    s.setAvailableSeats(rs.getInt("availableSeats"));
                    list.add(s);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}


