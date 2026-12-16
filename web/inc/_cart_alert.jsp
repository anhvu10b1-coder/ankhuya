<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<c:if test="${not empty sessionScope.cartMessage}">
    <div class="container mt-3"><div class="alert alert-info"><c:out value="${sessionScope.cartMessage}"/></div></div>
    <c:remove var="cartMessage" scope="session"/>
</c:if>
