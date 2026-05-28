package com.oe.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter(urlPatterns = {
        "/customer/favorites",
        "/customer/like",
        "/customer/unlike",
        "/customer/share",
        "/customer/account/change-password",
        "/customer/account/edit-profile",
        "/customer/account/logoff"
})
public class LoginFilter implements Filter {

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

        boolean loggedIn =
                (session != null
                && session.getAttribute("loginUser") != null);

        if (loggedIn) {
            chain.doFilter(request, response);
        } else {

            String redirectUrl = req.getRequestURI();

            String query = req.getQueryString();

            if (query != null) {
                redirectUrl += "?" + query;
            }

            req.getSession(true)
                    .setAttribute("redirectAfterLogin", redirectUrl);

            resp.sendRedirect(req.getContextPath()
                    + "/customer/account/login");
        }
    }

    @Override
    public void destroy() {
        // Hủy filter
    }
}