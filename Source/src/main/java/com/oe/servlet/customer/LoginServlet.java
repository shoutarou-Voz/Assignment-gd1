package com.oe.servlet.customer;

import com.oe.dao.UserDAO;
import com.oe.entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Servlet: LoginServlet
 * URL: /customer/account/login
 * - GET  → Hiển thị form đăng nhập (tự động điền từ cookie nếu Remember Me)
 * - POST → Xử lý đăng nhập, lưu session, xử lý Remember Me
 */
@WebServlet("/customer/account/login")
public class LoginServlet extends HttpServlet {

    private static final String COOKIE_USERNAME = "rememberedUsername";
    private static final String COOKIE_PASSWORD = "rememberedPassword";
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Nếu đã đăng nhập rồi thì về trang chủ
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("loginUser") != null) {
            resp.sendRedirect(req.getContextPath() + "/customer/home");
            return;
        }

        // Đọc tài khoản đã ghi nhớ từ Cookie
        String savedUsername = "";
        String savedPassword = "";
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if (COOKIE_USERNAME.equals(c.getName())) savedUsername = c.getValue();
                if (COOKIE_PASSWORD.equals(c.getName())) savedPassword = c.getValue();
            }
        }
        req.setAttribute("savedUsername", savedUsername);
        req.setAttribute("savedPassword", savedPassword);

        req.getRequestDispatcher("/views/customer/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username   = req.getParameter("username");
        String password   = req.getParameter("password");
        String rememberMe = req.getParameter("rememberMe"); // "on" hoặc null

        // Validate cơ bản
        if (username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            req.setAttribute("error", "Vui lòng nhập đầy đủ Username và Password.");
            req.getRequestDispatcher("/views/customer/login.jsp").forward(req, resp);
            return;
        }

        // Kiểm tra tài khoản trong DB
        User user = userDAO.login(username.trim(), password.trim());
        if (user == null) {
            req.setAttribute("error", "Username hoặc Password không đúng.");
            req.setAttribute("savedUsername", username);
            req.getRequestDispatcher("/views/customer/login.jsp").forward(req, resp);
            return;
        }

        // Đăng nhập thành công → lưu vào session
        HttpSession session = req.getSession(true);
        session.setAttribute("loginUser", user);
        session.setMaxInactiveInterval(60 * 30); // session sống 30 phút

        // Xử lý Remember Me
        if ("on".equals(rememberMe)) {
            // Lưu vào cookie 30 ngày
            addCookie(resp, COOKIE_USERNAME, username, 60 * 60 * 24 * 30);
            addCookie(resp, COOKIE_PASSWORD, password, 60 * 60 * 24 * 30);
        } else {
            // Xóa cookie ghi nhớ
            addCookie(resp, COOKIE_USERNAME, "", 0);
            addCookie(resp, COOKIE_PASSWORD, "", 0);
        }

        // Quay lại trang đã yêu cầu trước đó (nếu có)
        String redirectUrl = (String) session.getAttribute("redirectAfterLogin");
        session.removeAttribute("redirectAfterLogin");
        if (redirectUrl != null && !redirectUrl.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + redirectUrl);
        } else if (user.isAdmin()) {
            resp.sendRedirect(req.getContextPath() + "/admin/videos");
        } else {
            resp.sendRedirect(req.getContextPath() + "/customer/home");
        }
    }

    private void addCookie(HttpServletResponse resp, String name, String value, int maxAge) {
        Cookie c = new Cookie(name, value);
        c.setMaxAge(maxAge);
        c.setPath("/");
        resp.addCookie(c);
    }
}
