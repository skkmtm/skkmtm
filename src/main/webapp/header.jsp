<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<nav class="navbar navbar-dark navbar-expand-lg" style="background-color: #0d6efd;">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/">订单管理系统</a>
        <div class="collapse navbar-collapse">
            <ul class="navbar-nav me-auto">
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/">首页</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/customer/">客户管理</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/contract/">合同管理</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/invoice/">开票管理</a></li>
            </ul>
        </div>
    </div>
</nav>