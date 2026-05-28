<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý Video - Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<%-- Admin Menu --%>
<nav class="admin-nav">
    <div class="nav-inner">
        <div class="brand">Administration Tool</div>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/customer/home">Home</a>
            <a href="${pageContext.request.contextPath}/admin/videos">Videos</a>
            <a href="${pageContext.request.contextPath}/admin/users">Users</a>
            <a href="${pageContext.request.contextPath}/admin/reports">Reports</a>
        </div>
    </div>
</nav>

<div class="main-content">

    <%-- Thông báo --%>
    <c:if test="${not empty param.success}">
        <div class="success-msg">
            <c:choose>
                <c:when test="${param.success == 'created'}">Thêm tiểu phẩm thành công!</c:when>
                <c:when test="${param.success == 'updated'}">Cập nhật tiểu phẩm thành công!</c:when>
                <c:when test="${param.success == 'deleted'}">Xóa tiểu phẩm thành công!</c:when>
            </c:choose>
        </div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="error-msg">${error}</div>
    </c:if>

    <%-- Tab Bar --%>
    <div class="tab-bar">
        <a href="?action=reset" class="${activeTab == 'edition' ? 'active' : ''}">Video Edition</a>
        <a href="?action=list"  class="${activeTab == 'list'    ? 'active' : ''}">Video List</a>
    </div>

    <%-- ============ TAB EDITION (Form CRUD) ============ --%>
    <c:if test="${activeTab == 'edition'}">
    <div style="background:#fff; border:1px solid #ddd; padding:20px;">
        <form method="post" action="${pageContext.request.contextPath}/admin/videos">
            <input type="hidden" name="id" value="${editVideo.id}">

            <div style="display:flex; gap:20px;">
                <%-- Cột trái: Poster preview --%>
                <div style="flex:0 0 200px; text-align:center;">
                    <div style="border:2px solid #e66000; padding:5px; height:160px; display:flex; align-items:center; justify-content:center; background:#f5f5f5;">
                        <c:choose>
                            <c:when test="${not empty editVideo.poster}">
                                <img id="posterPreview" src="${editVideo.poster}" 
                                     style="max-width:190px; max-height:150px;">
                            </c:when>
                            <c:otherwise>
                                <span id="posterPreview" style="color:#aaa;">POSTER</span>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>

                <%-- Cột phải: Các field --%>
                <div style="flex:1;">
                    <div class="form-group" style="margin-bottom:10px;">
                        <label>Youtube ID?</label>
                        <input type="text" name="youtubeId" id="youtubeId"
                               value="${editVideo.youtubeId}" 
                               onchange="updatePoster(this.value)"
                               placeholder="vd: Ytet_bPiRCU">
                    </div>
                    <div class="form-group" style="margin-bottom:10px;">
                        <label>Video Title?</label>
                        <input type="text" name="title" value="${editVideo.title}" 
                               placeholder="Nhập tên tiểu phẩm">
                    </div>
                    <div class="form-group" style="margin-bottom:10px;">
                        <label>View Count?</label>
                        <input type="number" name="views" value="${empty editVideo ? '0' : editVideo.views}" min="0">
                    </div>
                    <div style="margin-bottom:10px;">
                        <label style="display:inline-flex; align-items:center; gap:5px; margin-right:15px;">
                            <input type="radio" name="status" value="active"
                                   <c:if test="${empty editVideo || editVideo.active}">checked</c:if>>
                            Active
                        </label>
                        <label style="display:inline-flex; align-items:center; gap:5px;">
                            <input type="radio" name="status" value="inactive"
                                   <c:if test="${not empty editVideo && !editVideo.active}">checked</c:if>>
                            Inactive
                        </label>
                    </div>
                </div>
            </div>

            <%-- Description — toàn width --%>
            <div class="form-group" style="margin:10px 0;">
                <label>Description?</label>
                <textarea name="description" rows="3" 
                          style="width:100%; padding:8px; border:2px solid #e66000;">${editVideo.description}</textarea>
            </div>

            <%-- Buttons --%>
            <div style="text-align:right; padding-top:10px;">
                <c:choose>
                    <c:when test="${not empty editVideo}">
                        <%-- Đang sửa: ẩn Create, hiện Update + Delete --%>
                        <button type="submit" name="action" value="update" class="btn btn-update">Update</button>
                        <button type="submit" name="action" value="delete" class="btn btn-delete"
                                onclick="return confirm('Xóa tiểu phẩm này?')">Delete</button>
                    </c:when>
                    <c:otherwise>
                        <%-- Mới: hiện Create --%>
                        <button type="submit" name="action" value="create" class="btn btn-create">Create</button>
                    </c:otherwise>
                </c:choose>
                <a href="${pageContext.request.contextPath}/admin/videos" class="btn btn-reset">Reset</a>
            </div>
        </form>
    </div>
    </c:if>

    <%-- ============ TAB LIST (Danh sách) ============ --%>
    <c:if test="${activeTab == 'list'}">
    <table class="data-table">
        <thead>
            <tr>
                <th>Youtube ID</th>
                <th>Video Title</th>
                <th>Views</th>
                <th>Status</th>
                <th></th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="v" items="${videos}">
                <tr>
                    <td>${v.youtubeId}</td>
                    <td>${v.title}</td>
                    <td>${v.views}</td>
                    <td>
                        <c:choose>
                            <c:when test="${v.active}">
                                <span style="color:green; font-weight:bold;">Active</span>
                            </c:when>
                            <c:otherwise>
                                <span style="color:#aaa;">Inactive</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <a href="?action=edit&id=${v.id}" style="color:#e66000; font-weight:bold;">Edit</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <%-- Phân trang --%>
    <div style="display:flex; justify-content:space-between; align-items:center; margin-top:10px;">
        <span style="font-size:12px; color:#666;">${totalVideos} videos</span>
        <div class="pagination" style="margin:0;">
            <a href="?action=list&page=1">|&lt;</a>
            <c:if test="${currentPage > 1}"><a href="?action=list&page=${currentPage-1}">&lt;&lt;</a></c:if>
            <c:if test="${currentPage < totalPages}"><a href="?action=list&page=${currentPage+1}">&gt;&gt;</a></c:if>
            <a href="?action=list&page=${totalPages}">&gt;|</a>
        </div>
    </div>
    </c:if>

</div>

<script>
function updatePoster(youtubeId) {
    if (youtubeId) {
        var url = 'https://img.youtube.com/vi/' + youtubeId + '/hqdefault.jpg';
        var preview = document.getElementById('posterPreview');
        if (preview.tagName === 'IMG') {
            preview.src = url;
        } else {
            var img = document.createElement('img');
            img.id = 'posterPreview';
            img.src = url;
            img.style.maxWidth = '190px';
            img.style.maxHeight = '150px';
            preview.parentNode.replaceChild(img, preview);
        }
    }
}
</script>
</body>
</html>
