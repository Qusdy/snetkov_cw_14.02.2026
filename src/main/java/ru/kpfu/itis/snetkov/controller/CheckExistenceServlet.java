package ru.kpfu.itis.snetkov.controller;

import ru.kpfu.itis.snetkov.dto.PlantInfoDto;
import ru.kpfu.itis.snetkov.dto.UserDto;
import ru.kpfu.itis.snetkov.service.PlantService;
import ru.kpfu.itis.snetkov.service.UserService;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "/check_existence")
public class CheckExistenceServlet extends HttpServlet {
    private UserService userService;
    private PlantService plantService;

    @Override
    public void init() throws ServletException {
        ServletContext context = getServletContext();
        userService = (UserService) context.getAttribute("userService");
        plantService = (PlantService) context.getAttribute("plantService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String type = req.getParameter("type");
        String id = req.getParameter("id");
        resp.setContentType("text/plain");
        switch (type) {
            case "user":
                String login = req.getParameter("login");
                UserDto user = userService.getUser(login);
                if (user != null && (id == null || Long.valueOf(id) != user.getId())) {
                    resp.getWriter().write("already registered");
                } else resp.getWriter().write("ok");
                break;
            case "plant":
                String name = req.getParameter("name");
                PlantInfoDto plant = plantService.getPlantByName(name);
                if (plant != null && (id == null || Long.valueOf(id) != plant.getId())) {
                    resp.getWriter().write("already registered");
                } else resp.getWriter().write("ok");
        }
    }
}