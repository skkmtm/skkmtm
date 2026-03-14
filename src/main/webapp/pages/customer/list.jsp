<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>客户管理</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.7.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .card { margin: 20px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        .btn-operate { margin: 0 2px; }
        .status-tag { padding: 2px 8px; border-radius: 4px; font-size: 12px; }
        .status-new { background-color: #e9ecef; color: #6c757d; }
        .status-submit { background-color: #fff3cd; color: #856404; }
        .status-pass { background-color: #d4edda; color: #155724; }
        .status-reject { background-color: #f8d7da; color: #721c24; }
    </style>
</head>
<body>
<%@ include file="../../header.jsp" %>

<div class="container">
    <!-- 操作按钮 -->
    <div class="mt-3">
        <a href="${pageContext.request.contextPath}/customer/toAdd" class="btn btn-primary">新增客户</a>
    </div>

    <!-- 查询表单 -->
    <div class="card">
        <div class="card-header">客户查询</div>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/customer/query" method="post" class="row g-3">
                <div class="col-md-2">
                    <input type="text" name="customerName" class="form-control" placeholder="客户名称" value="${condition.customerName}">
                </div>
                <div class="col-md-2">
                    <input type="text" name="customerShort" class="form-control" placeholder="客户简称" value="${condition.customerShort}">
                </div>
                <div class="col-md-2">
                    <select name="industryId" class="form-select">
                        <option value="0">请选择行业</option>
                        <c:forEach items="${industryList}" var="item">
                            <option value="${item.id}" <c:if test="${condition.industryId == item.id}">selected</c:if>>${item.industryName}</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-2">
                    <select name="typeId" class="form-select">
                        <option value="0">请选择客户类型</option>
                        <c:forEach items="${typeList}" var="item">
                            <option value="${item.id}" <c:if test="${condition.typeId == item.id}">selected</c:if>>${item.typeName}</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-2">
                    <select name="status" class="form-select">
                        <option value="">所有状态</option>
                        <option value="新增" <c:if test="${condition.status == '新增'}">selected</c:if>>新增</option>
                        <option value="提交" <c:if test="${condition.status == '提交'}">selected</c:if>>提交</option>
                        <option value="通过" <c:if test="${condition.status == '通过'}">selected</c:if>>通过</option>
                        <option value="驳回" <c:if test="${condition.status == '驳回'}">selected</c:if>>驳回</option>
                    </select>
                </div>
                <div class="col-md-2">
                    <button type="submit" class="btn btn-primary w-100">查询</button>
                </div>
            </form>
        </div>
    </div>

    <!-- 客户列表 -->
    <div class="card">
        <div class="card-header">客户列表</div>
        <div class="card-body p-0">
            <table class="table table-striped table-hover mb-0">
                <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>客户名称</th>
                    <th>客户简称</th>
                    <th>行业</th>
                    <th>客户类型</th>
                    <th>联系人</th>
                    <th>手机号</th>
                    <th>状态</th>
                    <th>操作</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${customerList}" var="item">
                    <tr>
                        <td>${item.id}</td>
                        <td>${item.customerName}</td>
                        <td>${item.customerShort}</td>
                        <td>${item.industryName}</td>
                        <td>${item.typeName}</td>
                        <td>${item.linkman}</td>
                        <td>${item.phone}</td>
                        <td>
                                    <span class="status-tag
                                        <c:if test="${item.status == '新增'}">status-new</c:if>
                                        <c:if test="${item.status == '提交'}">status-submit</c:if>
                                        <c:if test="${item.status == '通过'}">status-pass</c:if>
                                        <c:if test="${item.status == '驳回'}">status-reject</c:if>">
                                            ${item.status}
                                    </span>
                        </td>
                        <td>
                            <!-- 新增状态 -->
                            <c:if test="${item.status == '新增'}">
                                <a href="${pageContext.request.contextPath}/customer/toUpdate?id=${item.id}" class="btn btn-sm btn-warning btn-operate">修改</a>
                                <a href="${pageContext.request.contextPath}/customer/delete?id=${item.id}" class="btn btn-sm btn-danger btn-operate" onclick="return confirm('确定删除吗？')">删除</a>
                                <a href="${pageContext.request.contextPath}/customer/submit?id=${item.id}" class="btn btn-sm btn-info btn-operate">提交</a>
                            </c:if>

                            <!-- 提交状态 -->
                            <c:if test="${item.status == '提交'}">
                                <a href="${pageContext.request.contextPath}/customer/cancel?id=${item.id}" class="btn btn-sm btn-secondary btn-operate">撤销</a>
                                <a href="${pageContext.request.contextPath}/customer/toApprove?id=${item.id}" class="btn btn-sm btn-success btn-operate">审批</a>
                            </c:if>

                            <!-- 通过状态 -->
                            <c:if test="${item.status == '通过'}">
                                <span class="text-muted">已通过</span>
                            </c:if>

                            <!-- 驳回状态 -->
                            <c:if test="${item.status == '驳回'}">
                                <a href="${pageContext.request.contextPath}/customer/toUpdate?id=${item.id}" class="btn btn-sm btn-warning btn-operate">修改</a>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty customerList}">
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