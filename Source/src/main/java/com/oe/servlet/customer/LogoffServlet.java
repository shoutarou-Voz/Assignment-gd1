package com.oe.servlet.customer;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Servlet: LogoffServlet
 * URL: /customer/account/logoff
 * Đăng xuất: huỷ session, về trang chủ
 */
@WebServlet("/customer/account/logoff")
public class LogoffServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null) session.invalidate();
        resp.sendRedirect(req.getContextPath() + "/customer/home");
    }
}
