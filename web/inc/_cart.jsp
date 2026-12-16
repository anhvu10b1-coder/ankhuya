<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<section class="py-5">
    <div class="container">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="mb-0">Giỏ hàng</h2>
            <a href="home" class="btn btn-outline-primary">Tiếp tục đặt món</a>
        </div>

        <c:if test="${not empty cartMessage}">
            <div class="alert alert-info">${cartMessage}</div>
        </c:if>

        <c:choose>
            <c:when test="${empty cart}">
                <div class="alert alert-secondary">Giỏ hàng của bạn đang trống.</div>
            </c:when>
            <c:otherwise>
                <div class="table-responsive">
                    <table class="table table-bordered align-middle cart-table">
                        <thead class="table-light">
                            <tr>
                                <th>Món ăn</th>
                                <th>Giá</th>
                                <th style="width: 190px">Số lượng</th>
                                <th>Thành tiền</th>
                                <th style="width: 100px">Thao tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${cart}" var="item">
                                <tr>
                                    <td>
                                        <div class="d-flex align-items-center gap-3">
                                            <img src="./assets/images/${item.product.image}" alt="${item.product.name}" style="width:80px;height:80px;object-fit:cover"/>
                                            <span>${item.product.name}</span>
                                        </div>
                                    </td>
                                    <td>${item.product.price}</td>
                                    <td>
                                        <form action="cart" method="post" class="d-flex gap-2">
                                            <input type="hidden" name="action" value="update"/>
                                            <input type="hidden" name="productId" value="${item.product.id}"/>
                                            <input type="number" name="quantity" class="form-control" min="1" max="${item.product.quantity}" value="${item.quantity}" required/>
                                            <button type="submit" class="btn btn-outline-primary">Cập nhật</button>
                                        </form>
                                    </td>
                                    <td>${item.subTotal}</td>
                                    <td>
                                        <form action="cart" method="post">
                                            <input type="hidden" name="action" value="remove"/>
                                            <input type="hidden" name="productId" value="${item.product.id}"/>
                                            <button type="submit" class="btn btn-outline-danger">Xóa</button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                <div class="d-flex flex-column flex-md-row justify-content-between align-items-md-center gap-3">
                    <form action="cart" method="post">
                        <input type="hidden" name="action" value="clear"/>
                        <button type="submit" class="btn btn-outline-danger">Xóa hết</button>
                    </form>
                    <div class="text-end">
                        <h4>Tổng cộng: <span class="cart-total">${cartTotal} VNĐ</span></h4>
                        <form action="checkout" method="post" class="mt-2">
                            <input type="text" name="note" class="form-control mb-2" maxlength="500" placeholder="Ghi chú / địa chỉ giao hàng (không bắt buộc)"/>
                            <button type="submit" class="btn btn-primary btn-lg">Đặt hàng</button>
                        </form>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</section>
