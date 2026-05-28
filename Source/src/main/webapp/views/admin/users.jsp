<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý User - Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="admin-nav">
    <div class="nav-inner">
        <div class="brand">Administration Tool</div>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/customer/home">Home</a>
            <a href="${pageContext.request.contextPath}/admin/videos">Videos</a>
            <a href="${pageContext.request.contextPath}/admin/users">Users</a>
            <a href="${pageContext.request.contextPath}/admin/reports">Reports</a>
        </div>
    </div>
</nav>

<div class="main-content">

    <c:if test="${not empty param.success}">
        <div class="success-msg">Cập nhật người dùng thành công!</div>
    </c:if>

    <%-- Tab Bar --%>
    <div class="tab-bar">
        <a href="?activeTab=edition" class="${activeTab == 'edition' ? 'active' : ''}">User Edition</a>
        <a href="?activeTab=list"    class="${activeTab == 'list'    ? 'active' : ''}">User List</a>
    </div>

    <%-- ============ TAB EDITION ============ --%>
    <c:if test="${activeTab == 'edition'}">
    <div style="background:#fff; border:1px solid #ddd; padding:20px; max-width:600px;">
        <c:choose>
            <c:when test="${not empty editUser}">
                <form method="post" action="${pageContext.request.contextPath}/admin/users">
                    <input type="hidden" name="id"     value="${editUser.id}">
                    <div class="form-row">
                        <div class="form-group">
                            <label>Username?</label>
                            <input type="text" value="${editUser.username}" disabled
                                   style="background:#f0f0f0; color:#999;">
                        </div>
                        <div class="form-group">
                            <label>Password?</label>
                            <input type="text" value="••••••" disabled
                                   style="background:#f0f0f0; color:#999;">
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label>Fullname?</label>
                            <input type="text" name="fullname" value="${editUser.fullname}" required>
                        </div>
                        <div class="form-group">
                            <label>Email Address?</label>
                            <input type="email" name="email" value="${editUser.email}" required>
                        </div>
                    </div>
                    <div style="text-align:right; margin-top:15px;">
                        <button type="submit" name="action" value="update" class="btn btn-update">Update</button>
                        <button type="submit" name="action" value="delete" class="btn btn-delete"
                                onclick="return confirm('Xóa người dùng này?')">Delete</button>
                    </div>
                </form>
            </c:when>
            <c:otherwise>
                <p style="color:#aaa; font-size:13px;">
                    Chọn người dùng từ tab <strong>User List</strong> để chỉnh sửa.
                </p>
            </c:otherwise>
        </c:choose>
    </div>
    </c:if>

    <%-- ============ TAB LIST ============ --%>
    <c:if test="${activeTab == 'list'}">
    <table class="data-table">
        <thead>
            <tr>
                <th>Username</th>
                <th>Fullname</th>
                <th>Email</th>
                <th>Role</th>
                <th></th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="u" items="${users}">
                <tr>
                    <td>${u.username}</td>
                    <td>${u.fullname}</td>
                    <td>${u.email}</td>
                    <td>
                        <c:choose>
                            <c:when test="${u.admin}">
                                <span style="color:#e66000; font-weight:bold;">Admin</span>
                            </c:when>
                            <c:otherwise>Customer</c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <a href="?action=edit&id=${u.id}" style="color:#e66000; font-weight:bold;">Edit</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <div style="display:flex; justify-content:space-between; align-items:center; margin-top:10px;">
        <span style="font-size:12px; color:#666;">${totalUsers} users</span>
        <div class="pagination" style="margin:0;">
            <a href="?activeTab=list&page=1">|&lt;</a>
            <c:if test="${currentPage > 1}">
                <a href="?activeTab=list&page=${currentPage-1}">&lt;&lt;</a>
            </c:if>
            <c:if test="${currentPage < totalPages}">
                <a href="?activeTab=list&page=${currentPage+1}">&gt;&gt;</a>
            </c:if>
            <a href="?activeTab=list&page=${totalPages}">&gt;|</a>
        </div>
    </div>
    </c:if>

</div>
</body>
</html>
