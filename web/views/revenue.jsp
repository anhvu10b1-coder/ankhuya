<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<%@taglib uri="jakarta.tags.functions" prefix="fn" %>
<jsp:include page="../inc/header.jsp" />
<jsp:include page="../inc/navbar.jsp" />
<section class="py-5">
    <div class="container">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="mb-0">Doanh thu — Ăn Khuya</h2>
            <a href="home" class="btn btn-outline-primary">Về trang chủ</a>
        </div>

        <c:choose>
            <c:when test="${orderCount == 0}">
                <div class="alert alert-info">Chưa có đơn hàng nào. Khi khách đặt món thành công, doanh thu sẽ hiện ở đây.</div>
            </c:when>
            <c:otherwise>
                <!-- The doanh thu tong quan -->
                <div class="row mb-4">
                    <div class="col-md-3 mb-3">
                        <div class="card stat-card h-100">
                            <div class="card-body">
                                <h6 class="stat-label">Tổng doanh thu</h6>
                                <p class="stat-value">${totalRevenue} VNĐ</p>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3 mb-3">
                        <div class="card stat-card h-100">
                            <div class="card-body">
                                <h6 class="stat-label">Số đơn hàng</h6>
                                <p class="stat-value">${orderCount} đơn</p>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3 mb-3">
                        <div class="card stat-card h-100">
                            <div class="card-body">
                                <h6 class="stat-label">Doanh thu hôm nay</h6>
                                <p class="stat-value">${revenueToday} VNĐ</p>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3 mb-3">
                        <div class="card stat-card h-100">
                            <div class="card-body">
                                <h6 class="stat-label">Món bán chạy nhất</h6>
                                <p class="stat-value stat-small">${bestSeller.productName}</p>
                                <p class="mb-0 text-muted">${bestSeller.quantitySold} phần — ${bestSeller.revenue} VNĐ</p>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="row mb-4">
                    <!-- Doanh thu theo ngay -->
                    <div class="col-md-6 mb-3">
                        <div class="card h-100">
                            <div class="card-header"><strong>Doanh thu theo ngày (7 ngày gần nhất)</strong></div>
                            <div class="card-body">
                                <c:choose>
                                    <c:when test="${empty revenueByDay}">
                                        <p class="mb-0 text-muted">Chưa có đơn hàng nào trong 7 ngày gần nhất.</p>
                                    </c:when>
                                    <c:otherwise>
                                        <table class="table mb-0">
                                            <thead><tr><th>Ngày</th><th class="text-end">Doanh thu</th></tr></thead>
                                            <tbody>
                                                <c:forEach items="${revenueByDay}" var="day">
                                                    <tr><td>${day.date}</td><td class="text-end">${day.total} VNĐ</td></tr>
                                                </c:forEach>
                                            </tbody>
                                        </table>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </div>
                    <!-- Doanh thu theo danh muc -->
                    <div class="col-md-6 mb-3">
                        <div class="card h-100">
                            <div class="card-header"><strong>Doanh thu theo danh mục</strong></div>
                            <div class="card-body">
                                <c:choose>
                                    <c:when test="${empty revenueByCategory}">
                                        <p class="mb-0 text-muted">Chưa có số liệu theo danh mục.</p>
                                    </c:when>
                                    <c:otherwise>
                                        <table class="table mb-0">
                                            <thead><tr><th>Danh mục</th><th class="text-end">Doanh thu</th></tr></thead>
                                            <tbody>
                                                <c:forEach items="${revenueByCategory}" var="cat">
                                                    <tr><td>${cat.categoryName}</td><td class="text-end">${cat.total} VNĐ</td></tr>
                                                </c:forEach>
                                            </tbody>
                                        </table>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Mon ban chay -->
                <div class="card mb-4">
                    <div class="card-header"><strong>Món bán chạy</strong></div>
                    <div class="card-body">
                        <table class="table mb-0">
                            <thead><tr><th>#</th><th>Món ăn</th><th class="text-end">Đã bán</th><th class="text-end">Doanh thu</th></tr></thead>
                            <tbody>
                                <c:forEach items="${topProducts}" var="top" varStatus="st">
                                    <tr><td>${st.index + 1}</td><td>${top.productName}</td><td class="text-end">${top.quantitySold} phần</td><td class="text-end">${top.revenue} VNĐ</td></tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>

        <!-- Don hang gan day -->
        <c:if test="${paymentError}">
            <div class="alert alert-danger">Chưa lưu được trạng thái thanh toán. Database có thể chưa có cột payment_status — chạy file them-cot-thanh-toan.sql trên TiDB (và MySQL local) rồi thử lại.</div>
        </c:if>
        <div class="card">
            <div class="card-header"><strong>Đơn hàng gần đây</strong></div>
            <div class="card-body">
                <c:choose>
                    <c:when test="${empty lstOrder}">
                        <p class="mb-0 text-muted">Chưa có đơn hàng nào.</p>
                    </c:when>
                    <c:otherwise>
                        <div class="table-responsive">
                            <table class="table align-middle mb-0">
                                <thead><tr><th>Mã đơn</th><th>Khách hàng</th><th>Ngày đặt</th><th>Món ăn</th><th class="text-end">Tổng tiền</th><th>Trạng thái</th><th>Thanh toán</th></tr></thead>
                                <tbody>
                                    <c:forEach items="${lstOrder}" var="order">
                                        <tr>
                                            <td>#${order.id}</td>
                                            <td>
                                                ${fn:escapeXml(order.userName)}
                                                <c:if test="${not empty order.phone}"><br/><small>📞 <a href="tel:${fn:escapeXml(order.phone)}">${fn:escapeXml(order.phone)}</a></small></c:if>
                                                <c:if test="${not empty order.address}"><br/><small class="text-muted">📍 ${fn:escapeXml(order.address)}</small></c:if>
                                                <c:if test="${not empty order.note}"><br/><small class="text-muted">Ghi chú: ${fn:escapeXml(order.note)}</small></c:if>
                                            </td>
                                            <td>${order.createdAt}</td>
                                            <td>
                                                <c:forEach items="${order.items}" var="item" varStatus="st">
                                                    ${item.productName} x ${item.quantity}<c:if test="${not st.last}">, </c:if>
                                                </c:forEach>
                                            </td>
                                            <td class="text-end">${order.total} VNĐ</td>
                                            <td>
                                                <form method="post" action="revenue" class="d-inline">
                                                    <input type="hidden" name="orderId" value="${order.id}"/>
                                                    <select name="status" onchange="this.form.submit()"
                                                            class="form-select form-select-sm status-select ${order.status == 'Hoàn thành' ? 'status-done' : (order.status == 'Đã nhận' ? 'status-received' : 'status-new')}"
                                                            aria-label="Trạng thái đơn #${order.id}">
                                                        <option value="Mới" ${order.status == 'Mới' ? 'selected' : ''}>Mới</option>
                                                        <option value="Đã nhận" ${order.status == 'Đã nhận' ? 'selected' : ''}>Đã nhận</option>
                                                        <option value="Hoàn thành" ${order.status == 'Hoàn thành' ? 'selected' : ''}>Hoàn thành</option>
                                                    </select>
                                                </form>
                                            </td>
                                            <td>
                                                <form method="post" action="revenue" class="d-inline">
                                                    <input type="hidden" name="orderId" value="${order.id}"/>
                                                    <select name="paymentStatus" onchange="this.form.submit()"
                                                            class="form-select form-select-sm status-select ${order.paymentStatus == 'Đã thanh toán' ? 'status-done' : 'status-new'}"
                                                            aria-label="Thanh toán đơn #${order.id}">
                                                        <option value="Chưa thanh toán" ${order.paymentStatus == 'Chưa thanh toán' ? 'selected' : ''}>Chưa thanh toán</option>
                                                        <option value="Đã thanh toán" ${order.paymentStatus == 'Đã thanh toán' ? 'selected' : ''}>Đã thanh toán</option>
                                                    </select>
                                                </form>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                        <p class="text-muted small mt-2 mb-0">Đơn mới đến thì chọn "Đã nhận" để khách biết quán đã xác nhận, giao xong chọn "Hoàn thành". Thấy tiền chuyển khoản vào app ngân hàng với nội dung ANKHUYA kèm mã đơn thì chọn "Đã thanh toán" ở cột Thanh toán.</p>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</section>
<jsp:include page="../inc/footer.jsp" />
