package ru.kpfu.itis.snetkov.controller;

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

@WebServlet(urlPatterns = {"/new_plant"})
@MultipartConfig(maxFileSize = 5*1024*1024, maxRequestSize = 10*1024*1024)
public class NewPlantServlet extends HttpServlet {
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
        req.getRequestDispatcher("/WEB-INF/new_plant.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String category = req.getParameter("category");
        int dangerLevel = Integer.parseInt(req.getParameter("dangerLevel"));
        String description = req.getParameter("description");
        String safetyInfo = req.getParameter("safetyInfo");

        Part part = req.getPart("image");
        File file = new File(CloudinaryUtil.generateUuidFileName(part.getSubmittedFileName()));
        InputStream content = part.getInputStream();

        FileOutputStream outputStream = new FileOutputStream(file);
        byte[] buffer = new byte[content.available()];
        content.read(buffer);
        outputStream.write(buffer);
        outputStream.close();
        String image_url = fileUploader.upload(file);
        plantService.createPlant(new Plant(name, category, dangerLevel, description, safetyInfo, image_url));
        resp.sendRedirect("/");
    }
}
