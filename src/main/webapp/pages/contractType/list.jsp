<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>合同类型管理</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.7.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .card { margin: 20px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        .btn-operate { margin: 0 2px; }
    </style>
</head>
<body>
<%@ include file="../../header.jsp" %>

<div class="container">
    <div class="mt-3">
        <a href="${pageContext.request.contextPath}/contractType/toAdd" class="btn btn-primary">新增合同类型</a>
    </div>

    <div class="card mt-3">
        <div class="card-header">合同类型列表</div>
        <div class="card-body p-0">
            <table class="table table-striped table-hover mb-0">
                <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>合同类型名称</th>
                    <th>编号前缀</th>
                    <th>操作</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${typeList}" var="item">
                    <tr>
                        <td>${item.id}</td>
                        <td>${item.typeName}</td>
                        <td>${item.prefix}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/contractType/toUpdate?id=${item.id}" class="btn btn-sm btn-warning btn-operate">修改</a>
                            <a href="${pageContext.request.contextPath}/contractType/delete?id=${item.id}" class="btn btn-sm btn-danger btn-operate" onclick="return confirm('确定删除该合同类型吗？')">删除</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty typeList}">
                    <tr>
                        <td colspan="4" class="text-center text-muted">暂无合同类型数据</td>
                    </tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>