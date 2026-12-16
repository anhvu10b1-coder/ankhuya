<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<!-- Footer -->
        <footer class="footer-main text-center text-lg-start text-white">
          <!-- Section: Social media -->
          <section class="footer-social d-flex justify-content-between p-4">
            <!-- Left -->
            <div class="me-5">
              <span>Kết nối với Ăn Khuya trên mạng xã hội:</span>
            </div>
            <!-- Left -->

            <!-- Right -->
            <div>
              <a href="" class="text-white me-4">
                <i class="fab fa-facebook-f"></i>
              </a>
              <a href="" class="text-white me-4">
                <i class="fab fa-twitter"></i>
              </a>
              <a href="" class="text-white me-4">
                <i class="fab fa-google"></i>
              </a>
              <a href="" class="text-white me-4">
                <i class="fab fa-instagram"></i>
              </a>
              <a href="" class="text-white me-4">
                <i class="fab fa-linkedin"></i>
              </a>
              <a href="" class="text-white me-4">
                <i class="fab fa-github"></i>
              </a>
            </div>
            <!-- Right -->
          </section>
          <!-- Section: Social media -->

          <!-- Section: Links  -->
          <section class="">
            <div class="container text-center text-md-start mt-5">
              <!-- Grid row -->
              <div class="row mt-3">
                <!-- Grid column -->
                <div class="col-md-3 col-lg-4 col-xl-3 mx-auto mb-4">
                  <!-- Content -->
                  <h6 class="text-uppercase fw-bold">Ăn Khuya</h6>
                  <hr
                      class="mb-4 mt-0 d-inline-block mx-auto"
                      style="width: 60px; background-color: #7c4dff; height: 2px"
                      />
                  <p>
                    Website bán đồ ăn khuya trực tuyến — phục vụ từ 21:00 đến 03:00 hằng ngày, giao nóng tận nơi.
                  </p>
                </div>
                <!-- Grid column -->

                <!-- Grid column -->
                <div class="col-md-2 col-lg-2 col-xl-2 mx-auto mb-4">
                  <!-- Links -->
                  <h6 class="text-uppercase fw-bold">Món ăn khuya</h6>
                  <hr
                      class="mb-4 mt-0 d-inline-block mx-auto"
                      style="width: 60px; background-color: #7c4dff; height: 2px"
                      />
                  <p>
                    <a href="home?id_category=1" class="text-white">Mì &amp; Phở khuya</a>
                  </p>
                  <p>
                    <a href="home?id_category=2" class="text-white">Cơm &amp; Cháo khuya</a>
                  </p>
                  <p>
                    <a href="home?id_category=3" class="text-white">Món nướng &amp; Ăn vặt</a>
                  </p>
                  <p>
                    <a href="home?id_category=4" class="text-white">Gà rán &amp; Đồ chiên</a>
                  </p>
                </div>
                <!-- Grid column -->

                <!-- Grid column -->
                <div class="col-md-3 col-lg-2 col-xl-2 mx-auto mb-4">
                  <!-- Links -->
                  <h6 class="text-uppercase fw-bold">Liên kết</h6>
                  <hr
                      class="mb-4 mt-0 d-inline-block mx-auto"
                      style="width: 60px; background-color: #7c4dff; height: 2px"
                      />
                  <p>
                    <a href="login" class="text-white">Tài khoản của bạn</a>
                  </p>
                  <p>
                    <a href="register" class="text-white">Đăng ký tài khoản</a>
                  </p>
                  <p>
                    <a href="cart" class="text-white">Giỏ hàng</a>
                  </p>
                  <p>
                    <a href="home" class="text-white">Trang chủ</a>
                  </p>
                </div>
                <!-- Grid column -->

                <!-- Grid column -->
                <div class="col-md-4 col-lg-3 col-xl-3 mx-auto mb-md-0 mb-4">
                  <!-- Links -->
                  <h6 class="text-uppercase fw-bold">Contact</h6>
                  <hr
                      class="mb-4 mt-0 d-inline-block mx-auto"
                      style="width: 60px; background-color: #7c4dff; height: 2px"
                      />
                  <p><i class="fas fa-home mr-3"></i> Huế, Việt Nam</p>
                  <p><i class="fas fa-envelope mr-3"></i> ankhuya@example.com</p>
                  <p><i class="fas fa-phone mr-3"></i> 0905 123 456 — Hotline đặt món khuya</p>
                  <p><i class="fas fa-print mr-3"></i> Mở cửa: 21:00 – 03:00 hằng ngày</p>
                </div>
                <!-- Grid column -->
              </div>
              <!-- Grid row -->
            </div>
          </section>
          <!-- Section: Links  -->

          <!-- Copyright -->
          <div
               class="text-center p-3"
               style="background-color: rgba(0, 0, 0, 0.2)"
               >
            © 2026 Ăn Khuya — Website bán đồ ăn khuya trực tuyến.
          </div>
          <!-- Copyright -->
        </footer>
        <!-- Footer -->

        <%-- Nut chat noi cho nguoi mua, an tren chinh trang chat --%>
        <c:if test="${user!=null && user.role!='admin' && empty hideChatFloat}">
            <a href="chat" class="chat-float">Chat với quán</a>
        </c:if>

    </body>
</html>