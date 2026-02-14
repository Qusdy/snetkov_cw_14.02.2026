package ru.kpfu.itis.snetkov.listeners;

import ru.kpfu.itis.snetkov.dao.CommentDao;
import ru.kpfu.itis.snetkov.dao.PlantDao;
import ru.kpfu.itis.snetkov.dao.TagsDao;
import ru.kpfu.itis.snetkov.dao.UserDao;
import ru.kpfu.itis.snetkov.dao.impl.CommentDaoImpl;
import ru.kpfu.itis.snetkov.dao.impl.PlantDaoImpl;
import ru.kpfu.itis.snetkov.dao.impl.TagsDaoImpl;
import ru.kpfu.itis.snetkov.dao.impl.UserDaoImpl;
import ru.kpfu.itis.snetkov.entity.Comment;
import ru.kpfu.itis.snetkov.entity.User;
import ru.kpfu.itis.snetkov.service.*;
import ru.kpfu.itis.snetkov.service.impl.*;
import ru.kpfu.itis.snetkov.util.DatabaseConnectionUtil;
import ru.kpfu.itis.snetkov.util.PasswordUtil;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.sql.Connection;
import java.sql.SQLException;

@WebListener
public class AppContextListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            Connection connection = DatabaseConnectionUtil.getConnection();

            UserDao userDao = new UserDaoImpl(connection);
            PlantDao plantDao = new PlantDaoImpl(connection);
            CommentDao commentDao = new CommentDaoImpl(connection);
            TagsDao tagsDao = new TagsDaoImpl(connection);

            UserService userService = new UserServiceImpl(userDao);
            PlantService plantService = new PlantServiceImpl(plantDao, tagsDao);
            TagService tagService = new TagServiceImpl(tagsDao);
            FileUploadService uploadService = new FileUploadServiceImpl();
            CommentsService commentsService = new CommentsServiceImpl(commentDao);
            createAdminUser(userService);


            ServletContext context = sce.getServletContext();
            context.setAttribute("userService", userService);
            context.setAttribute("plantService", plantService);
            context.setAttribute("fileUploader", uploadService);
            context.setAttribute("commentsService", commentsService);
            context.setAttribute("tagService", tagService);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void createAdminUser(UserService userService) {
        if (userService.getUser("admin") == null) {
            userService.save(new User("admin", "admin", "ADMIN"));
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        DatabaseConnectionUtil.close();
    }
}
