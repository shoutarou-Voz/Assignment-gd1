package com.oe.servlet.customer;

import com.oe.dao.UserDAO;
import com.oe.entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Servlet: ChangePasswordServlet
 * URL: /customer/account/change-password  (cần Login)
 */
@WebServlet("/customer/account/change-password")
public class ChangePasswordServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/views/customer/change-password.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User   loginUser    = (User) req.getSession().getAttribute("loginUser");
        String currentPwd   = req.getParameter("currentPassword");
        String newPwd       = req.getParameter("newPassword");
        String confirmPwd   = req.getParameter("confirmPassword");

        // Validate
        if (currentPwd == null || currentPwd.isEmpty() ||
            newPwd     == null || newPwd.isEmpty()     ||
            confirmPwd == null || confirmPwd.isEmpty()) {
            req.setAttribute("error", "Vui lòng điền đầy đủ thông tin.");
            req.getRequestDispatcher("/views/customer/change-password.jsp").forward(req, resp);
            return;
        }

        if (!newPwd.equals(confirmPwd)) {
            req.setAttribute("error", "Mật khẩu mới và xác nhận không khớp.");
            req.getRequestDispatcher("/views/customer/change-password.jsp").forward(req, resp);
            return;
        }

        if (newPwd.length() < 6) {
            req.setAttribute("error", "Mật khẩu mới phải có ít nhất 6 ký tự.");
            req.getRequestDispatcher("/views/customer/change-password.jsp").forward(req, resp);
            return;
        }

        // Kiểm tra mật khẩu hiện tại
        User check = userDAO.login(loginUser.getUsername(), currentPwd);
        if (check == null) {
            req.setAttribute("error", "Mật khẩu hiện tại không đúng.");
            req.getRequestDispatcher("/views/customer/change-password.jsp").forward(req, resp);
            return;
        }

        // Cập nhật mật khẩu
        boolean ok = userDAO.changePassword(loginUser.getId(), newPwd);
        if (ok) {
            req.setAttribute("success", "Đổi mật khẩu thành công!");
        } else {
            req.setAttribute("error", "Đổi mật khẩu thất bại. Vui lòng thử lại.");
        }
        req.getRequestDispatcher("/views/customer/change-password.jsp").forward(req, resp);
    }
}
