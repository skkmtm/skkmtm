<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>修改合同</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.7.0/dist/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .card { margin: 20px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        .required { color: red; }
        .search-result { max-height: 200px; overflow-y: auto; border: 1px solid #ced4da; border-top: none; display: none; }
        .search-item { padding: 8px; cursor: pointer; }
        .search-item:hover { background-color: #e9ecef; }
    </style>
</head>
<body>
<%@ include file="../../header.jsp" %>

<div class="container">
    <div class="card">
        <div class="card-header">修改合同</div>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/contract/update" method="post" class="row g-3" id="contractForm">
                <input type="hidden" name="id" value="${contract.id}">

                <div class="col-md-6">
                    <label class="form-label">合同编号</label>
                    <input type="text" class="form-control" value="${contract.contractNo}" disabled>
                </div>
                <div class="col-md-6">
                    <label class="form-label">合同名称 <span class="required">*</span></label>
                    <input type="text" name="contractName" class="form-control" value="${contract.contractName}" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">合同类型 <span class="required">*</span></label>
                    <select name="typeId" class="form-select" required>
                        <option value="">请选择</option>
                        <c:forEach items="${typeList}" var="item">
                            <option value="${item.id}" <c:if test="${contract.typeId == item.id}">selected</c:if>>${item.typeName} (${item.prefix})</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-6">
                    <label class="form-label">客户名称 <span class="required">*</span></label>
                    <div class="position-relative">
                        <input type="text" id="customerNameInput" class="form-control" value="${contract.customerName}" placeholder="输入客户名称搜索" required>
                        <input type="hidden" name="customerId" id="customerId" value="${contract.customerId}" required>
                        <div class="search-result position-absolute w-100 bg-white" id="customerSearchResult"></div>
                    </div>
                </div>
                <div class="col-md-6">
                    <label class="form-label">合同金额 <span class="required">*</span></label>
                    <input type="number" name="amount" class="form-control" step="0.01" min="0.01" value="${contract.amount}" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">签约日期 <span class="required">*</span></label>
                    <input type="date" name="signDate" class="form-control" value="<fmt:formatDate value="${contract.signDate}" pattern="yyyy-MM-dd"/>" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">交付日期 <span class="required">*</span></label>
                    <input type="date" name="deliveryDate" class="form-control" value="<fmt:formatDate value="${contract.deliveryDate}" pattern="yyyy-MM-dd"/>" required>
                </div>
                <div class="col-md-12">
                    <button type="submit" class="btn btn-primary">保存</button>
                    <a href="${pageContext.request.contextPath}/contract/" class="btn btn-secondary">返回</a>
                </div>
            </form>
        </div>
    </div>
</div>

<script>
    // 客户搜索
    $('#customerNameInput').on('input', function() {
        let name = $(this).val().trim();
        if (name.length < 1) {
            $('#customerSearchResult').hide();
            return;
        }

        $.ajax({
            url: '${pageContext.request.contextPath}/customer/search',
            type: 'post',
            data: {name: name},
            dataType: 'json',
            success: function(data) {
                let html = '';
                if (data.length > 0) {
                    data.forEach(item => {
                        html += '<div class="search-item" data-id="' + item.id + '" data-name="' + item.customerName + '">' +
                            item.customerName + ' (' + item.customerShort + ')</div>';
                    });
                    $('#customerSearchResult').html(html).show();
                } else {
                    html = '<div class="search-item text-muted">暂无匹配客户</div>';
                    $('#customerSearchResult').html(html).show();
                }
            }
        });
    });

    // 选择客户
    $(document).on('click', '.search-item', function() {
        let id = $(this).data('id');
        let name = $(this).data('name');
        if (id) {
            $('#customerId').val(id);
            $('#customerNameInput').val(name);
            $('#customerSearchResult').hide();
        }
    });

    // 点击空白处隐藏搜索结果
    $(document).click(function(e) {
        if (!$(e.target).closest('#customerNameInput, #customerSearchResult').length) {
            $('#customerSearchResult').hide();
        }
    });
</script>
</body>
</html>