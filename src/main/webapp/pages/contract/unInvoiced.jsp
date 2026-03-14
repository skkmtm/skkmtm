<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>欠票查询</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.7.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .card { margin: 20px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        .amount-red { color: red; font-weight: bold; }
    </style>
</head>
<body>
<%@ include file="../../header.jsp" %>

<div class="container">
    <!-- 查询表单 -->
    <div class="card">
        <div class="card-header">欠票查询</div>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/contract/unInvoiced" method="post" class="row g-3">
                <div class="col-md-3">
                    <input type="text" name="contractNo" class="form-control" placeholder="合同编号" value="${condition.contractNo}">
                </div>
                <div class="col-md-3">
                    <input type="text" name="customerName" class="form-control" placeholder="客户名称" value="${condition.customerName}">
                </div>
                <div class="col-md-3">
                    <div class="form-check align-self-end">
                        <input class="form-check-input" type="checkbox" name="unInvoicedOnly" id="unInvoicedOnly" <c:if test="${condition.unInvoicedOnly}">checked</c:if>>
                        <label class="form-check-label" for="unInvoicedOnly">仅显示有欠票的合同</label>
                    </div>
                </div>
                <div class="col-md-3">
                    <button type="submit" class="btn btn-primary w-100">查询</button>
                </div>
            </form>
        </div>
    </div>

    <!-- 欠票列表 -->
    <div class="card">
        <div class="card-header">欠票统计</div>
        <div class="card-body p-0">
            <table class="table table-striped table-hover mb-0">
                <thead class="table-light">
                <tr>
                    <th>合同编号</th>
                    <th>合同名称</th>
                    <th>客户名称</th>
                    <th>合同金额</th>
                    <th>已开票金额</th>
                    <th>未开票金额</th>
                    <th>操作</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${contractList}" var="item">
                    <tr>
                        <td>${item.contractNo}</td>
                        <td>${item.contractName}</td>
                        <td>${item.customerName}</td>
                        <td><fmt:formatNumber value="${item.amount}" pattern="#,##0.00"/></td>
                        <td><fmt:formatNumber value="${item.invoicedAmount}" pattern="#,##0.00"/></td>
                        <td class="<c:if test="${item.unInvoicedAmount > 0}">amount-red</c:if>">
                            <fmt:formatNumber value="${item.unInvoicedAmount}" pattern="#,##0.00"/>
                        </td>
                        <td>
                            <c:if test="${item.unInvoicedAmount > 0}">
                                <a href="${pageContext.request.contextPath}/invoice/toAdd?contractNo=${item.contractNo}" class="btn btn-sm btn-primary">新增开票</a>
                            </c:if>
                            <c:if test="${item.unInvoicedAmount <= 0}">
                                <span class="text-muted">无欠票</span>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty contractList}">
                    <tr>
                        <td colspan="7" class="text-center text-muted">暂无数据</td>
                    </tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>