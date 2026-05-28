package com.oe.servlet.customer;

import com.oe.dao.VideoDAO;
import com.oe.entity.Video;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Servlet: HomeServlet
 * URL: /customer/home  (hoặc trang gốc /)
 * Hiển thị 6 tiểu phẩm mỗi trang, sắp xếp giảm dần theo Views.
 * Có phân trang: |< << >> >|
 */
@WebServlet(urlPatterns = {"/customer/home", ""})
public class HomeServlet extends HttpServlet {

    private static final int PAGE_SIZE = 6; // 6 video mỗi trang
    private final VideoDAO videoDAO = new VideoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Lấy số trang hiện tại (mặc định trang 1)
        int page = 1;
        String pageParam = req.getParameter("page");
        if (pageParam != null && !pageParam.isEmpty()) {
            try { page = Integer.parseInt(pageParam); } catch (NumberFormatException ignored) {}
        }

        // Lấy tổng số video và tính tổng trang
        int totalVideos = videoDAO.countActive();
        int totalPages  = (int) Math.ceil((double) totalVideos / PAGE_SIZE);
        if (page < 1)           page = 1;
        if (page > totalPages && totalPages > 0) page = totalPages;

        // Lấy danh sách 6 video của trang hiện tại
        List<Video> videos = videoDAO.getActiveVideos(page, PAGE_SIZE);

        // Đẩy dữ liệu sang JSP
        req.setAttribute("videos",      videos);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPages",  totalPages);
        req.setAttribute("totalVideos", totalVideos);

        req.getRequestDispatcher("/views/customer/home.jsp")
           .forward(req, resp);
    }
}
