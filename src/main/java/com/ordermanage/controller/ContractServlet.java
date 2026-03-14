package com.ordermanage.controller;

import com.ordermanage.entity.Contract;
import com.ordermanage.service.ContractService;
import com.ordermanage.service.ContractTypeService;
import com.ordermanage.service.CustomerService;
import com.ordermanage.service.impl.ContractServiceImpl;
import com.ordermanage.service.impl.ContractTypeServiceImpl;
import com.ordermanage.service.impl.CustomerServiceImpl;
import com.ordermanage.util.DateUtil;
import com.ordermanage.util.WebUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/contract/*")
public class ContractServlet extends HttpServlet {
    private ContractService contractService = new ContractServiceImpl();
    private ContractTypeService typeService = new ContractTypeServiceImpl();
    private CustomerService customerService = new CustomerServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        String path = req.getPathInfo() == null ? "/" : req.getPathInfo();

        switch (path) {
            case "/toAdd":
                toAdd(req, resp);
                break;
            case "/add":
                add(req, resp);
                break;
            case "/toUpdate":
                toUpdate(req, resp);
                break;
            case "/update":
                update(req, resp);
                break;
            case "/delete":
                delete(req, resp);
                break;
            case "/submit":
                submit(req, resp);
                break;
            case "/toApprove":
                toApprove(req, resp);
                break;
            case "/approve":
                approve(req, resp);
                break;
            case "/cancel":
                cancel(req, resp);
                break;
            case "/query":
                query(req, resp);
                break;
            case "/unInvoiced": // 欠票查询
                unInvoiced(req, resp);
                break;
            case "/searchContract": // 开票选择合同
                searchContract(req, resp);
                break;
            default:
                toList(req, resp);
                break;
        }
    }

    private void toAdd(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("typeList", typeService.getAllContractTypes());
        req.getRequestDispatcher("/pages/contract/add.jsp").forward(req, resp);
    }

    private void add(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Contract contract = new Contract();
        contract.setContractName(WebUtil.getParameter(req, "contractName"));
        contract.setSignDate(DateUtil.parse(WebUtil.getParameter(req, "signDate"), DateUtil.FORMAT_DATE));
        contract.setDeliveryDate(DateUtil.parse(WebUtil.getParameter(req, "deliveryDate"), DateUtil.FORMAT_DATE));
        contract.setTypeId(WebUtil.getIntParameter(req, "typeId"));
        contract.setAmount(new BigDecimal(WebUtil.getParameter(req, "amount")));
        contract.setCustomerId(WebUtil.getLongParameter(req, "customerId"));

        boolean result = contractService.addContract(contract);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/contract/");
        } else {
            WebUtil.alertAndBack(resp, "新增失败！必填项不能为空，金额需大于0");
        }
    }

    private void toUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        Contract contract = contractService.getContractById(id);
        req.setAttribute("contract", contract);
        req.setAttribute("typeList", typeService.getAllContractTypes());
        req.getRequestDispatcher("/pages/contract/update.jsp").forward(req, resp);
    }

    private void update(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Contract contract = new Contract();
        contract.setId(WebUtil.getLongParameter(req, "id"));
        contract.setContractName(WebUtil.getParameter(req, "contractName"));
        contract.setSignDate(DateUtil.parse(WebUtil.getParameter(req, "signDate"), DateUtil.FORMAT_DATE));
        contract.setDeliveryDate(DateUtil.parse(WebUtil.getParameter(req, "deliveryDate"), DateUtil.FORMAT_DATE));
        contract.setTypeId(WebUtil.getIntParameter(req, "typeId"));
        contract.setAmount(new BigDecimal(WebUtil.getParameter(req, "amount")));
        contract.setCustomerId(WebUtil.getLongParameter(req, "customerId"));

        boolean result = contractService.updateContract(contract);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/contract/");
        } else {
            WebUtil.alertAndBack(resp, "修改失败！仅新增状态可修改");
        }
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        boolean result = contractService.deleteContract(id);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/contract/");
        } else {
            WebUtil.alertAndBack(resp, "删除失败！仅新增状态可删除");
        }
    }

    private void submit(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        boolean result = contractService.submitContract(id);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/contract/");
        } else {
            WebUtil.alertAndBack(resp, "提交失败！");
        }
    }

    private void toApprove(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        Contract contract = contractService.getContractById(id);
        req.setAttribute("contract", contract);
        req.getRequestDispatcher("/pages/contract/approve.jsp").forward(req, resp);
    }

    private void approve(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        String status = WebUtil.getParameter(req, "status");
        String remark = WebUtil.getParameter(req, "remark");

        boolean result = contractService.approveContract(id, status, remark);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/contract/");
        } else {
            WebUtil.alertAndBack(resp, "审批失败！备注不能为空");
        }
    }

    private void cancel(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        boolean result = contractService.cancelContract(id);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/contract/");
        } else {
            WebUtil.alertAndBack(resp, "撤销失败！");
        }
    }

    private void query(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, Object> condition = new HashMap<>();
        condition.put("contractNo", WebUtil.getParameter(req, "contractNo"));
        condition.put("contractName", WebUtil.getParameter(req, "contractName"));
        condition.put("customerId", WebUtil.getLongParameter(req, "customerId"));
        condition.put("customerName", WebUtil.getParameter(req, "customerName"));
        condition.put("typeId", WebUtil.getIntParameter(req, "typeId"));
        condition.put("status", WebUtil.getParameter(req, "status"));
        condition.put("startDate", DateUtil.parse(WebUtil.getParameter(req, "startDate"), DateUtil.FORMAT_DATE));
        condition.put("endDate", DateUtil.parse(WebUtil.getParameter(req, "endDate"), DateUtil.FORMAT_DATE));

        List<Contract> list = contractService.queryContract(condition);
        req.setAttribute("contractList", list);
        req.setAttribute("condition", condition);
        req.setAttribute("typeList", typeService.getAllContractTypes());
        req.getRequestDispatcher("/pages/contract/list.jsp").forward(req, resp);
    }

    private void unInvoiced(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, Object> condition = new HashMap<>();
        condition.put("contractNo", WebUtil.getParameter(req, "contractNo"));
        condition.put("customerName", WebUtil.getParameter(req, "customerName"));
        condition.put("unInvoicedOnly", WebUtil.getParameter(req, "unInvoicedOnly") != null);

        List<Contract> list = contractService.queryUnInvoiced(condition);
        req.setAttribute("contractList", list);
        req.setAttribute("condition", condition);
        req.getRequestDispatcher("/pages/contract/unInvoiced.jsp").forward(req, resp);
    }

    private void searchContract(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long customerId = WebUtil.getLongParameter(req, "customerId");
        List<Contract> list = contractService.getContractByCustomerId(customerId);
        WebUtil.sendJsonResponse(resp, list);
    }

    private void toList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, Object> condition = new HashMap<>();
        List<Contract> list = contractService.queryContract(condition);
        req.setAttribute("contractList", list);
        req.setAttribute("typeList", typeService.getAllContractTypes());
        req.getRequestDispatcher("/pages/contract/list.jsp").forward(req, resp);
    }
}