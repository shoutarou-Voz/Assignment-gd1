<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Cập nhật tài khoản - Online Entertainment</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="header.jsp"/>
<div class="main-content">
    <div class="form-box">
        <div class="form-header">Edit Profile</div>
        <div class="form-body">

            <c:if test="${not empty error}">
                <div class="error-msg">${error}</div>
            </c:if>
            <c:if test="${not empty success}">
                <div class="success-msg">${success}</div>
            </c:if>

            <form method="post" action="${pageContext.request.contextPath}/customer/account/edit-profile">
                <div class="form-row">
                    <div class="form-group">
                        <label>Username?</label>
                        <%-- Username không cho sửa --%>
                        <input type="text" value="${sessionScope.loginUser.username}" disabled
                               style="background:#f0f0f0; color:#999;">
                    </div>
                    <div class="form-group">
                        <label>Password?</label>
                        <input type="password" value="••••••" disabled
                               style="background:#f0f0f0; color:#999;">
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label>Fullname?</label>
                        <input type="text" name="fullname"
                               value="${sessionScope.loginUser.fullname}" required>
                    </div>
                    <div class="form-group">
                        <label>Email Address?</label>
                        <input type="email" name="email"
                               value="${sessionScope.loginUser.email}" required>
                    </div>
                </div>
                <div class="form-footer">
                    <button type="submit" class="btn btn-orange" style="padding:10px 30px; font-size:15px;">
                        Update
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>
