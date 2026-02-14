package ru.kpfu.itis.snetkov.controller;

import ru.kpfu.itis.snetkov.dto.CommentDto;
import ru.kpfu.itis.snetkov.dto.UserDto;
import ru.kpfu.itis.snetkov.service.CommentsService;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/comment")
public class CommentServlet extends HttpServlet {
    private CommentsService commentsService;

    @Override
    public void init() throws ServletException {
        ServletContext context = getServletContext();
        commentsService = (CommentsService) context.getAttribute("commentsService");
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long plantId = Long.valueOf(req.getParameter("plantId"));
        String text = req.getParameter("text");
        HttpSession session = req.getSession();
        Long userId = ((UserDto)session.getAttribute("user")).getId();
        commentsService.save(new CommentDto(userId, plantId, text));

        resp.sendRedirect("/plants/" + plantId);
    }
}