package ru.kpfu.itis.snetkov.dao;

import ru.kpfu.itis.snetkov.entity.Comment;

import java.sql.SQLException;
import java.util.List;

public interface CommentDao {
    boolean save(Comment comment);
    List<Comment> getByPlantId(Long plantId) throws SQLException;
}
