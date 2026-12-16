<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<section class="py-5">
    <div class="container" style="max-width: 640px">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="mb-0">Thêm món ăn</h2>
            <a href="home" class="btn btn-outline-primary">Về trang chủ</a>
        </div>

        <c:if test="${not empty sessionScope.product_message}">
            <div class="alert alert-success"><c:out value="${sessionScope.product_message}"/></div>
            <c:remove var="product_message" scope="session"/>
        </c:if>
        <c:if test="${not empty error_product}">
            <div class="alert alert-danger"><c:out value="${error_product}"/></div>
        </c:if>

        <form action="addproduct" method="post" enctype="multipart/form-data" class="auth-card">
            <div class="mb-3">
                <label class="form-label" for="name">Tên món ăn</label>
                <input type="text" class="form-control" id="name" name="name" maxlength="200" required
                       value="<c:out value='${p_name}'/>"/>
            </div>

            <div class="mb-3">
                <label class="form-label" for="id_category">Danh mục</label>
                <select class="form-select" id="id_category" name="id_category" required>
                    <option value="">-- Chọn danh mục --</option>
                    <c:forEach items="${lstCategory}" var="category">
                        <option value="${category.id}" ${p_category == category.id ? 'selected' : ''}><c:out value="${category.name}"/></option>
                    </c:forEach>
                </select>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label" for="price">Giá (VNĐ)</label>
                    <input type="number" class="form-control" id="price" name="price" min="0" step="any" required
                           value="<c:out value='${p_price}'/>"/>
                </div>
                <div class="col-md-6 mb-3">
                    <label class="form-label" for="quantity">Số lượng</label>
                    <input type="number" class="form-control" id="quantity" name="quantity" min="0" step="1" required
                           value="<c:out value='${p_quantity}'/>"/>
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label" for="image">Ảnh món ăn (png, jpg, gif, webp — tối đa 5 MB)</label>
                <input type="file" class="form-control" id="image" name="image"
                       accept=".png,.jpg,.jpeg,.gif,.webp,image/*" required/>
                <img id="preview" alt="Preview" class="mt-2 border rounded"
                     style="display:none; max-width: 200px; max-height: 200px; object-fit: contain"/>
            </div>

            <div class="form-check mb-4">
                <input class="form-check-input" type="checkbox" id="status" name="status"
                       ${empty error_product or p_status ? 'checked' : ''}/>
                <label class="form-check-label" for="status">Đang bán (hiển thị trên trang chủ)</label>
            </div>

            <button type="submit" class="btn btn-primary">Thêm món ăn</button>
        </form>
    </div>
</section>
<script>
    document.getElementById('image').addEventListener('change', function () {
        var img = document.getElementById('preview');
        var file = this.files && this.files[0];
        if (file && file.type.indexOf('image/') === 0) {
            img.src = URL.createObjectURL(file);
            img.style.display = 'block';
        } else {
            img.removeAttribute('src');
            img.style.display = 'none';
        }
    });
</script>
