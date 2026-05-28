<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Chia sẻ video - Online Entertainment</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<jsp:include page="header.jsp"/>

<div class="main-content">
    <div class="form-box" style="max-width:560px;">
        <div class="form-header">Send Video to Your Friend</div>
        <div class="form-body">

            <c:if test="${not empty success}">
                <div class="success-msg">${success}</div>
            </c:if>
            <c:if test="${not empty error}">
                <div class="error-msg">${error}</div>
            </c:if>

            <p style="font-size:13px; margin-bottom:8px; font-weight:bold; text-transform:uppercase; color:#555;">
                Your Friend's Email?
            </p>
            <form method="post" action="${pageContext.request.contextPath}/customer/share">
                <input type="hidden" name="videoId" value="${video.id}">
                <textarea name="emails" rows="3" 
                          placeholder="Nhập email bạn bè, cách nhau bởi dấu phẩy (,) hoặc chấm phẩy (;)"
                          style="width:100%; padding:8px; border:2px solid #e66000; margin-bottom:10px;"></textarea>

                <div style="text-align:right;">
                    <button type="submit" class="btn btn-send" style="padding:10px 30px; font-size:15px;">
                        Send
                    </button>
                </div>
            </form>

            <c:if test="${not empty video}">
                <hr style="margin:15px 0; border-color:#eee;">
                <p style="font-size:12px; color:#888;">
                    Chia sẻ tiểu phẩm: <strong>${video.title}</strong>
                </p>
            </c:if>
        </div>
    </div>
</div>
</body>
</html>
