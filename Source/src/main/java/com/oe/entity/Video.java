package com.oe.entity;

import java.io.Serializable;

/**
 * Entity: Video (Tiểu phẩm hài)
 * Ánh xạ với bảng Video trong CSDL
 */
public class Video implements Serializable {

    private String  id;          // UUID
    private String  youtubeId;   // ID video trên YouTube (vd: Ytet_bPiRCU)
    private String  title;       // Tên tiểu phẩm
    private String  poster;      // URL ảnh đại diện
    private int     views;       // Số lượt xem
    private String  description; // Mô tả tiểu phẩm
    private boolean active;      // Trạng thái hiển thị

    public Video() {}

    public Video(String id, String youtubeId, String title,
                 String poster, int views, String description, boolean active) {
        this.id          = id;
        this.youtubeId   = youtubeId;
        this.title       = title;
        this.poster      = poster;
        this.views       = views;
        this.description = description;
        this.active      = active;
    }

    /**
     * Trả về URL nhúng YouTube để dùng trong iframe
     * Ví dụ: https://www.youtube.com/embed/Ytet_bPiRCU
     */
    public String getEmbedUrl() {
        return "https://www.youtube.com/embed/" + youtubeId;
    }

    /**
     * Trả về URL xem trực tiếp YouTube
     */
    public String getYoutubeUrl() {
        return "https://www.youtube.com/watch?v=" + youtubeId;
    }

    // ---- Getters & Setters ----

    public String getId()                       { return id; }
    public void   setId(String id)              { this.id = id; }

    public String getYoutubeId()                { return youtubeId; }
    public void   setYoutubeId(String y)        { this.youtubeId = y; }

    public String getTitle()                    { return title; }
    public void   setTitle(String t)            { this.title = t; }

    public String getPoster()                   { return poster; }
    public void   setPoster(String p)           { this.poster = p; }

    public int    getViews()                    { return views; }
    public void   setViews(int v)               { this.views = v; }

    public String getDescription()              { return description; }
    public void   setDescription(String d)      { this.description = d; }

    public boolean isActive()                   { return active; }
    public void    setActive(boolean a)         { this.active = a; }

    @Override
    public String toString() {
        return "Video{id='" + id + "', title='" + title + "', views=" + views + "}";
    }
}
