package com.oe.servlet.admin;

import com.oe.dao.UserDAO;
import com.oe.entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Servlet: AdminUserServlet
 * URL: /admin/users
 * Quản lý người dùng: Xem, Sửa, Xóa
 */
@WebServlet("/admin/users")
public class AdminUserServlet extends HttpServlet {

    private static final int PAGE_SIZE = 10;
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        int page = getPage(req);

        List<User> users  = userDAO.getAll(page, PAGE_SIZE);
        int total         = userDAO.countAll();
        int totalPages    = (int) Math.ceil((double) total / PAGE_SIZE);

        req.setAttribute("users",       users);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPages",  totalPages);
        req.setAttribute("totalUsers",  total);

        if ("edit".equals(action)) {
            User user = userDAO.findById(req.getParameter("id"));
            req.setAttribute("editUser",  user);
            req.setAttribute("activeTab", "edition");
        } else {
            req.setAttribute("activeTab", "list");
        }

        req.getRequestDispatcher("/views/admin/users.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("update".equals(action)) {
            User u = new User();
            u.setId      (req.getParameter("id"));
            u.setFullname(req.getParameter("fullname"));
            u.setEmail   (req.getParameter("email"));
            userDAO.update(u);
            resp.sendRedirect(req.getContextPath() + "/admin/users?action=edit&id=" + u.getId());
        } else if ("delete".equals(action)) {
            userDAO.delete(req.getParameter("id"));
            resp.sendRedirect(req.getContextPath() + "/admin/users");
        } else {
            resp.sendRedirect(req.getContextPath() + "/admin/users");
        }
    }

    private int getPage(HttpServletRequest req) {
        try { return Integer.parseInt(req.getParameter("page")); }
        catch (Exception e) { return 1; }
    }
}
