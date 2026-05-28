package com.oe.entity;

import java.io.Serializable;
import java.util.Date;

/**
 * Entity: Share (Chia sẻ tiểu phẩm)
 * Ánh xạ với bảng Share trong CSDL
 * Quan hệ: User SHARE Video → gửi email cho bạn bè
 */
public class Share implements Serializable {

    private long   id;        // AUTO_INCREMENT
    private String userId;    // FK → User.Id (người gửi)
    private String videoId;   // FK → Video.Id
    private String emails;    // Email nhận, cách nhau bởi dấu phẩy (,) hoặc chấm phẩy (;)
    private Date   shareDate; // Ngày chia sẻ

    // Thông tin mở rộng (JOIN để hiển thị báo cáo)
    private User  user;       // thông tin người gửi
    private Video video;      // thông tin video

    public Share() {}

    public Share(long id, String userId, String videoId, String emails, Date shareDate) {
        this.id        = id;
        this.userId    = userId;
        this.videoId   = videoId;
        this.emails    = emails;
        this.shareDate = shareDate;
    }

    /**
     * Lấy danh sách email dưới dạng mảng String
     * Hỗ trợ cả dấu phẩy và chấm phẩy làm phân cách
     */
    public String[] getEmailArray() {
        if (emails == null || emails.trim().isEmpty()) {
            return new String[0];
        }
        return emails.replace(";", ",").split(",");
    }

    // ---- Getters & Setters ----

    public long   getId()                   { return id; }
    public void   setId(long id)            { this.id = id; }

    public String getUserId()               { return userId; }
    public void   setUserId(String u)       { this.userId = u; }

    public String getVideoId()              { return videoId; }
    public void   setVideoId(String v)      { this.videoId = v; }

    public String getEmails()               { return emails; }
    public void   setEmails(String e)       { this.emails = e; }

    public Date   getShareDate()            { return shareDate; }
    public void   setShareDate(Date d)      { this.shareDate = d; }

    public User   getUser()                 { return user; }
    public void   setUser(User u)           { this.user = u; }

    public Video  getVideo()                { return video; }
    public void   setVideo(Video v)         { this.video = v; }

    @Override
    public String toString() {
        return "Share{id=" + id + ", userId='" + userId + "', videoId='" + videoId
             + "', emails='" + emails + "'}";
    }
}
