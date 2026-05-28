package com.oe.servlet.customer;

import com.oe.dao.UserDAO;
import com.oe.entity.User;
import com.oe.util.EmailUtil;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Servlet: ForgotPasswordServlet
 * URL: /customer/account/forgot-password
 */
@WebServlet("/customer/account/forgot-password")
public class ForgotPasswordServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/views/customer/forgot-password.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String email    = req.getParameter("email");

        if (username == null || username.trim().isEmpty() ||
            email    == null || email.trim().isEmpty()) {
            req.setAttribute("error", "Vui lòng nhập đầy đủ Username và Email.");
            req.getRequestDispatcher("/views/customer/forgot-password.jsp").forward(req, resp);
            return;
        }

        User user = userDAO.findByUsernameAndEmail(username.trim(), email.trim());
        if (user == null) {
            req.setAttribute("error", "Thông tin không chính xác. Vui lòng kiểm tra lại.");
            req.getRequestDispatcher("/views/customer/forgot-password.jsp").forward(req, resp);
            return;
        }

        // Gửi email thông báo (mật khẩu đang lưu dạng MD5 nên không hiển thị plain text)
        EmailUtil.sendForgotPasswordEmail(user.getEmail(), user.getFullname(),
                                         "[Mật khẩu đã được mã hóa - vui lòng liên hệ admin để đặt lại]");

        req.setAttribute("success", "Đã gửi thông tin về email " + email + ". Vui lòng kiểm tra hộp thư.");
        req.getRequestDispatcher("/views/customer/forgot-password.jsp").forward(req, resp);
    }
}
