<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<%@taglib uri="jakarta.tags.functions" prefix="fn" %>
<jsp:include page="../inc/header.jsp" />
<jsp:include page="../inc/navbar.jsp" />
<section class="py-5">
    <div class="container">
        <div class="d-flex justify-content-between align-items-center mb-3">
            <h2 class="mb-0">Quản lý món ăn</h2>
            <a href="addproduct" class="btn btn-primary">Thêm món ăn</a>
        </div>
        <p class="text-muted">
            Hết món thì đặt <strong>Tồn kho = 0</strong>, khách sẽ thấy nhãn đỏ "Hết món" trên ảnh và không đặt được nữa;
            có hàng lại thì nhập số mới. Muốn khách không thấy món nữa thì chuyển <strong>Trạng thái</strong> sang "Đã ẩn".
            Xóa hẳn chỉ được với món chưa từng có trong đơn hàng.
        </p>

        <c:if test="${not empty product_message}">
            <div class="alert alert-success">${fn:escapeXml(product_message)}</div>
        </c:if>
        <c:if test="${not empty product_error}">
            <div class="alert alert-danger">${fn:escapeXml(product_error)}</div>
        </c:if>

        <div class="card">
            <div class="table-responsive">
                <table class="table table-hover align-middle mb-0">
                    <thead>
                        <tr>
                            <th>Món ăn</th>
                            <th>Giá</th>
                            <th>Khách thấy</th>
                            <th>Tồn kho</th>
                            <th>Trạng thái</th>
                            <th></th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${lstProduct}" var="product">
                            <tr>
                                <td>
                                    <div class="d-flex align-items-center gap-3">
                                        <img src="./assets/images/${product.image}" class="product-thumb" alt="${product.name}" />
                                        <div>
                                            <strong>${fn:escapeXml(product.name)}</strong><br/>
                                            <small class="text-muted">
                                                <c:forEach items="${lstCategory}" var="category">
                                                    <c:if test="${category.id == product.id_category}">${fn:escapeXml(category.name)}</c:if>
                                                </c:forEach>
                                            </small>
                                        </div>
                                    </div>
                                </td>
                                <td>${product.price} VNĐ</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${!product.status}">
                                            <span class="badge bg-secondary">Đã ẩn</span>
                                        </c:when>
                                        <c:when test="${product.quantity <= 0}">
                                            <span class="badge bg-danger">Hết món</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-success">Còn món</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <form action="products" method="post" class="d-flex gap-2 m-0">
                                        <input type="hidden" name="action" value="quantity" />
                                        <input type="hidden" name="productId" value="${product.id}" />
                                        <input type="number" name="quantity" value="${product.quantity}" min="0" class="form-control form-control-sm stock-input" />
                                        <button type="submit" class="btn btn-sm btn-outline-primary">Lưu</button>
                                    </form>
                                </td>
                                <td>
                                    <form action="products" method="post" class="m-0">
                                        <input type="hidden" name="action" value="status" />
                                        <input type="hidden" name="productId" value="${product.id}" />
                                        <select name="status" class="form-select form-select-sm" onchange="this.form.submit()">
                                            <option value="true" ${product.status ? 'selected' : ''}>Đang bán</option>
                                            <option value="false" ${!product.status ? 'selected' : ''}>Đã ẩn</option>
                                        </select>
                                    </form>
                                </td>
                                <td class="text-end">
                                    <form action="products" method="post" class="m-0"
                                          onsubmit="return confirm('Xóa hẳn món &quot;${fn:escapeXml(product.name)}&quot;? Hành động này không hoàn lại được.');">
                                        <input type="hidden" name="action" value="delete" />
                                        <input type="hidden" name="productId" value="${product.id}" />
                                        <button type="submit" class="btn btn-sm btn-outline-danger">Xóa</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</section>
<jsp:include page="../inc/footer.jsp" />
