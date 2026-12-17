<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<%@taglib uri="jakarta.tags.functions" prefix="fn" %>
<jsp:include page="_cart_alert.jsp" />
<c:if test="${not empty keyword}">
    <div class="container mt-4">
        <div class="alert alert-info mb-0">
            Kết quả tìm kiếm cho &quot;<strong>${fn:escapeXml(keyword)}</strong>&quot; — tìm thấy ${fn:length(lstProduct)} món.
            <a href="home">Xem tất cả món ăn</a>
        </div>
    </div>
</c:if>
<c:if test="${not empty keyword and empty lstProduct}">
    <div class="container my-5">
        <div class="alert alert-warning">Không tìm thấy món ăn nào với từ khóa &quot;${fn:escapeXml(keyword)}&quot;. Bạn thử từ khóa khác, ví dụ: phở, gà rán, trà sữa.</div>
        <a href="home" class="btn btn-primary">Xem tất cả món ăn</a>
    </div>
</c:if>

 <!--products-->
        <c:if test="${id_category==null and (empty keyword or not empty lstProduct)}">
        <c:forEach items="${lstCategory}" var="category">
        <section>
            <div class="container my-5">
                <header class="mb-4">
                    <h3 class="category-title">${category.name}</h3>
                </header>
                <div class="row">
                    <c:forEach items="${lstProduct}" var="product">
                      <c:if test="${category.id == product.id_category && product.status==true}">
                        <div class="col-lg-3 col-md-6 d-flex">
                        <div class="card food-card w-100 my-2">
                            <div class="food-img-wrap">
                                <img src="./assets/images/${product.image}" class="card-img-top food-img${product.quantity <= 0 ? ' food-img-soldout' : ''}" alt="${product.name}" />
                                <c:if test="${product.quantity <= 0}"><span class="soldout-badge">Hết món</span></c:if>
                            </div>
                            <div class="card-body d-flex flex-column">
                                <h5 class="card-type">${product.name}</h5>
                                <p><span class="food-price">${product.price} VNĐ</span></p>
                                <div class="card-footer d-flex align-items-end pt-3 px-0 pb-0 mt-auto">
                                    <c:choose>
                                    <c:when test="${product.quantity > 0}">
                                    <form action="cart" method="post" class="m-0">
                                        <input type="hidden" name="action" value="add" />
                                        <input type="hidden" name="productId" value="${product.id}" />
                                        <button type="submit" class="btn btn-primary btn-add-cart shadow-0">Thêm vào giỏ</button>
                                    </form>
                                    </c:when>
                                    <c:otherwise>
                                        <button type="button" class="btn btn-secondary shadow-0 me-1" disabled>Hết món</button>
                                    </c:otherwise>
                                    </c:choose>
                                </div>
                            </div>
                        </div>
                    </div>
                      </c:if>
                    </c:forEach>  
                </div>
            </div>
        </section>
        </c:forEach>
        </c:if>
        
        <c:if test="${id_category!=null and (empty keyword or not empty lstProduct)}">
        <c:forEach items="${lstCategory}" var="category">
         <c:if test="${category.id==id_category}">    
            <section>
            <div class="container my-5">
                <header class="mb-4">
                    <h3 class="category-title">${category.name}</h3>
                </header>
                <div class="row">
                    <c:forEach items="${lstProduct}" var="product">
                      <c:if test="${category.id == product.id_category && product.status==true}">
                        <div class="col-lg-3 col-md-6 d-flex">
                        <div class="card food-card w-100 my-2">
                            <div class="food-img-wrap">
                                <img src="./assets/images/${product.image}" class="card-img-top food-img${product.quantity <= 0 ? ' food-img-soldout' : ''}" alt="${product.name}" />
                                <c:if test="${product.quantity <= 0}"><span class="soldout-badge">Hết món</span></c:if>
                            </div>
                            <div class="card-body d-flex flex-column">
                                <h5 class="card-type">${product.name}</h5>
                                <p><span class="food-price">${product.price} VNĐ</span></p>
                                <div class="card-footer d-flex align-items-end pt-3 px-0 pb-0 mt-auto">
                                    <c:choose>
                                    <c:when test="${product.quantity > 0}">
                                    <form action="cart" method="post" class="m-0">
                                        <input type="hidden" name="action" value="add" />
                                        <input type="hidden" name="productId" value="${product.id}" />
                                        <button type="submit" class="btn btn-primary btn-add-cart shadow-0">Thêm vào giỏ</button>
                                    </form>
                                    </c:when>
                                    <c:otherwise>
                                        <button type="button" class="btn btn-secondary shadow-0 me-1" disabled>Hết món</button>
                                    </c:otherwise>
                                    </c:choose>
                                </div>
                            </div>
                        </div>
                    </div>
                      </c:if>
                    </c:forEach>  
                </div>
            </div>
        </section>
         </c:if>
        </c:forEach>
        </c:if>
        <!--products-->
