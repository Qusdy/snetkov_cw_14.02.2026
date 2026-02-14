package ru.kpfu.itis.snetkov.controller;

import ru.kpfu.itis.snetkov.service.PlantService;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "")
public class MainServlet extends HttpServlet {
    private PlantService plantService;

    @Override
    public void init() throws ServletException {
        ServletContext context = getServletContext();
        plantService = (PlantService) context.getAttribute("plantService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        req.setAttribute("plants", plantService.getPlantsCards());
        req.getRequestDispatcher("/WEB-INF/main.ftl").forward(req, resp);
    }
}
