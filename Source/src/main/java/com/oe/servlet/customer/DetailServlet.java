package com.oe.servlet.customer;

import com.oe.dao.VideoDAO;
import com.oe.entity.Video;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

/**
 * Servlet: DetailServlet
 * URL: /customer/detail?id=videoId
 * - Hiển thị video YouTube + title + description
 * - Ghi nhận lịch sử xem vào Cookie
 * - Tăng lượt xem (Views) trong DB
 * - Hiển thị danh sách video đã xem (lấy từ Cookie)
 */
@WebServlet("/customer/detail")
public class DetailServlet extends HttpServlet {

    private static final String HISTORY_COOKIE = "watchHistory"; // tên cookie lưu lịch sử
    private static final int    MAX_HISTORY    = 5;              // số video lịch sử tối đa
    private final VideoDAO videoDAO = new VideoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String videoId = req.getParameter("id");
        if (videoId == null || videoId.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/customer/home");
            return;
        }

        // 1. Lấy thông tin video từ DB
        Video video = videoDAO.findById(videoId);
        if (video == null) {
            resp.sendRedirect(req.getContextPath() + "/customer/home");
            return;
        }

        // 2. Tăng lượt xem trong DB
        videoDAO.incrementView(videoId);

        // 3. Đọc lịch sử xem từ Cookie
        List<String> historyIds = getHistoryFromCookie(req);

        // 4. Thêm video hiện tại vào lịch sử (nếu chưa có)
        historyIds.remove(videoId);          // xóa nếu đã có (tránh trùng)
        historyIds.add(0, videoId);          // thêm vào đầu danh sách
        if (historyIds.size() > MAX_HISTORY) {
            historyIds = historyIds.subList(0, MAX_HISTORY);
        }

        // 5. Ghi lịch sử mới vào Cookie
        saveHistoryToCookie(resp, historyIds);

        // 6. Lấy thông tin các video lịch sử để hiển thị (không bao gồm video đang xem)
        List<String> historyWithoutCurrent = new ArrayList<>(historyIds);
        historyWithoutCurrent.remove(videoId);
        List<Video> watchedVideos = videoDAO.getByIds(historyWithoutCurrent);

        // 7. Đẩy dữ liệu sang JSP
        req.setAttribute("video",         video);
        req.setAttribute("watchedVideos", watchedVideos);

        req.getRequestDispatcher("/views/customer/detail.jsp")
           .forward(req, resp);
    }

    // ---- Helpers ----

    /** Đọc danh sách id video từ cookie "watchHistory" */
    private List<String> getHistoryFromCookie(HttpServletRequest req) {
        List<String> ids = new ArrayList<>();
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if (HISTORY_COOKIE.equals(c.getName()) && !c.getValue().isEmpty()) {
                    String[] parts = c.getValue().split(",");
                    for (String p : parts) {
                        if (!p.trim().isEmpty()) ids.add(p.trim());
                    }
                    break;
                }
            }
        }
        return ids;
    }

    /** Lưu danh sách id video vào cookie "watchHistory" */
    private void saveHistoryToCookie(HttpServletResponse resp, List<String> ids) {
        String value = String.join(",", ids);
        Cookie cookie = new Cookie(HISTORY_COOKIE, value);
        cookie.setMaxAge(60 * 60 * 24 * 30); // sống 30 ngày
        cookie.setPath("/");
        resp.addCookie(cookie);
    }
}
