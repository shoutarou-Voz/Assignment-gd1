<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đổi mật khẩu - Online Entertainment</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="header.jsp"/>
<div class="main-content">
    <div class="form-box">
        <div class="form-header">Change Password</div>
        <div class="form-body">

            <c:if test="${not empty error}">
                <div class="error-msg">${error}</div>
            </c:if>
            <c:if test="${not empty success}">
                <div class="success-msg">${success}</div>
            </c:if>

            <form method="post" action="${pageContext.request.contextPath}/customer/account/change-password">
                <div class="form-row">
                    <div class="form-group">
                        <label>Username?</label>
                        <%-- Chỉ đọc, lấy từ session --%>
                        <input type="text" value="${sessionScope.loginUser.username}" disabled
                               style="background:#f0f0f0; color:#999;">
                    </div>
                    <div class="form-group">
                        <label>Current Password?</label>
                        <input type="password" name="currentPassword" required>
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label>New Password?</label>
                        <input type="password" name="newPassword" required>
                    </div>
                    <div class="form-group">
                        <label>Confirm New Password?</label>
                        <input type="password" name="confirmPassword" required>
                    </div>
                </div>
                <div class="form-footer">
                    <button type="submit" class="btn btn-orange" style="padding:10px 30px; font-size:15px;">
                        Change
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>
