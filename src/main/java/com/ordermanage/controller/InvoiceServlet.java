package com.ordermanage.controller;

import com.ordermanage.entity.Invoice;
import com.ordermanage.service.InvoiceService;
import com.ordermanage.service.impl.InvoiceServiceImpl;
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

@WebServlet("/invoice/*")
public class InvoiceServlet extends HttpServlet {
    private InvoiceService invoiceService = new InvoiceServiceImpl();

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
            case "/cancel":
                cancel(req, resp);
                break;
            case "/query":
                query(req, resp);
                break;
            default:
                toList(req, resp);
                break;
        }
    }

    private void toAdd(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String contractNo = WebUtil.getParameter(req, "contractNo");
        req.setAttribute("contractNo", contractNo);
        req.getRequestDispatcher("/pages/invoice/add.jsp").forward(req, resp);
    }

    private void add(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Invoice invoice = new Invoice();
        invoice.setContractNo(WebUtil.getParameter(req, "contractNo"));
        invoice.setInvoiceAmount(new BigDecimal(WebUtil.getParameter(req, "invoiceAmount")));
        invoice.setInvoiceType(WebUtil.getParameter(req, "invoiceType"));
        invoice.setInvoiceContent(WebUtil.getParameter(req, "invoiceContent"));

        boolean result = invoiceService.addInvoice(invoice);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/invoice/");
        } else {
            WebUtil.alertAndBack(resp, "新增失败！开票金额不能超过剩余可开票金额");
        }
    }

    private void toUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        Invoice invoice = invoiceService.getInvoiceById(id);
        req.setAttribute("invoice", invoice);
        req.getRequestDispatcher("/pages/invoice/update.jsp").forward(req, resp);
    }

    private void update(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Invoice invoice = new Invoice();
        invoice.setId(WebUtil.getLongParameter(req, "id"));
        invoice.setContractNo(WebUtil.getParameter(req, "contractNo"));
        invoice.setInvoiceAmount(new BigDecimal(WebUtil.getParameter(req, "invoiceAmount")));
        invoice.setInvoiceType(WebUtil.getParameter(req, "invoiceType"));
        invoice.setInvoiceContent(WebUtil.getParameter(req, "invoiceContent"));

        boolean result = invoiceService.updateInvoice(invoice);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/invoice/");
        } else {
            WebUtil.alertAndBack(resp, "修改失败！仅待提交状态可修改");
        }
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        boolean result = invoiceService.deleteInvoice(id);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/invoice/");
        } else {
            WebUtil.alertAndBack(resp, "删除失败！仅待提交状态可删除");
        }
    }

    private void submit(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        boolean result = invoiceService.submitInvoice(id);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/invoice/");
        } else {
            WebUtil.alertAndBack(resp, "提交失败！");
        }
    }

    private void cancel(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        boolean result = invoiceService.cancelInvoice(id);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/invoice/");
        } else {
            WebUtil.alertAndBack(resp, "撤销失败！");
        }
    }

    private void query(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, Object> condition = new HashMap<>();
        condition.put("contractNo", WebUtil.getParameter(req, "contractNo"));
        condition.put("customerName", WebUtil.getParameter(req, "customerName"));
        condition.put("invoiceType", WebUtil.getParameter(req, "invoiceType"));
        condition.put("status", WebUtil.getParameter(req, "status"));
        condition.put("startDate", WebUtil.getParameter(req, "startDate"));
        condition.put("endDate", WebUtil.getParameter(req, "endDate"));

        List<Invoice> list = invoiceService.queryInvoice(condition);
        req.setAttribute("invoiceList", list);
        req.setAttribute("condition", condition);
        req.getRequestDispatcher("/pages/invoice/list.jsp").forward(req, resp);
    }

    private void toList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, Object> condition = new HashMap<>();
        List<Invoice> list = invoiceService.queryInvoice(condition);
        req.setAttribute("invoiceList", list);
        req.getRequestDispatcher("/pages/invoice/list.jsp").forward(req, resp);
    }
}