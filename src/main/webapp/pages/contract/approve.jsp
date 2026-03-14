<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>合同审批</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.7.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .card { margin: 20px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        .info-item { margin-bottom: 15px; }
        .required { color: red; }
    </style>
</head>
<body>
<%@ include file="../../header.jsp" %>

<div class="container">
    <div class="card">
        <div class="card-header">合同审批</div>
        <div class="card-body">
            <!-- 合同信息 -->
            <div class="mb-4 border-bottom pb-3">
                <div class="info-item">
                    <label class="form-label fw-bold">合同编号：</label>
                    <span>${contract.contractNo}</span>
                </div>
                <div class="info-item">
                    <label class="form-label fw-bold">合同名称：</label>
                    <span>${contract.contractName}</span>
                </div>
                <div class="info-item">
                    <label class="form-label fw-bold">客户名称：</label>
                    <span>${contract.customerName}</span>
                </div>
                <div class="info-item">
                    <label class="form-label fw-bold">合同类型：</label>
                    <span>${contract.typeName}</span>
                </div>
                <div class="info-item">
                    <label class="form-label fw-bold">签约日期/交付日期：</label>
                    <span><fmt:formatDate value="${contract.signDate}" pattern="yyyy-MM-dd"/> / <fmt:formatDate value="${contract.deliveryDate}" pattern="yyyy-MM-dd"/></span>
                </div>
                <div class="info-item">
                    <label class="form-label fw-bold">合同金额：</label>
                    <span><fmt:formatNumber value="${contract.amount}" pattern="#,##0.00"/></span>
                </div>
            </div>

            <!-- 审批操作 -->
            <form action="${pageContext.request.contextPath}/contract/approve" method="post" class="row g-3">
                <input type="hidden" name="id" value="${contract.id}">

                <div class="col-md-12">
                    <label class="form-label">审批结果 <span class="required">*</span></label>
                    <div class="form-check form-check-inline">
                        <input class="form-check-input" type="radio" name="status" id="pass" value="审核通过" checked>
                        <label class="form-check-label" for="pass">审核通过</label>
                    </div>
                    <div class="form-check form-check-inline">
                        <input class="form-check-input" type="radio" name="status" id="reject" value="驳回">
                        <label class="form-check-label" for="reject">驳回</label>
                    </div>
                </div>

                <div class="col-md-12">
                    <label class="form-label">审批备注 <span class="required">*</span></label>
                    <textarea name="remark" class="form-control" rows="3" required placeholder="请输入审批意见"></textarea>
                </div>

                <div class="col-md-12">
                    <button type="submit" class="btn btn-primary">提交审批</button>
                    <a href="${pageContext.request.contextPath}/contract/" class="btn btn-secondary">返回</a>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>