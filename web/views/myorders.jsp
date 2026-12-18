<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<%@taglib uri="jakarta.tags.functions" prefix="fn" %>
<jsp:include page="../inc/header.jsp" />
<jsp:include page="../inc/navbar.jsp" />
<section class="py-5">
    <div class="container" style="max-width: 860px">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="mb-0">Đơn hàng của tôi</h2>
            <a href="home" class="btn btn-outline-primary">Đặt thêm món</a>
        </div>

        <c:choose>
            <c:when test="${empty lstOrder}">
                <div class="alert alert-info">Bạn chưa đặt đơn nào. Chọn món ăn khuya rồi bấm "Đặt hàng" trong giỏ hàng nhé.</div>
            </c:when>
            <c:otherwise>
                <c:forEach items="${lstOrder}" var="order">
                    <div class="card mb-3">
                        <div class="card-body">
                            <div class="d-flex justify-content-between flex-wrap gap-2 mb-2">
                                <strong>Đơn #${order.id}</strong>
                                <span class="text-muted">${order.createdAt}</span>
                            </div>

                            <div class="order-steps mb-3">
                                <span class="order-step ${order.status == 'Mới' ? 'current' : 'done'}">Đã đặt</span>
                                <span class="order-step ${order.status == 'Đã nhận' ? 'current' : (order.status == 'Hoàn thành' ? 'done' : '')}">Quán đã nhận</span>
                                <span class="order-step ${order.status == 'Hoàn thành' ? 'current' : ''}">Hoàn thành</span>
                                <c:choose>
                                    <c:when test="${order.paymentStatus == 'Đã thanh toán'}">
                                        <span class="order-step done">Đã thanh toán</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="order-step">Chưa thanh toán</span>
                                    </c:otherwise>
                                </c:choose>
                            </div>

                            <p class="mb-1">
                                <c:forEach items="${order.items}" var="item" varStatus="st">
                                    ${fn:escapeXml(item.productName)} x ${item.quantity}<c:if test="${not st.last}">, </c:if>
                                </c:forEach>
                            </p>
                            <p class="mb-1">Tổng tiền: <strong>${order.total} VNĐ</strong></p>
                            <c:if test="${not empty order.address}">
                                <p class="mb-1 text-muted">📍 ${fn:escapeXml(order.address)} — 📞 ${fn:escapeXml(order.phone)}</p>
                            </c:if>
                            <c:if test="${not empty order.note}">
                                <p class="mb-1 text-muted">Ghi chú: ${fn:escapeXml(order.note)}</p>
                            </c:if>

                            <c:if test="${order.status == 'Mới'}">
                                <p class="mb-0 text-muted">Quán đang kiểm tra đơn của bạn, trạng thái sẽ đổi sang "Quán đã nhận" khi quán xác nhận.</p>
                            </c:if>
                            <c:if test="${not empty qrUrls[order.id]}">
                                <div class="mt-3">
                                    <p class="mb-2"><strong>Quét mã QR để thanh toán đơn này:</strong></p>
                                    <img src="${qrUrls[order.id]}" alt="Mã QR thanh toán đơn #${order.id}" class="img-fluid" style="max-width: 240px"/>
                                </div>
                            </c:if>
                        </div>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </div>
</section>
<jsp:include page="../inc/footer.jsp" />
