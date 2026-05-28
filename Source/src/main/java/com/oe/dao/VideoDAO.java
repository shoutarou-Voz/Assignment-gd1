package com.oe.dao;

import com.oe.entity.Video;
import com.oe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * DAO: VideoDAO — SQL Server
 */
public class VideoDAO {

    /** Trang chủ: lấy video active, giảm dần Views, phân trang */
    public List<Video> getActiveVideos(int page, int pageSize) {
        List<Video> list = new ArrayList<>();
        String sql = "SELECT * FROM Video WHERE Active = 1 ORDER BY Views DESC "
                   + "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, (page - 1) * pageSize);
            ps.setInt(2, pageSize);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public int countActive() {
        String sql = "SELECT COUNT(*) FROM Video WHERE Active = 1";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    public List<Video> getAll(int page, int pageSize) {
        List<Video> list = new ArrayList<>();
        String sql = "SELECT * FROM Video ORDER BY Title "
                   + "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, (page - 1) * pageSize);
            ps.setInt(2, pageSize);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public int countAll() {
        String sql = "SELECT COUNT(*) FROM Video";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    public Video findById(String id) {
        String sql = "SELECT * FROM Video WHERE Id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public List<Video> getByIds(List<String> ids) {
        List<Video> list = new ArrayList<>();
        if (ids == null || ids.isEmpty()) return list;
        StringBuilder ph = new StringBuilder();
        for (int i = 0; i < ids.size(); i++) {
            if (i > 0) ph.append(",");
            ph.append("?");
        }
        String sql = "SELECT * FROM Video WHERE Id IN (" + ph + ")";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < ids.size(); i++) ps.setString(i + 1, ids.get(i));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(Video video) {
        String sql = "INSERT INTO Video (Id, YoutubeId, Title, Poster, Views, Description, Active) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString (1, UUID.randomUUID().toString());
            ps.setString (2, video.getYoutubeId());
            ps.setString (3, video.getTitle());
            String poster = video.getPoster();
            if (poster == null || poster.trim().isEmpty())
                poster = "https://img.youtube.com/vi/" + video.getYoutubeId() + "/hqdefault.jpg";
            ps.setString (4, poster);
            ps.setInt    (5, video.getViews());
            ps.setString (6, video.getDescription());
            ps.setBoolean(7, video.isActive());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean update(Video video) {
        String sql = "UPDATE Video SET YoutubeId=?, Title=?, Poster=?, Views=?, Description=?, Active=? "
                   + "WHERE Id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString (1, video.getYoutubeId());
            ps.setString (2, video.getTitle());
            ps.setString (3, video.getPoster());
            ps.setInt    (4, video.getViews());
            ps.setString (5, video.getDescription());
            ps.setBoolean(6, video.isActive());
            ps.setString (7, video.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean delete(String id) {
        String sql = "DELETE FROM Video WHERE Id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean incrementView(String videoId) {
        String sql = "UPDATE Video SET Views = Views + 1 WHERE Id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, videoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    private Video mapRow(ResultSet rs) throws SQLException {
        return new Video(
            rs.getString ("Id"),
            rs.getString ("YoutubeId"),
            rs.getString ("Title"),
            rs.getString ("Poster"),
            rs.getInt    ("Views"),
            rs.getString ("Description"),
            rs.getBoolean("Active")
        );
    }
}
