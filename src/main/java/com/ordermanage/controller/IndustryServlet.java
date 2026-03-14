package com.ordermanage.controller;

import com.ordermanage.entity.Industry;
import com.ordermanage.service.IndustryService;
import com.ordermanage.service.impl.IndustryServiceImpl;
import com.ordermanage.util.WebUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/industry/*")
public class IndustryServlet extends HttpServlet {
    private IndustryService industryService = new IndustryServiceImpl();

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
        req.getRequestDispatcher("/pages/industry/add.jsp").forward(req, resp);
    }

    private void add(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String industryName = WebUtil.getParameter(req, "industryName");
        Industry industry = new Industry();
        industry.setIndustryName(industryName);
        boolean result = industryService.addIndustry(industry);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/industry/");
        } else {
            WebUtil.alertAndBack(resp, "新增失败！行业名称不能为空");
        }
    }

    private void toUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = WebUtil.getIntParameter(req, "id");
        Industry industry = industryService.getIndustryById(id);
        req.setAttribute("industry", industry);
        req.getRequestDispatcher("/pages/industry/update.jsp").forward(req, resp);
    }

    private void update(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = WebUtil.getIntParameter(req, "id");
        String industryName = WebUtil.getParameter(req, "industryName");
        Industry industry = new Industry();
        industry.setId(id);
        industry.setIndustryName(industryName);
        boolean result = industryService.updateIndustry(industry);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/industry/");
        } else {
            WebUtil.alertAndBack(resp, "修改失败！");
        }
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = WebUtil.getIntParameter(req, "id");
        boolean result = industryService.deleteIndustry(id);
        if (result) {
            resp.sendRedirect(req.getContextPath() + "/industry/");
        } else {
            WebUtil.alertAndBack(resp, "删除失败！");
        }
    }

    private void toList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Industry> list = industryService.getAllIndustries();
        req.setAttribute("industryList", list);
        req.getRequestDispatcher("/pages/industry/list.jsp").forward(req, resp);
    }
}