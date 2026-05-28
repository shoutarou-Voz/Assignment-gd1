package com.oe.entity;

import java.io.Serializable;
import java.util.Date;

/**
 * Entity: Favorite (Tiểu phẩm yêu thích)
 * Ánh xạ với bảng Favorite trong CSDL
 * Quan hệ: User LIKE Video
 */
public class Favorite implements Serializable {

    private long   id;       // AUTO_INCREMENT
    private String userId;   // FK → User.Id
    private String videoId;  // FK → Video.Id
    private Date   likeDate; // Ngày like

    // Thông tin mở rộng (JOIN để hiển thị)
    private User  user;      // thông tin user (dùng khi JOIN)
    private Video video;     // thông tin video (dùng khi JOIN)

    public Favorite() {}

    public Favorite(long id, String userId, String videoId, Date likeDate) {
        this.id       = id;
        this.userId   = userId;
        this.videoId  = videoId;
        this.likeDate = likeDate;
    }

    // ---- Getters & Setters ----

    public long   getId()                   { return id; }
    public void   setId(long id)            { this.id = id; }

    public String getUserId()               { return userId; }
    public void   setUserId(String u)       { this.userId = u; }

    public String getVideoId()              { return videoId; }
    public void   setVideoId(String v)      { this.videoId = v; }

    public Date   getLikeDate()             { return likeDate; }
    public void   setLikeDate(Date d)       { this.likeDate = d; }

    public User   getUser()                 { return user; }
    public void   setUser(User u)           { this.user = u; }

    public Video  getVideo()                { return video; }
    public void   setVideo(Video v)         { this.video = v; }

    @Override
    public String toString() {
        return "Favorite{id=" + id + ", userId='" + userId + "', videoId='" + videoId + "'}";
    }
}
