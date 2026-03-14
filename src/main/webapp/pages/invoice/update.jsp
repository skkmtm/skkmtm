<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>修改开票</title>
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
        <div class="card-header">修改开票</div>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/invoice/update" method="post" class="row g-3">
                <input type="hidden" name="id" value="${invoice.id}">

                <div class="col-md-6">
                    <label class="form-label">合同编号</label>
                    <input type="text" class="form-control" value="${invoice.contractNo}" disabled>
                    <input type="hidden" name="contractNo" value="${invoice.contractNo}">
                </div>
                <div class="col-md-6">
                    <label class="form-label">开票金额 <span class="required">*</span></label>
                    <input type="number" name="invoiceAmount" class="form-control" step="0.01" min="0.01" value="${invoice.invoiceAmount}" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">开票类型 <span class="required">*</span></label>
                    <select name="invoiceType" class="form-select" required>
                        <option value="">请选择</option>
                        <option value="增值税专用发票" <c:if test="${invoice.invoiceType == '增值税专用发票'}">selected</c:if>>增值税专用发票</option>
                        <option value="增值税普通发票" <c:if test="${invoice.invoiceType == '增值税普通发票'}">selected</c:if>>增值税普通发票</option>
                    </select>
                </div>
                <div class="col-md-6">
                    <label class="form-label">开票内容 <span class="required">*</span></label>
                    <input type="text" name="invoiceContent" class="form-control" value="${invoice.invoiceContent}" required>
                </div>
                <div class="col-md-12">
                    <button type="submit" class="btn btn-primary">保存</button>
                    <a href="${pageContext.request.contextPath}/invoice/" class="btn btn-secondary">返回</a>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>