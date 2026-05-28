package com.oe.servlet.customer;

import com.oe.dao.ShareDAO;
import com.oe.dao.VideoDAO;
import com.oe.entity.User;
import com.oe.entity.Video;
import com.oe.util.EmailUtil;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Servlet: ShareServlet
 * URL: /customer/share
 * - GET  → Hiển thị trang nhập email để chia sẻ
 * - POST → Gửi email và lưu record vào DB
 */
@WebServlet("/customer/share")
public class ShareServlet extends HttpServlet {

    private final VideoDAO   videoDAO   = new VideoDAO();
    private final ShareDAO   shareDAO   = new ShareDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String videoId = req.getParameter("videoId");
        Video  video   = videoDAO.findById(videoId);
        if (video == null) {
            resp.sendRedirect(req.getContextPath() + "/customer/home");
            return;
        }
        req.setAttribute("video", video);
        req.getRequestDispatcher("/views/customer/share.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User   user    = (User) req.getSession().getAttribute("loginUser");
        String videoId = req.getParameter("videoId");
        String emails  = req.getParameter("emails"); // "a@gmail.com, b@gmail.com"

        Video video = videoDAO.findById(videoId);
        if (video == null || emails == null || emails.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/customer/home");
            return;
        }

        // Lưu vào DB
        shareDAO.insert(user.getId(), videoId, emails.trim());

        // Gửi email cho từng địa chỉ
        String videoLink = req.getScheme() + "://" + req.getServerName()
                         + ":" + req.getServerPort()
                         + req.getContextPath() + "/customer/detail?id=" + videoId;

        String[] emailArray = emails.replace(";", ",").split(",");
        for (String email : emailArray) {
            email = email.trim();
            if (!email.isEmpty()) {
                EmailUtil.sendShareEmail(email, user.getFullname(), video.getTitle(), videoLink);
            }
        }

        req.setAttribute("success", "Đã gửi video đến " + emailArray.length + " địa chỉ email!");
        req.setAttribute("video", video);
        req.getRequestDispatcher("/views/customer/share.jsp").forward(req, resp);
    }
}
