<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>订单管理系统-首页</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.7.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .navbar { background-color: #0d6efd; }
        .card { margin: 20px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        .stat-card { text-align: center; padding: 20px; }
        .stat-number { font-size: 36px; font-weight: bold; color: #0d6efd; }
    </style>
</head>
<body>
<!-- 导航栏 -->
<nav class="navbar navbar-dark navbar-expand-lg">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/">订单管理系统</a>
        <div class="collapse navbar-collapse">
            <ul class="navbar-nav me-auto">
                <li class="nav-item active"><a class="nav-link" href="${pageContext.request.contextPath}/">首页</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/customer/">客户管理</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/contract/">合同管理</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/invoice/">开票管理</a></li>
                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">基础数据</a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/industry/">行业管理</a></li>
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/customerType/">客户类型管理</a></li>
                    </ul>
                </li>
            </ul>
        </div>
    </div>
</nav>

<!-- 统计卡片 -->
<div class="container">
    <div class="row">
        <div class="col-md-4">
            <div class="card stat-card">
                <div class="card-body">
                    <h5 class="card-title">已通过客户数</h5>
                    <div class="stat-number">${customerCount}</div>
                </div>
            </div>
        </div>
        <div class="col-md-4">
            <div class="card stat-card">
                <div class="card-body">
                    <h5 class="card-title">合同总数</h5>
                    <div class="stat-number">${contractCount}</div>
                </div>
            </div>
        </div>
        <div class="col-md-4">
            <div class="card stat-card">
                <div class="card-body">
                    <h5 class="card-title">开票记录数</h5>
                    <div class="stat-number">${invoiceCount}</div>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>