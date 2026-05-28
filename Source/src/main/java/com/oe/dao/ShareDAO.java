package com.oe.dao;

import com.oe.entity.Share;
import com.oe.entity.User;
import com.oe.entity.Video;
import com.oe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: ShareDAO — SQL Server
 * Bảng Users thay vì User
 */
public class ShareDAO {

    public boolean insert(String userId, String videoId, String emails) {
        String sql = "INSERT INTO Share (UserId, VideoId, Emails, ShareDate) "
                   + "VALUES (?, ?, ?, GETDATE())";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            ps.setString(2, videoId);
            ps.setString(3, emails);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    /** Lọc người gửi & nhận theo video — JOIN bảng Users */
    public List<Share> getByVideo(String videoId) {
        List<Share> list = new ArrayList<>();
        String sql = "SELECT s.*, u.Username, u.Fullname, u.Email AS SenderEmail "
                   + "FROM Share s JOIN Users u ON s.UserId = u.Id "
                   + "WHERE s.VideoId = ? ORDER BY s.ShareDate DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, videoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Share share = new Share();
                share.setId       (rs.getLong     ("Id"));
                share.setUserId   (rs.getString   ("UserId"));
                share.setVideoId  (rs.getString   ("VideoId"));
                share.setEmails   (rs.getString   ("Emails"));
                share.setShareDate(rs.getTimestamp("ShareDate"));
                User u = new User();
                u.setId      (rs.getString("UserId"));
                u.setUsername(rs.getString("Username"));
                u.setFullname(rs.getString("Fullname"));
                u.setEmail   (rs.getString("SenderEmail"));
                share.setUser(u);
                list.add(share);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    /** Danh sách video đã có share (cho select box báo cáo) */
    public List<Video> getSharedVideos() {
        List<Video> list = new ArrayList<>();
        String sql = "SELECT DISTINCT v.Id, v.Title FROM Video v "
                   + "JOIN Share s ON v.Id = s.VideoId ORDER BY v.Title";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Video v = new Video();
                v.setId   (rs.getString("Id"));
                v.setTitle(rs.getString("Title"));
                list.add(v);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    /** Danh sách video đã có favorite (cho select box báo cáo) */
    public List<Video> getFavoritedVideos() {
        List<Video> list = new ArrayList<>();
        String sql = "SELECT DISTINCT v.Id, v.Title FROM Video v "
                   + "JOIN Favorite f ON v.Id = f.VideoId ORDER BY v.Title";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Video v = new Video();
                v.setId   (rs.getString("Id"));
                v.setTitle(rs.getString("Title"));
                list.add(v);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
