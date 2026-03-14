package com.ordermanage.controller;

import com.ordermanage.service.CustomerService;
import com.ordermanage.service.ContractService;
import com.ordermanage.service.InvoiceService;
import com.ordermanage.service.impl.CustomerServiceImpl;
import com.ordermanage.service.impl.ContractServiceImpl;
import com.ordermanage.service.impl.InvoiceServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/")
public class IndexServlet extends HttpServlet {
    private CustomerService customerService = new CustomerServiceImpl();
    private ContractService contractService = new ContractServiceImpl();
    private InvoiceService invoiceService = new InvoiceServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, Object> condition = new HashMap<>();
        int customerCount = customerService.countCustomerByStatus("通过");
        int contractCount = contractService.queryContract(condition).size();
        int invoiceCount = invoiceService.queryInvoice(condition).size();

        // 打印日志，确认数值是否正确获取到了
        System.out.println("customerCount: " + customerCount);
        System.out.println("contractCount: " + contractCount);
        System.out.println("invoiceCount: " + invoiceCount);

        req.setAttribute("customerCount", customerCount);
        req.setAttribute("contractCount", contractCount);
        req.setAttribute("invoiceCount", invoiceCount);

        // 确保转发路径正确，JSP 文件在 /pages/ 目录下
        req.getRequestDispatcher("/pages/index.jsp").forward(req, resp);
    }
}