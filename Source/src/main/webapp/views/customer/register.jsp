<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng ký - Online Entertainment</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<jsp:include page="header.jsp"/>

<div class="main-content">
    <div class="form-box">
        <div class="form-header">Registration</div>
        <div class="form-body">

            <c:if test="${not empty error}">
                <div class="error-msg">${error}</div>
            </c:if>

            <form method="post" action="${pageContext.request.contextPath}/customer/account/register">
                <div class="form-row">
                    <div class="form-group">
                        <label>Username?</label>
                        <input type="text" name="username" value="${param.username}" required>
                    </div>
                    <div class="form-group">
                        <label>Password?</label>
                        <input type="password" name="password" required>
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label>Fullname?</label>
                        <input type="text" name="fullname" value="${param.fullname}" required>
                    </div>
                    <div class="form-group">
                        <label>Email Address?</label>
                        <input type="email" name="email" value="${param.email}" required>
                    </div>
                </div>
                <div class="form-footer">
                    <button type="submit" class="btn btn-orange" style="padding:10px 30px; font-size:15px;">
                        Sign Up
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>
