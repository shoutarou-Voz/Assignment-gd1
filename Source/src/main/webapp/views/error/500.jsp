<%@ page contentType="text/html; charset=UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>500 - Lỗi hệ thống</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .error-page { text-align:center; padding: 80px 20px; }
        .error-code  { font-size: 80px; font-weight: bold; color: #cc0000; }
    </style>
</head>
<body>
<div class="error-page">
    <div class="error-code">500</div>
    <div style="font-size:20px; color:#555; margin:15px 0 30px;">
        Đã xảy ra lỗi hệ thống. Vui lòng thử lại sau.
    </div>
    <a href="${pageContext.request.contextPath}/customer/home"
       class="btn btn-orange" style="padding:10px 30px; font-size:15px;">
        ← Về trang chủ
    </a>
</div>
</body>
</html>
