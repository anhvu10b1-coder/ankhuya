<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<%@taglib uri="jakarta.tags.functions" prefix="fn" %>
<nav class="navbar navbar-expand-lg navbar-dark ankhuya-navbar sticky-top">
            <div class="container-fluid">
                <a class="navbar-brand" href="home">
                    <img src="./assets/icon/logo.png" alt="Ăn Khuya"/>
                    <span><span class="brand-name">Ăn Khuya</span><br/><span class="brand-sub">21:00 &ndash; 03:00 &bull; Giao nóng tận nơi</span></span>
                </a>
              <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
              </button>
              <div class="collapse navbar-collapse" id="navbarSupportedContent">
                <ul class="navbar-nav me-auto mb-2 mb-lg-0" style="margin: 0 auto">
                  <li class="nav-item">
                    <a class="nav-link active" aria-current="page" href="home">Trang chủ</a>
                  </li>
                  
                  <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                      Danh mục
                    </a>
                    <ul class="dropdown-menu">
                      <c:forEach items="${lstCategory}" var="category">
                        <li><a class="dropdown-item" href="home?id_category=${category.id}">${category.name}</a></li>
                      </c:forEach>  
                      
                    </ul>
                  </li>
                  
                  <c:if test="${user==null}">
                  <li class="nav-item">
                    <a class="nav-link" href="login">Đăng nhập</a>
                  </li>
                  </c:if>
                  
                  <c:if test="${user!=null}">
                  <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                      Xin chào ${username}
                    </a>
                    <ul class="dropdown-menu">
                        <c:if test="${user.role=='admin'}">
                        <li><a class="dropdown-item" href="products">Quản lý món ăn</a></li>
                        <li><a class="dropdown-item" href="addproduct">Thêm món ăn</a></li>
                        <li><a class="dropdown-item" href="revenue">Doanh thu</a></li>
                        </c:if>
                        <li><a class="dropdown-item" href="logout">Đăng xuất</a></li>
                    </ul>
                  </li>
                  </c:if>
                  
                  <c:if test="${user!=null}">
                  <li class="nav-item">
                    <a class="nav-link" href="myorders">Đơn hàng của tôi</a>
                  </li>
                  </c:if>

                  <c:if test="${user!=null}">
                  <li class="nav-item">
                    <a class="nav-link" href="chat">${user.role=='admin' ? 'Tin nhắn khách' : 'Chat với quán'}<c:if test="${unreadCount > 0}"> <span class="cart-badge">${unreadCount}</span></c:if></a>
                  </li>
                  </c:if>

                  <li class="nav-item">
                      <a class="nav-link" href="cart">
                          <img src="./assets/icon/cart.png" width="25" height="25" alt="Giỏ hàng"/>
                          <span class="cart-badge">${empty cartCount ? 0 : cartCount}</span>
                      </a>
                  </li>
                </ul>
                <form class="d-flex" role="search" action="home" method="get">
                  <input class="form-control me-2" type="search" name="keyword" value="${fn:escapeXml(keyword)}" placeholder="Tìm món ăn khuya..." aria-label="Tìm kiếm"/>
                  <button class="btn btn-accent" type="submit">Tìm</button>
                </form>
              </div>
            </div>
          </nav>
        