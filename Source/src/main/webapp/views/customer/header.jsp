<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- ============================================================
     header.jsp — Menu điều hướng trang khách hàng
     Include vào tất cả các trang customer
     ============================================================ --%>
<nav class="customer-nav">
    <div class="nav-inner">
        <div class="brand">
            <a href="${pageContext.request.contextPath}/customer/home" 
               style="color:#cc3300; text-decoration:none;">Online Entertainment</a>
        </div>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/customer/favorites">My Favorites</a>

            <div class="dropdown">
                <span>My Account ▾</span>
                <div class="dropdown-menu">
                    <c:choose>
                        <c:when test="${sessionScope.loginUser == null}">
                            <a href="${pageContext.request.contextPath}/customer/account/login">Login</a>
                            <a href="${pageContext.request.contextPath}/customer/account/register">Registration</a>
                            <a href="${pageContext.request.contextPath}/customer/account/forgot-password">Forgot Password</a>
                        </c:when>
                        <c:otherwise>
                            <a href="${pageContext.request.contextPath}/customer/account/edit-profile">Edit Profile</a>
                            <a href="${pageContext.request.contextPath}/customer/account/change-password">Change Password</a>
                            <a href="${pageContext.request.contextPath}/customer/account/logoff">Logoff</a>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</nav>
