package com.oe.dao;

import com.oe.entity.Favorite;
import com.oe.entity.User;
import com.oe.entity.Video;
import com.oe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: FavoriteDAO — SQL Server
 * Bảng Users thay vì User
 */
public class FavoriteDAO {

    public List<Favorite> getByUser(String userId) {
        List<Favorite> list = new ArrayList<>();
        String sql = "SELECT f.*, v.YoutubeId, v.Title, v.Poster, v.Views, v.Description, v.Active "
                   + "FROM Favorite f JOIN Video v ON f.VideoId = v.Id "
                   + "WHERE f.UserId = ? ORDER BY f.LikeDate DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Favorite fav = new Favorite();
                fav.setId      (rs.getLong     ("Id"));
                fav.setUserId  (rs.getString   ("UserId"));
                fav.setVideoId (rs.getString   ("VideoId"));
                fav.setLikeDate(rs.getTimestamp("LikeDate"));
                Video v = new Video();
                v.setId         (rs.getString ("VideoId"));
                v.setYoutubeId  (rs.getString ("YoutubeId"));
                v.setTitle      (rs.getString ("Title"));
                v.setPoster     (rs.getString ("Poster"));
                v.setViews      (rs.getInt    ("Views"));
                v.setDescription(rs.getString ("Description"));
                v.setActive     (rs.getBoolean("Active"));
                fav.setVideo(v);
                list.add(fav);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean isLiked(String userId, String videoId) {
        String sql = "SELECT COUNT(*) FROM Favorite WHERE UserId = ? AND VideoId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ps.setString(2, videoId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean like(String userId, String videoId) {
        if (isLiked(userId, videoId)) return false;
        String sql = "INSERT INTO Favorite (UserId, VideoId, LikeDate) VALUES (?, ?, GETDATE())";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ps.setString(2, videoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean unlike(String userId, String videoId) {
        String sql = "DELETE FROM Favorite WHERE UserId = ? AND VideoId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ps.setString(2, videoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    /** Thống kê số lượt yêu thích theo từng video */
    public List<Object[]> getFavoriteStats() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT v.Id, v.Title, COUNT(f.Id) AS FavCount, "
                   + "MAX(f.LikeDate) AS LatestDate, MIN(f.LikeDate) AS OldestDate "
                   + "FROM Video v LEFT JOIN Favorite f ON v.Id = f.VideoId "
                   + "GROUP BY v.Id, v.Title ORDER BY FavCount DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Object[]{
                    rs.getString   ("Title"),
                    rs.getInt      ("FavCount"),
                    rs.getTimestamp("LatestDate"),
                    rs.getTimestamp("OldestDate")
                });
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    /** Lọc danh sách user yêu thích theo video — JOIN với bảng Users */
    public List<Favorite> getByVideo(String videoId) {
        List<Favorite> list = new ArrayList<>();
        String sql = "SELECT f.*, u.Username, u.Fullname, u.Email "
                   + "FROM Favorite f JOIN Users u ON f.UserId = u.Id "
                   + "WHERE f.VideoId = ? ORDER BY f.LikeDate DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, videoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Favorite fav = new Favorite();
                fav.setId      (rs.getLong     ("Id"));
                fav.setUserId  (rs.getString   ("UserId"));
                fav.setVideoId (rs.getString   ("VideoId"));
                fav.setLikeDate(rs.getTimestamp("LikeDate"));
                User u = new User();
                u.setId      (rs.getString("UserId"));
                u.setUsername(rs.getString("Username"));
                u.setFullname(rs.getString("Fullname"));
                u.setEmail   (rs.getString("Email"));
                fav.setUser(u);
                list.add(fav);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
