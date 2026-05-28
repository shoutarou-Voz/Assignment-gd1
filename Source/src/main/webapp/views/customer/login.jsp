<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập - Online Entertainment</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<jsp:include page="header.jsp"/>

<div class="main-content">
    <div class="form-box" style="max-width:420px;">
        <div class="form-header">Login</div>
        <div class="form-body">

            <%-- Thông báo đăng ký thành công --%>
            <c:if test="${not empty param.registered}">
                <div class="success-msg">Đăng ký thành công! Vui lòng đăng nhập.</div>
            </c:if>

            <%-- Lỗi đăng nhập --%>
            <c:if test="${not empty error}">
                <div class="error-msg">${error}</div>
            </c:if>

            <form method="post" action="${pageContext.request.contextPath}/customer/account/login">
                <div class="form-group" style="margin-bottom:15px;">
                    <label>Username?</label>
                    <input type="text" name="username" value="${savedUsername}" required>
                </div>
                <div class="form-group" style="margin-bottom:15px;">
                    <label>Password?</label>
                    <input type="password" name="password" value="${savedPassword}" required>
                </div>
                <div style="margin-bottom:15px;">
                    <input type="checkbox" name="rememberMe" id="rememberMe" 
                           <c:if test="${not empty savedUsername}">checked</c:if>>
                    <label for="rememberMe" style="display:inline; font-size:13px;">Remember me?</label>
                </div>
                <div class="form-footer" style="padding:0;">
                    <button type="submit" class="btn btn-orange" style="padding:10px 30px; font-size:15px;">
                        Login
                    </button>
                </div>
            </form>

            <p style="margin-top:15px; font-size:12px; color:#666;">
                Chưa có tài khoản? 
                <a href="${pageContext.request.contextPath}/customer/account/register">Đăng ký ngay</a>
            </p>
        </div>
    </div>
</div>
</body>
</html>
