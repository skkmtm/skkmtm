<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>合同管理</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.7.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .card { margin: 20px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        .btn-operate { margin: 0 2px; }
        .status-tag { padding: 2px 8px; border-radius: 4px; font-size: 12px; }
        .status-new { background-color: #e9ecef; color: #6c757d; }
        .status-pending { background-color: #fff3cd; color: #856404; }
        .status-pass { background-color: #d4edda; color: #155724; }
        .status-reject { background-color: #f8d7da; color: #721c24; }
    </style>
</head>
<body>
<%@ include file="../../header.jsp" %>

<div class="container">
    <!-- 操作按钮 -->
    <div class="mt-3">
        <a href="${pageContext.request.contextPath}/contract/toAdd" class="btn btn-primary">新增合同</a>
        <a href="${pageContext.request.contextPath}/contract/unInvoiced" class="btn btn-info">欠票查询</a>
    </div>

    <!-- 查询表单 -->
    <div class="card">
        <div class="card-header">合同查询</div>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/contract/query" method="post" class="row g-3">
                <div class="col-md-2">
                    <input type="text" name="contractNo" class="form-control" placeholder="合同编号" value="${condition.contractNo}">
                </div>
                <div class="col-md-2">
                    <input type="text" name="contractName" class="form-control" placeholder="合同名称" value="${condition.contractName}">
                </div>
                <div class="col-md-2">
                    <input type="text" name="customerName" class="form-control" placeholder="客户名称" value="${condition.customerName}">
                </div>
                <div class="col-md-2">
                    <select name="typeId" class="form-select">
                        <option value="0">请选择合同类型</option>
                        <c:forEach items="${typeList}" var="item">
                            <option value="${item.id}" <c:if test="${condition.typeId == item.id}">selected</c:if>>${item.typeName}</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-2">
                    <select name="status" class="form-select">
                        <option value="">所有状态</option>
                        <option value="新增" <c:if test="${condition.status == '新增'}">selected</c:if>>新增</option>
                        <option value="待审核" <c:if test="${condition.status == '待审核'}">selected</c:if>>待审核</option>
                        <option value="审核通过" <c:if test="${condition.status == '审核通过'}">selected</c:if>>审核通过</option>
                        <option value="驳回" <c:if test="${condition.status == '驳回'}">selected</c:if>>驳回</option>
                    </select>
                </div>
                <div class="col-md-2">
                    <button type="submit" class="btn btn-primary w-100">查询</button>
                </div>
            </form>
        </div>
    </div>

    <!-- 合同列表 -->
    <div class="card">
        <div class="card-header">合同列表</div>
        <div class="card-body p-0">
            <table class="table table-striped table-hover mb-0">
                <thead class="table-light">
                <tr>
                    <th>合同编号</th>
                    <th>合同名称</th>
                    <th>客户名称</th>
                    <th>合同类型</th>
                    <th>签约日期</th>
                    <th>交付日期</th>
                    <th>合同金额</th>
                    <th>状态</th>
                    <th>操作</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${contractList}" var="item">
                    <tr>
                        <td>${item.contractNo}</td>
                        <td>${item.contractName}</td>
                        <td>${item.customerName}</td>
                        <td>${item.typeName}</td>
                        <td><fmt:formatDate value="${item.signDate}" pattern="yyyy-MM-dd"/></td>
                        <td><fmt:formatDate value="${item.deliveryDate}" pattern="yyyy-MM-dd"/></td>
                        <td><fmt:formatNumber value="${item.amount}" pattern="#,##0.00"/></td>
                        <td>
                                    <span class="status-tag
                                        <c:if test="${item.status == '新增'}">status-new</c:if>
                                        <c:if test="${item.status == '待审核'}">status-pending</c:if>
                                        <c:if test="${item.status == '审核通过'}">status-pass</c:if>
                                        <c:if test="${item.status == '驳回'}">status-reject</c:if>">
                                            ${item.status}
                                    </span>
                        </td>
                        <td>
                            <!-- 新增状态 -->
                            <c:if test="${item.status == '新增'}">
                                <a href="${pageContext.request.contextPath}/contract/toUpdate?id=${item.id}" class="btn btn-sm btn-warning btn-operate">修改</a>
                                <a href="${pageContext.request.contextPath}/contract/delete?id=${item.id}" class="btn btn-sm btn-danger btn-operate" onclick="return confirm('确定删除吗？')">删除</a>
                                <a href="${pageContext.request.contextPath}/contract/submit?id=${item.id}" class="btn btn-sm btn-info btn-operate">提交</a>
                            </c:if>

                            <!-- 待审核状态 -->
                            <c:if test="${item.status == '待审核'}">
                                <a href="${pageContext.request.contextPath}/contract/cancel?id=${item.id}" class="btn btn-sm btn-secondary btn-operate">撤销</a>
                                <a href="${pageContext.request.contextPath}/contract/toApprove?id=${item.id}" class="btn btn-sm btn-success btn-operate">审批</a>
                            </c:if>

                            <!-- 审核通过状态 -->
                            <c:if test="${item.status == '审核通过'}">
                                <a href="${pageContext.request.contextPath}/invoice/toAdd?contractNo=${item.contractNo}" class="btn btn-sm btn-primary btn-operate">新增开票</a>
                            </c:if>

                            <!-- 驳回状态 -->
                            <c:if test="${item.status == '驳回'}">
                                <a href="${pageContext.request.contextPath}/contract/toUpdate?id=${item.id}" class="btn btn-sm btn-warning btn-operate">修改</a>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty contractList}">
                    <tr>
                        <td colspan="9" class="text-center text-muted">暂无数据</td>
                    </tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>