<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>${video.title} - Online Entertainment</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<jsp:include page="header.jsp"/>

<div class="main-content">
    <div class="detail-layout">

        <%-- Cột trái: Video + thông tin --%>
        <div class="detail-main">
            <%-- Nhúng video YouTube --%>
            <div class="video-iframe-wrap">
                <iframe src="${video.embedUrl}" 
                        allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture"
                        allowfullscreen></iframe>
            </div>

            <%-- Tiêu đề --%>
            <div class="detail-title">${video.title}</div>

            <%-- Mô tả --%>
            <div class="detail-desc">${video.description}</div>

            <%-- Nút Like & Share --%>
            <div style="padding: 10px; display:flex; gap:10px;">
                <form method="post" action="${pageContext.request.contextPath}/customer/like" style="display:inline">
                    <input type="hidden" name="videoId" value="${video.id}">
                    <input type="hidden" name="from"    value="detail">
                    <button type="submit" class="btn btn-like">Like</button>
                </form>
                <a class="btn btn-share" 
                   href="${pageContext.request.contextPath}/customer/share?videoId=${video.id}">Share</a>
            </div>
        </div>

        <%-- Cột phải: Lịch sử xem (từ Cookie) --%>
        <div class="detail-sidebar">
            <h3 style="font-size:13px; margin-bottom:10px; color:#666; text-transform:uppercase;">
                Đã xem gần đây
            </h3>
            <c:choose>
                <c:when test="${empty watchedVideos}">
                    <p style="color:#aaa; font-size:12px;">Chưa có lịch sử xem.</p>
                </c:when>
                <c:otherwise>
                    <c:forEach var="wv" items="${watchedVideos}">
                        <a href="${pageContext.request.contextPath}/customer/detail?id=${wv.id}" 
                           style="text-decoration:none; color:inherit;">
                            <div class="history-card">
                                <img src="${wv.poster}" alt="${wv.title}">
                                <div class="h-title">${wv.title}</div>
                            </div>
                        </a>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </div>

    </div>
</div>
</body>
</html>
