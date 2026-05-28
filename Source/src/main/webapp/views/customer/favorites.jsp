<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Yêu thích của tôi - Online Entertainment</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<jsp:include page="header.jsp"/>

<div class="main-content">
    <h2 style="margin-bottom:20px; color:#e66000;">My Favorites</h2>

    <c:choose>
        <c:when test="${empty favorites}">
            <p style="color:#888;">Bạn chưa thích tiểu phẩm nào. 
               <a href="${pageContext.request.contextPath}/customer/home">Xem ngay!</a>
            </p>
        </c:when>
        <c:otherwise>
            <%-- Lưới giống trang chủ nhưng nút Unlike thay Like --%>
            <div class="video-grid">
                <c:forEach var="fav" items="${favorites}">
                    <div class="video-card">
                        <a class="poster-wrap" 
                           href="${pageContext.request.contextPath}/customer/detail?id=${fav.video.id}">
                            <img src="${fav.video.poster}" alt="${fav.video.title}">
                        </a>
                        <div class="card-title">${fav.video.title}</div>
                        <div class="card-actions">
                            <%-- Unlike --%>
                            <form method="post" 
                                  action="${pageContext.request.contextPath}/customer/unlike" 
                                  style="display:inline">
                                <input type="hidden" name="videoId" value="${fav.video.id}">
                                <input type="hidden" name="from"    value="favorites">
                                <button type="submit" class="btn btn-unlike">Unlike</button>
                            </form>
                            <%-- Share --%>
                            <a class="btn btn-share" 
                               href="${pageContext.request.contextPath}/customer/share?videoId=${fav.video.id}">Share</a>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
