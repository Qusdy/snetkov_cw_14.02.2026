package ru.kpfu.itis.snetkov.controller;

import ru.kpfu.itis.snetkov.service.TagService;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/tag")
public class TagServlet extends HttpServlet {
    private TagService tagService;

    @Override
    public void init() throws ServletException {
        ServletContext context = getServletContext();
        tagService = (TagService) context.getAttribute("tagService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long plantId = Long.valueOf(req.getParameter("plantId"));
        String line = req.getParameter("tagNames");
        tagService.addTagsToPlant(plantId, tagService.convert(line));
        resp.sendRedirect("/plants/edit?id=" + plantId);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long plantId = Long.valueOf(req.getParameter("plantId"));
        Long tagId = Long.valueOf(req.getParameter("tagId"));
        tagService.delete(plantId, tagId);
        resp.setStatus(HttpServletResponse.SC_OK);
    }
}
