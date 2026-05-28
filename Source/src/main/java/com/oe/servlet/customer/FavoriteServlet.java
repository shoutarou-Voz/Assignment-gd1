package com.oe.servlet.customer;

import com.oe.dao.FavoriteDAO;
import com.oe.entity.Favorite;
import com.oe.entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Servlet: FavoriteServlet
 * - GET  /customer/favorites        → Trang yêu thích của user
 * - POST /customer/like             → Like video
 * - POST /customer/unlike           → Unlike video
 */
@WebServlet(urlPatterns = {"/customer/favorites", "/customer/like", "/customer/unlike"})
public class FavoriteServlet extends HttpServlet {

    private final FavoriteDAO favoriteDAO = new FavoriteDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = (User) req.getSession().getAttribute("loginUser");
        List<Favorite> favorites = favoriteDAO.getByUser(user.getId());

        req.setAttribute("favorites", favorites);
        req.getRequestDispatcher("/views/customer/favorites.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User   user    = (User) req.getSession().getAttribute("loginUser");
        String videoId = req.getParameter("videoId");
        String from    = req.getParameter("from"); // trang gốc để redirect về

        String path = req.getServletPath();

        if ("/customer/like".equals(path)) {
            favoriteDAO.like(user.getId(), videoId);
        } else if ("/customer/unlike".equals(path)) {
            favoriteDAO.unlike(user.getId(), videoId);
        }

        // Redirect về trang gốc
        if ("favorites".equals(from)) {
            resp.sendRedirect(req.getContextPath() + "/customer/favorites");
        } else {
            resp.sendRedirect(req.getContextPath() + "/customer/detail?id=" + videoId);
        }
    }
}
