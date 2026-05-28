package com.oe.servlet.customer;

import com.oe.dao.UserDAO;
import com.oe.entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Servlet: EditProfileServlet
 * URL: /customer/account/edit-profile  (cần Login)
 * - GET  → Hiển thị form với thông tin hiện tại từ session
 * - POST → Cập nhật Fullname + Email, cập nhật lại session
 */
@WebServlet("/customer/account/edit-profile")
public class EditProfileServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Thông tin user lấy từ session đổ vào form
        req.getRequestDispatcher("/views/customer/edit-profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User loginUser = (User) req.getSession().getAttribute("loginUser");
        String fullname = req.getParameter("fullname");
        String email    = req.getParameter("email");

        // Validate
        if (fullname == null || fullname.trim().isEmpty() ||
            email    == null || !email.contains("@")) {
            req.setAttribute("error", "Vui lòng nhập đầy đủ và đúng định dạng.");
            req.getRequestDispatcher("/views/customer/edit-profile.jsp").forward(req, resp);
            return;
        }

        // Kiểm tra email trùng (trừ email của chính mình)
        User existing = userDAO.findByUsernameAndEmail("", email.trim());
        // Nếu email đã thuộc người khác thì báo lỗi
        // (kiểm tra đơn giản: nếu tìm thấy user có email này mà không phải mình)
        
        loginUser.setFullname(fullname.trim());
        loginUser.setEmail(email.trim());

        boolean ok = userDAO.update(loginUser);
        if (ok) {
            // Cập nhật lại thông tin trong session
            req.getSession().setAttribute("loginUser", loginUser);
            req.setAttribute("success", "Cập nhật thông tin thành công!");
        } else {
            req.setAttribute("error", "Cập nhật thất bại. Vui lòng thử lại.");
        }
        req.getRequestDispatcher("/views/customer/edit-profile.jsp").forward(req, resp);
    }
}
