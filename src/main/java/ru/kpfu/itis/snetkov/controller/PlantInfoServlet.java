package ru.kpfu.itis.snetkov.controller;

import ru.kpfu.itis.snetkov.dto.CommentDto;
import ru.kpfu.itis.snetkov.dto.PlantInfoDto;
import ru.kpfu.itis.snetkov.service.CommentsService;
import ru.kpfu.itis.snetkov.service.PlantService;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet("/plants/*")
public class PlantInfoServlet extends HttpServlet {
    private PlantService plantService;
    private CommentsService commentsService;

    @Override
    public void init() throws ServletException {
        ServletContext context = getServletContext();
        plantService = (PlantService) context.getAttribute("plantService");
        commentsService = (CommentsService) context.getAttribute("commentsService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException, IOException {
        String pathInfo = req.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Plant ID is required");
            return;
        }

        try {
            String idStr = pathInfo.substring(1);
            Long plantId = Long.parseLong(idStr);

            PlantInfoDto plant = plantService.getPlantById(plantId);

            if (plant == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Plant not found with id: " + plantId);
                return;
            }

            List<CommentDto> comments = commentsService.getComments(plantId);

            if (plant.getCreatedAt() != null) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                String formattedDate = plant.getCreatedAt().format(formatter);
                req.setAttribute("formattedCreatedAt", formattedDate);
            }

            req.setAttribute("plant", plant);
            req.setAttribute("comments", comments);

            req.getRequestDispatcher("/WEB-INF/plant_detail.ftl").forward(req, resp);

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Server error: " + e.getMessage());
        }
    }
}
