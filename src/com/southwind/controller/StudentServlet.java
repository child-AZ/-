package com.southwind.controller;

import com.southwind.entity.Student;
import com.southwind.service.DormitoryService;
import com.southwind.service.StudentService;
import com.southwind.service.impl.DormitoryServiceImpl;
import com.southwind.service.impl.StudentServiceImpl;
import net.sf.json.JSONArray;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 学生相关的请求入口，负责处理列表、搜索、保存、更新、删除与按宿舍查询等操作。
 * 路由路径：/student（参见 @WebServlet 注解）。
 */
@WebServlet("/student")
public class StudentServlet extends HttpServlet {

    private StudentService studentService = new StudentServiceImpl();
    private DormitoryService dormitoryService = new DormitoryServiceImpl();

    /**
     * 统一将 GET 委托给 POST 处理，便于在一个分发方法中维护所有分支逻辑。
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doPost(req, resp);
    }

    /**
     * 根据 method 参数分发到不同的学生业务分支。
     * 支持的 method：list、search、save、update、delete、findByDormitoryId。
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String method = req.getParameter("method");
        switch (method){
            case "list":
                // 学生列表 + 可入住宿舍列表，转发到学生管理页
                req.setAttribute("list", this.studentService.list());
                req.setAttribute("dormitoryList", this.dormitoryService.availableList());
                req.getRequestDispatcher("studentmanager.jsp").forward(req, resp);
                break;
            case "search":
                // 按 key/value 模糊查询学生，转发到学生管理页
                String key = req.getParameter("key");
                String value = req.getParameter("value");
                req.setAttribute("list", this.studentService.search(key, value));
                req.setAttribute("dormitoryList", this.dormitoryService.availableList());
                req.getRequestDispatcher("studentmanager.jsp").forward(req, resp);
                break;
            case "save":
                // 新增学生，完成后重定向回列表
                String dormitoryIdStr = req.getParameter("dormitoryId");
                Integer dormitoryId = Integer.parseInt(dormitoryIdStr);
                String number = req.getParameter("number");
                String name = req.getParameter("name");
                String gender = req.getParameter("gender");
                this.studentService.save(new Student(number, name, gender, dormitoryId));
                resp.sendRedirect(req.getContextPath()+"/student?method=list");
                break;
            case "update":
                // 更新学生信息，若宿舍变更则由服务层处理床位数修正等逻辑
                String idStr = req.getParameter("id");
                Integer id = Integer.parseInt(idStr);
                dormitoryIdStr = req.getParameter("dormitoryId");
                dormitoryId = Integer.parseInt(dormitoryIdStr);
                number = req.getParameter("number"); 
                name = req.getParameter("name");
                gender = req.getParameter("gender");
                String oldDormitoryIdStr = req.getParameter("oldDormitoryId");
                Integer oldDormitoryId = Integer.parseInt(oldDormitoryIdStr);
                this.studentService.update(new Student(id, number, name, gender, dormitoryId),oldDormitoryId);
                resp.sendRedirect(req.getContextPath()+"/student?method=list");
                break;
            case "delete":
                // 删除学生，服务层会同步修正宿舍可用床位数
                idStr = req.getParameter("id");
                id = Integer.parseInt(idStr);
                dormitoryIdStr = req.getParameter("dormitoryId");
                dormitoryId = Integer.parseInt(dormitoryIdStr);
                this.studentService.delete(id, dormitoryId);
                resp.sendRedirect(req.getContextPath()+"/student?method=list");
                break;
            case "findByDormitoryId":
                // 按宿舍 ID 查询学生（一般仅返回 id、name），以 JSON 输出给前端联动下拉使用
                dormitoryIdStr = req.getParameter("dormitoryId");
                dormitoryId = Integer.parseInt(dormitoryIdStr);
                List<Student> studentList = this.studentService.findByDormitoryId(dormitoryId);
                JSONArray jsonArray = JSONArray.fromObject(studentList);
                resp.setContentType("text/json;charset=UTF-8");
                resp.getWriter().write(jsonArray.toString());
                break;
        }
    }
}
