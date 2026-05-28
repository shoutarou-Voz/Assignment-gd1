package com.oe.servlet.admin;

import com.oe.dao.VideoDAO;
import com.oe.entity.Video;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Servlet: Admin VideoServlet
 * URL: /admin/videos
 * Quản lý tiểu phẩm: Xem, Thêm, Sửa, Xóa (CRUD)
 *
 * Luồng hoạt động:
 * - GET  ?action=list          → Danh sách video (Video List tab)
 * - GET  ?action=edit&id=xxx   → Load video lên form (Video Edition tab)
 * - POST action=create         → Thêm mới video
 * - POST action=update         → Cập nhật video
 * - POST action=delete&id=xxx  → Xóa video
 */
@WebServlet("/admin/videos")
public class AdminVideoServlet extends HttpServlet {

    private static final int PAGE_SIZE = 10;
    private final VideoDAO videoDAO = new VideoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        int page = getPage(req);

        // Load danh sách video cho Video List tab
        List<Video> videos    = videoDAO.getAll(page, PAGE_SIZE);
        int totalVideos        = videoDAO.countAll();
        int totalPages         = (int) Math.ceil((double) totalVideos / PAGE_SIZE);

        req.setAttribute("videos",      videos);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPages",  totalPages);
        req.setAttribute("totalVideos", totalVideos);

        if ("edit".equals(action)) {
            // Load video được chọn lên form
            String id    = req.getParameter("id");
            Video  video = videoDAO.findById(id);
            req.setAttribute("editVideo", video);
            req.setAttribute("activeTab", "edition");
        } else {
            req.setAttribute("activeTab", "list");
        }

        req.getRequestDispatcher("/views/admin/videos.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        switch (action != null ? action : "") {
            case "create" -> handleCreate(req, resp);
            case "update" -> handleUpdate(req, resp);
            case "delete" -> handleDelete(req, resp);
            default       -> resp.sendRedirect(req.getContextPath() + "/admin/videos");
        }
    }

    // ---- Xử lý Thêm mới ----
    private void handleCreate(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        Video video = buildVideoFromForm(req);
        String error = validate(video);
        if (error != null) {
            req.setAttribute("error", error);
            req.setAttribute("activeTab", "edition");
            doGet(req, resp); return;
        }
        videoDAO.insert(video);
        resp.sendRedirect(req.getContextPath() + "/admin/videos?success=created");
    }

    // ---- Xử lý Cập nhật ----
    private void handleUpdate(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        Video video = buildVideoFromForm(req);
        video.setId(req.getParameter("id"));
        String error = validate(video);
        if (error != null) {
            req.setAttribute("error", error);
            req.setAttribute("editVideo", video);
            req.setAttribute("activeTab", "edition");
            doGet(req, resp); return;
        }
        videoDAO.update(video);
        resp.sendRedirect(req.getContextPath() + "/admin/videos?action=edit&id=" + video.getId() + "&success=updated");
    }

    // ---- Xử lý Xóa ----
    private void handleDelete(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        String id = req.getParameter("id");
        videoDAO.delete(id);
        resp.sendRedirect(req.getContextPath() + "/admin/videos?success=deleted");
    }

    // ---- Helper: Đọc form → Video object ----
    private Video buildVideoFromForm(HttpServletRequest req) {
        Video v = new Video();
        v.setYoutubeId  (req.getParameter("youtubeId"));
        v.setTitle      (req.getParameter("title"));
        v.setDescription(req.getParameter("description"));
        v.setActive     ("active".equals(req.getParameter("status")));

        // Poster tự động từ YoutubeId nếu bỏ trống
        String poster = req.getParameter("poster");
        if (poster == null || poster.trim().isEmpty()) {
            poster = "https://img.youtube.com/vi/" + v.getYoutubeId() + "/hqdefault.jpg";
        }
        v.setPoster(poster);

        try {
            v.setViews(Integer.parseInt(req.getParameter("views")));
        } catch (NumberFormatException e) {
            v.setViews(0);
        }
        return v;
    }

    // ---- Helper: Validate ----
    private String validate(Video v) {
        if (v.getYoutubeId() == null || v.getYoutubeId().trim().isEmpty()) return "Youtube ID không được trống.";
        if (v.getTitle()     == null || v.getTitle().trim().isEmpty())     return "Tiêu đề không được trống.";
        return null;
    }

    private int getPage(HttpServletRequest req) {
        try { return Integer.parseInt(req.getParameter("page")); }
        catch (Exception e) { return 1; }
    }
}
