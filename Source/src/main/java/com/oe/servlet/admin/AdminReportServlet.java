package com.oe.servlet.admin;

import com.oe.dao.FavoriteDAO;
import com.oe.dao.ShareDAO;
import com.oe.dao.VideoDAO;
import com.oe.entity.Favorite;
import com.oe.entity.Share;
import com.oe.entity.Video;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Servlet: AdminReportServlet
 * URL: /admin/reports
 * 3 tab báo cáo:
 *  - Tab 1: Thống kê số người yêu thích từng video
 *  - Tab 2: Lọc người yêu thích theo video
 *  - Tab 3: Lọc người gửi & nhận theo video đã share
 */
@WebServlet("/admin/reports")
public class AdminReportServlet extends HttpServlet {

    private final FavoriteDAO favoriteDAO = new FavoriteDAO();
    private final ShareDAO    shareDAO    = new ShareDAO();
    private final VideoDAO    videoDAO    = new VideoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String tab = req.getParameter("tab");
        if (tab == null) tab = "favorites";

        switch (tab) {
            case "favoriteUsers" -> loadFavoriteUsers(req);
            case "sharedFriends" -> loadSharedFriends(req);
            default             -> loadFavoriteStats(req);  // tab "favorites"
        }

        req.setAttribute("activeTab", tab);

        // Luôn load danh sách video cho select box ở tab 2 và 3
        req.setAttribute("favoritedVideos", shareDAO.getFavoritedVideos());
        req.setAttribute("sharedVideos",    shareDAO.getSharedVideos());

        req.getRequestDispatcher("/views/admin/reports.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        // Xử lý khi chọn video từ select box (dùng redirect để giữ tab)
        String tab     = req.getParameter("tab");
        String videoId = req.getParameter("videoId");
        resp.sendRedirect(req.getContextPath()
            + "/admin/reports?tab=" + tab + "&videoId=" + videoId);
    }

    // ---- Tab 1: Thống kê tổng hợp ----
    private void loadFavoriteStats(HttpServletRequest req) {
        List<Object[]> stats = favoriteDAO.getFavoriteStats();
        req.setAttribute("favoriteStats", stats);
    }

    // ---- Tab 2: Lọc user yêu thích theo video ----
    private void loadFavoriteUsers(HttpServletRequest req) {
        String videoId = req.getParameter("videoId");
        if (videoId != null && !videoId.isEmpty()) {
            List<Favorite> list = favoriteDAO.getByVideo(videoId);
            req.setAttribute("favoriteUsers", list);
            req.setAttribute("selectedVideoId", videoId);

            Video v = videoDAO.findById(videoId);
            req.setAttribute("selectedVideo", v);
        }
    }

    // ---- Tab 3: Lọc người gửi & nhận theo video ----
    private void loadSharedFriends(HttpServletRequest req) {
        String videoId = req.getParameter("videoId");
        if (videoId != null && !videoId.isEmpty()) {
            List<Share> list = shareDAO.getByVideo(videoId);
            req.setAttribute("sharedFriends", list);
            req.setAttribute("selectedVideoId", videoId);

            Video v = videoDAO.findById(videoId);
            req.setAttribute("selectedVideo", v);
        }
    }
}
