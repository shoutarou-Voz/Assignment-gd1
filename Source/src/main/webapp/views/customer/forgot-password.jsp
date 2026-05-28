<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quên mật khẩu - Online Entertainment</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="header.jsp"/>
<div class="main-content">
    <div class="form-box" style="max-width:420px;">
        <div class="form-header">Forgot Password</div>
        <div class="form-body">

            <c:if test="${not empty error}">
                <div class="error-msg">${error}</div>
            </c:if>
            <c:if test="${not empty success}">
                <div class="success-msg">${success}</div>
            </c:if>

            <form method="post" action="${pageContext.request.contextPath}/customer/account/forgot-password">
                <div class="form-group" style="margin-bottom:15px;">
                    <label>Username?</label>
                    <input type="text" name="username" required>
                </div>
                <div class="form-group" style="margin-bottom:15px;">
                    <label>Email?</label>
                    <input type="email" name="email" required>
                </div>
                <div class="form-footer" style="padding:0; text-align:right;">
                    <button type="submit" class="btn btn-orange" style="padding:10px 30px; font-size:15px;">
                        Retrieve
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>
