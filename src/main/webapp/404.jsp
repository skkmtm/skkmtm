<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <title>页面不存在</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .error-container { text-align: center; padding: 50px 0; }
        .error-code { font-size: 80px; font-weight: bold; color: #dc3545; }
        .error-msg { font-size: 20px; margin: 20px 0; }
    </style>
</head>
<body>
<%@ include file="header.jsp" %>
<div class="container">
    <div class="error-container">
        <div class="error-code">404</div>
        <div class="error-msg">抱歉，您访问的页面不存在</div>
        <a href="${pageContext.request.contextPath}/" class="btn btn-primary">返回首页</a>
    </div>
</div>
<%@ include file="footer.jsp" %>
</body>
</html>