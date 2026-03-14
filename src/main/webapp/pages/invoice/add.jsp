<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>新增开票</title>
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
        <div class="card-header">新增开票</div>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/invoice/add" method="post" class="row g-3" id="invoiceForm">
                <div class="col-md-6">
                    <label class="form-label">合同编号 <span class="required">*</span></label>
                    <div class="position-relative">
                        <input type="text" id="contractNoInput" class="form-control" value="${contractNo}" placeholder="输入合同编号搜索" required>
                        <input type="hidden" name="contractNo" id="contractNo" value="${contractNo}" required>
                        <div class="search-result position-absolute w-100 bg-white" id="contractSearchResult"></div>
                    </div>
                </div>
                <div class="col-md-6">
                    <label class="form-label">开票金额 <span class="required">*</span></label>
                    <input type="number" name="invoiceAmount" class="form-control" step="0.01" min="0.01" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">开票类型 <span class="required">*</span></label>
                    <select name="invoiceType" class="form-select" required>
                        <option value="">请选择</option>
                        <option value="增值税专用发票">增值税专用发票</option>
                        <option value="增值税普通发票">增值税普通发票</option>
                    </select>
                </div>
                <div class="col-md-6">
                    <label class="form-label">开票内容 <span class="required">*</span></label>
                    <input type="text" name="invoiceContent" class="form-control" placeholder="如：产品销售、技术服务等" required>
                </div>
                <div class="col-md-12">
                    <button type="submit" class="btn btn-primary">保存</button>
                    <a href="${pageContext.request.contextPath}/invoice/" class="btn btn-secondary">返回</a>
                </div>
            </form>
        </div>
    </div>
</div>

<script>
    // 合同搜索
    $('#contractNoInput').on('input', function() {
        let keyword = $(this).val().trim();
        if (keyword.length < 1) {
            $('#contractSearchResult').hide();
            return;
        }

        // 获取客户ID（如果需要）
        let customerId = 0; // 可从页面参数获取
        $.ajax({
            url: '${pageContext.request.contextPath}/contract/searchContract',
            type: 'post',
            data: {customerId: customerId, keyword: keyword},
            dataType: 'json',
            success: function(data) {
                let html = '';
                if (data.length > 0) {
                    data.forEach(item => {
                        html += '<div class="search-item" data-no="' + item.contractNo + '" data-name="' + item.contractName + '">' +
                            item.contractNo + ' - ' + item.contractName + '</div>';
                    });
                    $('#contractSearchResult').html(html).show();
                } else {
                    html = '<div class="search-item text-muted">暂无匹配合同</div>';
                    $('#contractSearchResult').html(html).show();
                }
            }
        });
    });

    // 选择合同
    $(document).on('click', '.search-item', function() {
        let no = $(this).data('no');
        let name = $(this).data('name');
        if (no) {
            $('#contractNo').val(no);
            $('#contractNoInput').val(no);
            $('#contractSearchResult').hide();
        }
    });

    // 点击空白处隐藏搜索结果
    $(document).click(function(e) {
        if (!$(e.target).closest('#contractNoInput, #contractSearchResult').length) {
            $('#contractSearchResult').hide();
        }
    });
</script>
</body>
</html>