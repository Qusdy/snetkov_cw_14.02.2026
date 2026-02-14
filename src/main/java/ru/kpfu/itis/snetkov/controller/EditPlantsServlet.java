package ru.kpfu.itis.snetkov.controller;

import ru.kpfu.itis.snetkov.dto.PlantInfoDto;
import ru.kpfu.itis.snetkov.entity.Plant;
import ru.kpfu.itis.snetkov.service.FileUploadService;
import ru.kpfu.itis.snetkov.service.PlantService;
import ru.kpfu.itis.snetkov.util.CloudinaryUtil;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

@WebServlet(urlPatterns = {"/plants/edit"})
@MultipartConfig(maxFileSize = 5*1024*1024, maxRequestSize = 10*1024*1024)
public class EditPlantsServlet extends HttpServlet {
    private FileUploadService fileUploader;
    private PlantService plantService;

    @Override
    public void init() throws ServletException {
        ServletContext context = getServletContext();
        fileUploader = (FileUploadService) context.getAttribute("fileUploader");
        plantService = (PlantService) context.getAttribute("plantService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Plant ID is required");
            return;
        }

        try {
            Long plantId = Long.parseLong(idParam);
            PlantInfoDto plant = plantService.getPlantById(plantId);

            if (plant == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Plant not found");
                return;
            }

            req.setAttribute("plant", plant);

            req.getRequestDispatcher("/WEB-INF/plant_edit.ftl").forward(req, resp);

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid plant ID");
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Plant ID is required");
            return;
        }

        try {
            Long plantId = Long.parseLong(idParam);
            String name = req.getParameter("name");
            String category = req.getParameter("category");
            int dangerLevel = Integer.parseInt(req.getParameter("dangerLevel"));
            String description = req.getParameter("description");
            String safetyInfo = req.getParameter("safetyInfo");

            PlantInfoDto existingPlant = plantService.getPlantById(plantId);
            if (existingPlant == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Plant not found");
                return;
            }

            String imageUrl = existingPlant.getImageUrl();

            Part part = req.getPart("image");
            if (part != null && part.getSize() > 0) {
                File file = new File(CloudinaryUtil.generateUuidFileName(part.getSubmittedFileName()));
                InputStream content = part.getInputStream();

                FileOutputStream outputStream = new FileOutputStream(file);
                byte[] buffer = new byte[content.available()];
                content.read(buffer);
                outputStream.write(buffer);
                outputStream.close();
                imageUrl = fileUploader.upload(file);
            }

            Plant updatedPlant = new Plant(name, category, dangerLevel, description, safetyInfo, imageUrl);
            updatedPlant.setId(plantId);

            plantService.updatePlant(updatedPlant);
            resp.sendRedirect("/plants/" + plantId);

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid plant ID");
        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error updating plant: " + e.getMessage());
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long idParam = Long.valueOf(req.getParameter("id"));
        boolean ans = plantService.deletePlant(idParam);
        if (!ans)resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
        else resp.setStatus(HttpServletResponse.SC_OK);
    }
}

