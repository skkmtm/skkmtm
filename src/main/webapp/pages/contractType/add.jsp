<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <title>新增合同类型</title>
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
        <div class="card-header">新增合同类型</div>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/contractType/add" method="post" class="row g-3">
                <div class="col-md-6">
                    <label class="form-label">合同类型名称 <span class="required">*</span></label>
                    <input type="text" name="typeName" class="form-control" required placeholder="如：销售合同、服务合同">
                </div>
                <div class="col-md-6">
                    <label class="form-label">编号前缀 <span class="required">*</span></label>
                    <input type="text" name="prefix" class="form-control" required placeholder="如：XS、FW（大写字母）" maxlength="2">
                </div>
                <div class="col-md-12 mt-3">
                    <button type="submit" class="btn btn-primary">保存</button>
                    <a href="${pageContext.request.contextPath}/contractType/" class="btn btn-secondary ms-2">返回</a>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>