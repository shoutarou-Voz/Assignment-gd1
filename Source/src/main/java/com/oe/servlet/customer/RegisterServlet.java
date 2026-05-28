package com.oe.servlet.customer;

import com.oe.dao.UserDAO;
import com.oe.entity.User;
import com.oe.util.EmailUtil;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Servlet: RegisterServlet
 * URL: /customer/account/register
 */
@WebServlet("/customer/account/register")
public class RegisterServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/views/customer/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String fullname = req.getParameter("fullname");
        String email    = req.getParameter("email");

        // Validate
        StringBuilder error = new StringBuilder();
        if (username == null || username.trim().isEmpty()) error.append("Username không được trống. ");
        if (password == null || password.length() < 6)    error.append("Password tối thiểu 6 ký tự. ");
        if (fullname == null || fullname.trim().isEmpty()) error.append("Fullname không được trống. ");
        if (email    == null || !email.contains("@"))      error.append("Email không hợp lệ. ");

        if (error.length() > 0) {
            req.setAttribute("error", error.toString());
            req.getRequestDispatcher("/views/customer/register.jsp").forward(req, resp);
            return;
        }

        if (userDAO.isUsernameExist(username.trim())) {
            req.setAttribute("error", "Username đã tồn tại.");
            req.getRequestDispatcher("/views/customer/register.jsp").forward(req, resp);
            return;
        }
        if (userDAO.isEmailExist(email.trim())) {
            req.setAttribute("error", "Email đã được sử dụng.");
            req.getRequestDispatcher("/views/customer/register.jsp").forward(req, resp);
            return;
        }

        User newUser = new User();
        newUser.setUsername(username.trim());
        newUser.setPassword(password.trim());
        newUser.setFullname(fullname.trim());
        newUser.setEmail   (email.trim());
        newUser.setAdmin   (false);
        newUser.setActive  (true);

        if (userDAO.insert(newUser)) {
            // Gửi email chào mừng
            EmailUtil.sendWelcomeEmail(email.trim(), fullname.trim());
            req.setAttribute("success", "Đăng ký thành công! Vui lòng đăng nhập.");
            resp.sendRedirect(req.getContextPath() + "/customer/account/login?registered=true");
        } else {
            req.setAttribute("error", "Đăng ký thất bại. Vui lòng thử lại.");
            req.getRequestDispatcher("/views/customer/register.jsp").forward(req, resp);
        }
    }
}
