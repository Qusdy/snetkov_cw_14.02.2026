package ru.kpfu.itis.snetkov.controller;

import ru.kpfu.itis.snetkov.service.UserService;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "Login", urlPatterns = "/login")
public class LoginServlet extends HttpServlet {
    private UserService userService;

    @Override
    public void init() throws ServletException {
        ServletContext context = getServletContext();
        userService = (UserService) context.getAttribute("userService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        req.getRequestDispatcher("/WEB-INF/login.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        if (userService.auth(username, password)) {

            HttpSession httpSession = req.getSession();
            httpSession.setAttribute("user", userService.getUser(username));

            httpSession.setMaxInactiveInterval(60 * 60);

            Cookie cookie = new Cookie("user", username);
            cookie.setMaxAge(24 * 60 * 60);

            resp.addCookie(cookie);

            resp.sendRedirect("/");
        } else {
            req.setAttribute("error", "неправильно введены данные");
            req.getRequestDispatcher("/WEB-INF/login.ftl").forward(req, resp);
        }
    }

}