package com.ordermanage.controller;

import com.ordermanage.entity.Customer;
import com.ordermanage.service.CustomerService;
import com.ordermanage.service.IndustryService;
import com.ordermanage.service.CustomerTypeService;
import com.ordermanage.service.impl.CustomerServiceImpl;
import com.ordermanage.service.impl.IndustryServiceImpl;
import com.ordermanage.service.impl.CustomerTypeServiceImpl;
import com.ordermanage.util.JacksonUtil;
import com.ordermanage.util.WebUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/customer/*")
public class CustomerServlet extends HttpServlet {
    private CustomerService customerService = new CustomerServiceImpl();
    private IndustryService industryService = new IndustryServiceImpl();
    private CustomerTypeService typeService = new CustomerTypeServiceImpl();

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
            case "/toApprove":
                toApprove(req, resp);
                break;
            case "/approve":
                approve(req, resp);
                break;
            case "/query":
                query(req, resp);
                break;
            case "/api/query":
                apiQuery(req, resp);
                break;
            case "/search": // 合同选择客户
                searchCustomer(req, resp);
                break;
            default:
                toList(req, resp);
                break;
        }
    }

    // 跳转到新增页面
    private void toAdd(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("industryList", industryService.getAllIndustries());
        req.setAttribute("typeList", typeService.getAllCustomerTypes());
        req.getRequestDispatcher("/pages/customer/add.jsp").forward(req, resp);
    }

    // 新增客户
    private void add(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Customer customer = new Customer();
        customer.setCustomerName(WebUtil.getParameter(req, "customerName"));
        customer.setCustomerShort(WebUtil.getParameter(req, "customerShort"));
        customer.setIndustryId(WebUtil.getIntParameter(req, "industryId"));
        customer.setTypeId(WebUtil.getIntParameter(req, "typeId"));
        customer.setLinkman(WebUtil.getParameter(req, "linkman"));
        customer.setPhone(WebUtil.getParameter(req, "phone"));
        customer.setAddress(WebUtil.getParameter(req, "address"));

        boolean result = customerService.addCustomer(customer);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/customer/");
        } else {
            WebUtil.alertAndBack(resp, "新增失败！必填项不能为空，手机号格式需正确");
        }
    }

    // 跳转到修改页面
    private void toUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        Customer customer = customerService.getCustomerById(id);
        req.setAttribute("customer", customer);
        req.setAttribute("industryList", industryService.getAllIndustries());
        req.setAttribute("typeList", typeService.getAllCustomerTypes());
        req.getRequestDispatcher("/pages/customer/update.jsp").forward(req, resp);
    }

    // 修改客户
    private void update(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Customer customer = new Customer();
        customer.setId(WebUtil.getLongParameter(req, "id"));
        customer.setCustomerName(WebUtil.getParameter(req, "customerName"));
        customer.setCustomerShort(WebUtil.getParameter(req, "customerShort"));
        customer.setIndustryId(WebUtil.getIntParameter(req, "industryId"));
        customer.setTypeId(WebUtil.getIntParameter(req, "typeId"));
        customer.setLinkman(WebUtil.getParameter(req, "linkman"));
        customer.setPhone(WebUtil.getParameter(req, "phone"));
        customer.setAddress(WebUtil.getParameter(req, "address"));

        boolean result = customerService.updateCustomer(customer);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/customer/");
        } else {
            WebUtil.alertAndBack(resp, "修改失败！仅新增状态可修改");
        }
    }

    // 删除客户
    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        boolean result = customerService.deleteCustomer(id);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/customer/");
        } else {
            WebUtil.alertAndBack(resp, "删除失败！仅新增状态可删除");
        }
    }

    // 提交客户
    private void submit(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        boolean result = customerService.submitCustomer(id);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/customer/");
        } else {
            WebUtil.alertAndBack(resp, "提交失败！");
        }
    }

    // 撤销客户
    private void cancel(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        boolean result = customerService.cancelCustomer(id);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/customer/");
        } else {
            WebUtil.alertAndBack(resp, "撤销失败！");
        }
    }

    // 跳转到审批页面
    private void toApprove(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        Customer customer = customerService.getCustomerById(id);
        req.setAttribute("customer", customer);
        req.getRequestDispatcher("/pages/customer/approve.jsp").forward(req, resp);
    }

    // 审批客户
    private void approve(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = WebUtil.getLongParameter(req, "id");
        String status = WebUtil.getParameter(req, "status");
        String remark = WebUtil.getParameter(req, "remark");

        boolean result = customerService.approveCustomer(id, status, remark);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/customer/");
        } else {
            WebUtil.alertAndBack(resp, "审批失败！备注不能为空");
        }
    }

    // 多条件查询
    private void query(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, Object> condition = new HashMap<>();
        condition.put("customerName", WebUtil.getParameter(req, "customerName"));
        condition.put("customerShort", WebUtil.getParameter(req, "customerShort"));
        condition.put("industryId", WebUtil.getIntParameter(req, "industryId"));
        condition.put("typeId", WebUtil.getIntParameter(req, "typeId"));
        condition.put("linkman", WebUtil.getParameter(req, "linkman"));
        condition.put("phone", WebUtil.getParameter(req, "phone"));
        condition.put("status", WebUtil.getParameter(req, "status"));

        List<Customer> list = customerService.queryCustomer(condition);
        req.setAttribute("customerList", list);
        req.setAttribute("condition", condition);
        req.setAttribute("industryList", industryService.getAllIndustries());
        req.setAttribute("typeList", typeService.getAllCustomerTypes());
        req.getRequestDispatcher("/pages/customer/list.jsp").forward(req, resp);
    }

    // 手机端API查询
    private void apiQuery(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Map<String, Object> condition = new HashMap<>();
        condition.put("customerName", WebUtil.getParameter(req, "customerName"));
        condition.put("status", "通过");

        List<Customer> list = customerService.queryCustomer(condition);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("msg", "success");
        result.put("data", list);
        WebUtil.sendJsonResponse(resp, result);
    }

    // 合同选择客户（模糊查询）
    private void searchCustomer(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name = WebUtil.getParameter(req, "name");
        List<Customer> list = customerService.getCustomerByNameLike(name);
        WebUtil.sendJsonResponse(resp, list);
    }

    // 客户列表
    private void toList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, Object> condition = new HashMap<>();
        List<Customer> list = customerService.queryCustomer(condition);
        req.setAttribute("customerList", list);
        req.setAttribute("industryList", industryService.getAllIndustries());
        req.setAttribute("typeList", typeService.getAllCustomerTypes());
        req.getRequestDispatcher("/pages/customer/list.jsp").forward(req, resp);
    }
}