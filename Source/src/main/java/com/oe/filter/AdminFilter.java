package com.oe.filter;

import com.oe.entity.User;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter(urlPatterns = "/admin/*")
public class AdminFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Khởi tạo filter
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        User user = (session != null)
                ? (User) session.getAttribute("loginUser")
                : null;

        if (user != null && user.isAdmin()) {
            chain.doFilter(request, response);
        } else if (user != null) {
            resp.sendRedirect(req.getContextPath()
                    + "/customer/home?error=forbidden");
        } else {
            resp.sendRedirect(req.getContextPath()
                    + "/customer/account/login");
        }
    }

    @Override
    public void destroy() {
        // Hủy filter
    }
}