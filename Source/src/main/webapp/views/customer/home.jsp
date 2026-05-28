<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Online Entertainment - Trang chủ</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<%-- Menu điều hướng --%>
<jsp:include page="header.jsp"/>

<div class="main-content">

    <%-- Thông báo (nếu có) --%>
    <c:if test="${not empty param.registered}">
        <div class="success-msg">Đăng ký thành công! Chào mừng bạn đến với Online Entertainment.</div>
    </c:if>

    <%-- Lưới 6 Video --%>
    <div class="video-grid">
        <c:forEach var="video" items="${videos}">
            <div class="video-card">
                <%-- Poster — click → trang chi tiết --%>
                <a class="poster-wrap" href="${pageContext.request.contextPath}/customer/detail?id=${video.id}">
                    <img src="${video.poster}" alt="${video.title}" 
                         onerror="this.src='${pageContext.request.contextPath}/css/no-image.png'">
                </a>

                <%-- Tên tiểu phẩm --%>
                <div class="card-title">${video.title}</div>

                <%-- Nút Like & Share --%>
                <div class="card-actions">
                    <%-- Like: cần đăng nhập --%>
                    <form method="post" action="${pageContext.request.contextPath}/customer/like" style="display:inline">
                        <input type="hidden" name="videoId" value="${video.id}">
                        <input type="hidden" name="from" value="home">
                        <button type="submit" class="btn btn-like">Like</button>
                    </form>

                    <%-- Share: cần đăng nhập --%>
                    <a class="btn btn-share" 
                       href="${pageContext.request.contextPath}/customer/share?videoId=${video.id}">Share</a>
                </div>
            </div>
        </c:forEach>
    </div>

    <%-- Phân trang: |< << >> >| --%>
    <div class="pagination">
        <a href="?page=1">|&lt;</a>
        <c:choose>
            <c:when test="${currentPage > 1}">
                <a href="?page=${currentPage - 1}">&lt;&lt;</a>
            </c:when>
            <c:otherwise><span>&lt;&lt;</span></c:otherwise>
        </c:choose>

        <%-- Hiển thị số trang --%>
        <c:forEach begin="1" end="${totalPages}" var="i">
            <c:choose>
                <c:when test="${i == currentPage}">
                    <span class="active">${i}</span>
                </c:when>
                <c:otherwise>
                    <a href="?page=${i}">${i}</a>
                </c:otherwise>
            </c:choose>
        </c:forEach>

        <c:choose>
            <c:when test="${currentPage < totalPages}">
                <a href="?page=${currentPage + 1}">&gt;&gt;</a>
            </c:when>
            <c:otherwise><span>&gt;&gt;</span></c:otherwise>
        </c:choose>
        <a href="?page=${totalPages}">&gt;|</a>
    </div>

    <p style="text-align:center; color:#888; font-size:12px;">
        Tổng cộng ${totalVideos} tiểu phẩm — Trang ${currentPage}/${totalPages}
    </p>

</div>
</body>
</html>
