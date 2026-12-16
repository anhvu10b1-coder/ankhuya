<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<%@taglib uri="jakarta.tags.functions" prefix="fn" %>
<jsp:include page="../inc/header.jsp" />
<jsp:include page="../inc/navbar.jsp" />
<section class="py-5">
    <div class="container">
        <div class="row justify-content-center">
            <div class="col-lg-8">
                <div class="d-flex justify-content-between align-items-center mb-4">
                    <h2 class="mb-0">Tin nhắn khách — Ăn Khuya</h2>
                    <a href="home" class="btn btn-outline-primary">Về trang chủ</a>
                </div>

                <c:choose>
                    <c:when test="${empty conversations}">
                        <div class="alert alert-info">Chưa có khách nào nhắn tin. Khi khách bấm "Chat với quán", cuộc trò chuyện sẽ hiện ở đây.</div>
                    </c:when>
                    <c:otherwise>
                        <div class="list-group inbox-list">
                            <c:forEach items="${conversations}" var="conv">
                                <a href="chat?with=${conv.userId}" class="list-group-item list-group-item-action inbox-item">
                                    <div class="d-flex justify-content-between align-items-center">
                                        <strong>${fn:escapeXml(conv.userName)}</strong>
                                        <span>
                                            <c:if test="${conv.unreadCount > 0}">
                                                <span class="cart-badge">${conv.unreadCount}</span>
                                            </c:if>
                                            <small class="text-muted ms-2">${conv.lastTime}</small>
                                        </span>
                                    </div>
                                    <div class="text-muted text-truncate">${fn:escapeXml(conv.lastMessage)}</div>
                                </a>
                            </c:forEach>
                        </div>
                        <p class="text-muted small mt-2 mb-0">
                            Số màu cam là tin khách gửi mà quán chưa đọc. Bấm vào tên khách để trả lời.
                        </p>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</section>
<jsp:include page="../inc/footer.jsp" />
