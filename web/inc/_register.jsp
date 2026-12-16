<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<section class="py-4">
  <div class="container-fluid h-custom">
    <div class="row d-flex justify-content-center align-items-center">
      <div class="col-md-9 col-lg-6 col-xl-5">
        <img src="./assets/images/com-rang-dua-bo.jpg"
          class="auth-img" alt="Cơm rang dưa bò">
      </div>
      <div class="col-md-8 col-lg-6 col-xl-4 offset-xl-1">
        <form action="register" method="post" class="auth-card">
            <h1 style="padding: 10px 0 5px 0">Đăng ký tài khoản</h1>
            <p class="text-muted">Tạo tài khoản để đặt đồ ăn khuya nhanh hơn.</p>

            <div class="link-danger"><c:out value="${error_register}"/></div>

          <div class="form-outline mb-3">
            <input type="text" name="name" class="form-control form-control-lg"
              placeholder="Họ và tên" maxlength="100" required
              value="<c:out value='${reg_name}'/>" />
          </div>

          <div class="form-outline mb-3">
            <input type="email" name="email" class="form-control form-control-lg"
              placeholder="Email" maxlength="100" required
              value="<c:out value='${reg_email}'/>" />
          </div>

          <div class="form-outline mb-3">
            <input type="text" name="phone" class="form-control form-control-lg"
              placeholder="Số điện thoại" pattern="[0-9]{9,11}" maxlength="11" required
              value="<c:out value='${reg_phone}'/>" />
          </div>

          <div class="form-outline mb-3">
            <input type="password" name="password" class="form-control form-control-lg"
              placeholder="Mật khẩu (ít nhất 6 ký tự)" minlength="6" required />
          </div>

          <div class="form-outline mb-3">
            <input type="password" name="confirm" class="form-control form-control-lg"
              placeholder="Nhập lại mật khẩu" minlength="6" required />
          </div>

          <div class="text-center text-lg-start mt-4 pt-2">
            <button type="submit" class="btn btn-primary btn-lg"
              style="padding-left: 2.5rem; padding-right: 2.5rem;">Đăng ký</button>
            <p class="small fw-bold mt-2 pt-1 mb-0">Đã có tài khoản? <a href="login"
                class="link-danger">Đăng nhập</a></p>
          </div>
        </form>
      </div>
    </div>
  </div>
</section>
