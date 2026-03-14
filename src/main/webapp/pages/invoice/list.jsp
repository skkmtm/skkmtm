<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>开票管理</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.7.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .card { margin: 20px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        .btn-operate { margin: 0 2px; }
        .status-tag { padding: 2px 8px; border-radius: 4px; font-size: 12px; }
        .status-pending { background-color: #e9ecef; color: #6c757d; }
        .status-submit { background-color: #d4edda; color: #155724; }
        .status-cancel { background-color: #f8d7da; color: #721c24; }
    </style>
</head>
<body>
<%@ include file="../../header.jsp" %>

<div class="container">
    <!-- 操作按钮 -->
    <div class="mt-3">
        <a href="${pageContext.request.contextPath}/invoice/toAdd" class="btn btn-primary">新增开票</a>
    </div>

    <!-- 查询表单 -->
    <div class="card">
        <div class="card-header">开票查询</div>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/invoice/query" method="post" class="row g-3">
                <div class="col-md-2">
                    <input type="text" name="contractNo" class="form-control" placeholder="合同编号" value="${condition.contractNo}">
                </div>
                <div class="col-md-2">
                    <input type="text" name="customerName" class="form-control" placeholder="客户名称" value="${condition.customerName}">
                </div>
                <div class="col-md-2">
                    <select name="invoiceType" class="form-select">
                        <option value="">所有开票类型</option>
                        <option value="增值税专用发票" <c:if test="${condition.invoiceType == '增值税专用发票'}">selected</c:if>>增值税专用发票</option>
                        <option value="增值税普通发票" <c:if test="${condition.invoiceType == '增值税普通发票'}">selected</c:if>>增值税普通发票</option>
                    </select>
                </div>
                <div class="col-md-2">
                    <select name="status" class="form-select">
                        <option value="">所有状态</option>
                        <option value="待提交" <c:if test="${condition.status == '待提交'}">selected</c:if>>待提交</option>
                        <option value="已提交" <c:if test="${condition.status == '已提交'}">selected</c:if>>已提交</option>
                        <option value="已撤销" <c:if test="${condition.status == '已撤销'}">selected</c:if>>已撤销</option>
                    </select>
                </div>
                <div class="col-md-2">
                    <input type="date" name="startDate" class="form-control" placeholder="开始日期" value="${condition.startDate}">
                </div>
                <div class="col-md-2">
                    <button type="submit" class="btn btn-primary w-100">查询</button>
                </div>
            </form>
        </div>
    </div>

    <!-- 开票列表 -->
    <div class="card">
        <div class="card-header">开票记录</div>
        <div class="card-body p-0">
            <table class="table table-striped table-hover mb-0">
                <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>合同编号</th>
                    <th>合同名称</th>
                    <th>客户名称</th>
                    <th>开票金额</th>
                    <th>开票类型</th>
                    <th>开票内容</th>
                    <th>状态</th>
                    <th>操作</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${invoiceList}" var="item">
                    <tr>
                        <td>${item.id}</td>
                        <td>${item.contractNo}</td>
                        <td>${item.contractName}</td>
                        <td>${item.customerName}</td>
                        <td><fmt:formatNumber value="${item.invoiceAmount}" pattern="#,##0.00"/></td>
                        <td>${item.invoiceType}</td>
                        <td>${item.invoiceContent}</td>
                        <td>
                                    <span class="status-tag
                                        <c:if test="${item.status == '待提交'}">status-pending</c:if>
                                        <c:if test="${item.status == '已提交'}">status-submit</c:if>
                                        <c:if test="${item.status == '已撤销'}">status-cancel</c:if>">
                                            ${item.status}
                                    </span>
                        </td>
                        <td>
                            <!-- 待提交状态 -->
                            <c:if test="${item.status == '待提交'}">
                                <a href="${pageContext.request.contextPath}/invoice/toUpdate?id=${item.id}" class="btn btn-sm btn-warning btn-operate">修改</a>
                                <a href="${pageContext.request.contextPath}/invoice/delete?id=${item.id}" class="btn btn-sm btn-danger btn-operate" onclick="return confirm('确定删除吗？')">删除</a>
                                <a href="${pageContext.request.contextPath}/invoice/submit?id=${item.id}" class="btn btn-sm btn-success btn-operate">提交</a>
                            </c:if>

                            <!-- 已提交状态 -->
                            <c:if test="${item.status == '已提交'}">
                                <a href="${pageContext.request.contextPath}/invoice/cancel?id=${item.id}" class="btn btn-sm btn-secondary btn-operate" onclick="return confirm('确定撤销吗？')">撤销</a>
                            </c:if>

                            <!-- 已撤销状态 -->
                            <c:if test="${item.status == '已撤销'}">
                                <span class="text-muted">已撤销</span>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty invoiceList}">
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