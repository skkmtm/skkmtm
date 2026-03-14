<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>修改客户</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.7.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .card { margin: 20px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        .required { color: red; }
    </style>
</head>
<body>
<%@ include file="../../header.jsp" %>

<div class="container">
    <div class="card">
        <div class="card-header">修改客户</div>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/customer/update" method="post" class="row g-3">
                <input type="hidden" name="id" value="${customer.id}">

                <div class="col-md-6">
                    <label class="form-label">客户名称 <span class="required">*</span></label>
                    <input type="text" name="customerName" class="form-control" value="${customer.customerName}" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">客户简称 <span class="required">*</span></label>
                    <input type="text" name="customerShort" class="form-control" value="${customer.customerShort}" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">所属行业 <span class="required">*</span></label>
                    <select name="industryId" class="form-select" required>
                        <option value="">请选择</option>
                        <c:forEach items="${industryList}" var="item">
                            <option value="${item.id}" <c:if test="${customer.industryId == item.id}">selected</c:if>>${item.industryName}</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-6">
                    <label class="form-label">客户类型 <span class="required">*</span></label>
                    <select name="typeId" class="form-select" required>
                        <option value="">请选择</option>
                        <c:forEach items="${typeList}" var="item">
                            <option value="${item.id}" <c:if test="${customer.typeId == item.id}">selected</c:if>>${item.typeName}</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-6">
                    <label class="form-label">联系人 <span class="required">*</span></label>
                    <input type="text" name="linkman" class="form-control" value="${customer.linkman}" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">手机号 <span class="required">*</span></label>
                    <input type="tel" name="phone" class="form-control" pattern="^1[3-9]\d{9}$" value="${customer.phone}" required>
                </div>
                <div class="col-md-12">
                    <label class="form-label">地址</label>
                    <textarea name="address" class="form-control" rows="3">${customer.address}</textarea>
                </div>
                <div class="col-md-12">
                    <button type="submit" class="btn btn-primary">保存</button>
                    <a href="${pageContext.request.contextPath}/customer/" class="btn btn-secondary">返回</a>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>