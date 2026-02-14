package ru.kpfu.itis.snetkov.controller;

import ru.kpfu.itis.snetkov.entity.User;
import ru.kpfu.itis.snetkov.service.UserService;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "SignUp", urlPatterns = "/sign_up")
public class SignUpServlet extends HttpServlet {
    private UserService userService;

    @Override
    public void init() throws ServletException {
        ServletContext context = getServletContext();
        userService = (UserService) context.getAttribute("userService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        req.getRequestDispatcher("/WEB-INF/sign_up.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        if (validateUsernamePassword(username, password)
                && userService.save(new User(username, password, "USER"))) { //Проверка сохранения
            resp.sendRedirect("login");
        } else {
            resp.sendRedirect("sign_up");
        }
    }

    private boolean validateUsernamePassword(String username, String password) {
        return username.length() >= 5 && password.length() >= 5;
    }
}
