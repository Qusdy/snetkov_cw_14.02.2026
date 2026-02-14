package ru.kpfu.itis.snetkov.controller;

import ru.kpfu.itis.snetkov.dto.UserDto;
import ru.kpfu.itis.snetkov.service.UserService;


import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private UserService userService;

    @Override
    public void init() throws ServletException {
        ServletContext context = getServletContext();
        userService = (UserService) context.getAttribute("userService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("users", userService.getUsers());
        req.setAttribute("current_user", ((UserDto)req.getSession().getAttribute("user")).getId());
        req.getRequestDispatcher("/WEB-INF/admin.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String userId = req.getParameter("userId");
        String isModerator = req.getParameter("isModerator");

        try {
            Long id = Long.parseLong(userId);
            boolean moderator = Boolean.parseBoolean(isModerator);

            userService.changeRole(id, moderator ? "MODERATOR" : "USER");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        userService.delete(Long.valueOf(req.getParameter("id")));
    }
}
