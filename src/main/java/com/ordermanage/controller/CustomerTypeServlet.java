package com.ordermanage.controller;

import com.ordermanage.entity.CustomerType;
import com.ordermanage.service.CustomerTypeService;
import com.ordermanage.service.impl.CustomerTypeServiceImpl;
import com.ordermanage.util.WebUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/customerType/*")
public class CustomerTypeServlet extends HttpServlet {
    private CustomerTypeService customerTypeService = new CustomerTypeServiceImpl();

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
            default:
                toList(req, resp);
                break;
        }
    }

    private void toAdd(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/pages/customerType/add.jsp").forward(req, resp);
    }

    private void add(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String typeName = WebUtil.getParameter(req, "typeName");
        CustomerType type = new CustomerType();
        type.setTypeName(typeName);
        boolean result = customerTypeService.addCustomerType(type);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/customerType/");
        } else {
            WebUtil.alertAndBack(resp, "新增失败！类型名称不能为空");
        }
    }

    private void toUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = WebUtil.getIntParameter(req, "id");
        CustomerType type = customerTypeService.getCustomerTypeById(id);
        req.setAttribute("type", type);
        req.getRequestDispatcher("/pages/customerType/update.jsp").forward(req, resp);
    }

    private void update(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = WebUtil.getIntParameter(req, "id");
        String typeName = WebUtil.getParameter(req, "typeName");
        CustomerType type = new CustomerType();
        type.setId(id);
        type.setTypeName(typeName);
        boolean result = customerTypeService.updateCustomerType(type);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/customerType/");
        } else {
            WebUtil.alertAndBack(resp, "修改失败！");
        }
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = WebUtil.getIntParameter(req, "id");
        boolean result = customerTypeService.deleteCustomerType(id);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/customerType/");
        } else {
            WebUtil.alertAndBack(resp, "删除失败！");
        }
    }

    private void toList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<CustomerType> list = customerTypeService.getAllCustomerTypes();
        req.setAttribute("typeList", list);
        req.getRequestDispatcher("/pages/customerType/list.jsp").forward(req, resp);
    }
}