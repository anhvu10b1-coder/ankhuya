<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<%@taglib uri="jakarta.tags.functions" prefix="fn" %>
<jsp:include page="../inc/header.jsp" />
<jsp:include page="../inc/navbar.jsp" />
<section class="py-5">
    <div class="container">
        <div class="auth-card mx-auto text-center" style="max-width: 560px">
            <c:choose>
                <c:when test="${not empty sessionScope.orderId}">
                    <h2 class="mb-3">Đặt hàng thành công!</h2>
                    <p class="fs-5">Cảm ơn bạn đã đặt món khuya. Quán sẽ giao nóng tận nơi trong khoảng 30 phút (21:00 – 03:00).</p>
                    <p>Mã đơn hàng: <strong>#${sessionScope.orderId}</strong></p>
                    <p>Số món: <strong>${sessionScope.orderItemCount}</strong></p>
                    <p>Tổng tiền: <strong><span class="cart-total">${sessionScope.orderTotal} VNĐ</span></strong></p>
                    <c:if test="${not empty sessionScope.orderAddress}">
                        <p>Giao đến: <strong>${fn:escapeXml(sessionScope.orderAddress)}</strong><br/>
                        Số điện thoại: <strong>${fn:escapeXml(sessionScope.orderPhone)}</strong></p>
                    </c:if>
                    <c:if test="${not empty sessionScope.orderNote}">
                        <div class="alert alert-warning">${sessionScope.orderNote}</div>
                    </c:if>
                    <p class="text-muted">Bạn vui lòng chuẩn bị đủ tiền mặt khi nhận món, hoặc chuyển khoản theo hướng dẫn của quán.</p>
                </c:when>
                <c:otherwise>
                    <h2 class="mb-3">Chưa có đơn hàng nào</h2>
                    <p>Bạn chưa đặt món nào. Chọn món ăn khuya rồi bấm "Đặt hàng" trong giỏ hàng nhé.</p>
                </c:otherwise>
            </c:choose>
            <div class="d-flex justify-content-center gap-2 mt-4">
                <a href="home" class="btn btn-primary">Về trang chủ</a>
                <a href="cart" class="btn btn-outline-primary">Xem giỏ hàng</a>
            </div>
        </div>
    </div>
</section>
<jsp:include page="../inc/footer.jsp" />
