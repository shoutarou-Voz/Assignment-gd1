<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"  %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Báo cáo - Admin</title>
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

    <%-- Tab Bar 3 tab --%>
    <div class="tab-bar">
        <a href="?tab=favorites"
           class="${activeTab == 'favorites' ? 'active' : ''}">Favorites</a>
        <a href="?tab=favoriteUsers"
           class="${activeTab == 'favoriteUsers' ? 'active' : ''}">Favorite Users</a>
        <a href="?tab=sharedFriends"
           class="${activeTab == 'sharedFriends' ? 'active' : ''}">Shared Friends</a>
    </div>

    <%-- ============ TAB 1: THỐNG KÊ TỔNG HỢP ============ --%>
    <c:if test="${activeTab == 'favorites'}">
    <table class="data-table">
        <thead>
            <tr>
                <th>Video Title</th>
                <th style="text-align:center;">Favorite Count</th>
                <th>Latest Date</th>
                <th>Oldest Date</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty favoriteStats}">
                    <tr><td colspan="4" style="text-align:center; color:#aaa; padding:20px;">
                        Chưa có dữ liệu yêu thích.
                    </td></tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="row" items="${favoriteStats}">
                        <tr>
                            <td>${row[0]}</td>
                            <td style="text-align:center; font-weight:bold;">${row[1]}</td>
                            <td>
                                <c:if test="${row[2] != null}">
                                    <fmt:formatDate value="${row[2]}" pattern="dd/MM/yyyy"/>
                                </c:if>
                            </td>
                            <td>
                                <c:if test="${row[3] != null}">
                                    <fmt:formatDate value="${row[3]}" pattern="dd/MM/yyyy"/>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
    </c:if>

    <%-- ============ TAB 2: LỌC USER YÊU THÍCH THEO VIDEO ============ --%>
    <c:if test="${activeTab == 'favoriteUsers'}">
    <div style="background:#fff; border:1px solid #ddd; padding:15px; margin-bottom:15px;">
        <form method="get" action="${pageContext.request.contextPath}/admin/reports"
              style="display:flex; align-items:center; gap:10px;">
            <input type="hidden" name="tab" value="favoriteUsers">
            <label style="font-weight:bold; white-space:nowrap;">Video Title?</label>
            <select name="videoId" style="flex:1; padding:7px; border:2px solid #e66000; border-radius:3px;">
                <option value="">-- Chọn tiểu phẩm --</option>
                <c:forEach var="v" items="${favoritedVideos}">
                    <option value="${v.id}"
                        <c:if test="${v.id == selectedVideoId}">selected</c:if>>${v.title}</option>
                </c:forEach>
            </select>
            <button type="submit" class="btn btn-orange">Lọc</button>
        </form>
    </div>

    <c:if test="${not empty favoriteUsers}">
    <table class="data-table">
        <thead>
            <tr>
                <th>Username</th>
                <th>Fullname</th>
                <th>Email</th>
                <th>Favorite Date</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="fav" items="${favoriteUsers}">
                <tr>
                    <td>${fav.user.username}</td>
                    <td>${fav.user.fullname}</td>
                    <td>${fav.user.email}</td>
                    <td><fmt:formatDate value="${fav.likeDate}" pattern="dd/MM/yyyy HH:mm"/></td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    </c:if>
    <c:if test="${not empty selectedVideoId && empty favoriteUsers}">
        <p style="color:#aaa; padding:10px;">Không có người dùng yêu thích tiểu phẩm này.</p>
    </c:if>
    </c:if>

    <%-- ============ TAB 3: LỌC NGƯỜI GỬI & NHẬN THEO VIDEO ============ --%>
    <c:if test="${activeTab == 'sharedFriends'}">
    <div style="background:#fff; border:1px solid #ddd; padding:15px; margin-bottom:15px;">
        <form method="get" action="${pageContext.request.contextPath}/admin/reports"
              style="display:flex; align-items:center; gap:10px;">
            <input type="hidden" name="tab" value="sharedFriends">
            <label style="font-weight:bold; white-space:nowrap;">Video Title?</label>
            <select name="videoId" style="flex:1; padding:7px; border:2px solid #e66000; border-radius:3px;">
                <option value="">-- Chọn tiểu phẩm --</option>
                <c:forEach var="v" items="${sharedVideos}">
                    <option value="${v.id}"
                        <c:if test="${v.id == selectedVideoId}">selected</c:if>>${v.title}</option>
                </c:forEach>
            </select>
            <button type="submit" class="btn btn-orange">Lọc</button>
        </form>
    </div>

    <c:if test="${not empty sharedFriends}">
    <table class="data-table">
        <thead>
            <tr>
                <th>Sender Name</th>
                <th>Sender Email</th>
                <th>Receiver Email(s)</th>
                <th>Sent Date</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="s" items="${sharedFriends}">
                <tr>
                    <td>${s.user.fullname}</td>
                    <td>${s.user.email}</td>
                    <td style="font-size:12px;">${s.emails}</td>
                    <td><fmt:formatDate value="${s.shareDate}" pattern="dd/MM/yyyy HH:mm"/></td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    </c:if>
    <c:if test="${not empty selectedVideoId && empty sharedFriends}">
        <p style="color:#aaa; padding:10px;">Chưa có lượt chia sẻ nào cho tiểu phẩm này.</p>
    </c:if>
    </c:if>

</div>
</body>
</html>
