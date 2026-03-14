<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>修改行业</title>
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
        <div class="card-header">修改行业</div>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/industry/update" method="post" class="row g-3">
                <input type="hidden" name="id" value="${industry.id}">
                <div class="col-md-12">
                    <label class="form-label">行业名称 <span class="required">*</span></label>
                    <input type="text" name="industryName" class="form-control" value="${industry.industryName}" required placeholder="请输入行业名称">
                </div>
                <div class="col-md-12 mt-3">
                    <button type="submit" class="btn btn-primary">保存修改</button>
                    <a href="${pageContext.request.contextPath}/industry/" class="btn btn-secondary ms-2">返回</a>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>