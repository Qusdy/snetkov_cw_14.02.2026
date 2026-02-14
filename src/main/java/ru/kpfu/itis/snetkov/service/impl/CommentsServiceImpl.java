package ru.kpfu.itis.snetkov.service.impl;

import ru.kpfu.itis.snetkov.dao.CommentDao;
import ru.kpfu.itis.snetkov.dto.CommentDto;
import ru.kpfu.itis.snetkov.entity.Comment;
import ru.kpfu.itis.snetkov.service.CommentsService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CommentsServiceImpl implements CommentsService {
    private final CommentDao commentDao;

    public CommentsServiceImpl(CommentDao commentDao) {
        this.commentDao = commentDao;
    }

    @Override
    public boolean save(CommentDto comment) {
        return commentDao.save(this.convert(comment));
    }

    @Override
    public List<CommentDto> getComments(Long plantId) {
        try {
            return commentDao.getByPlantId(plantId).stream().map(this::convert).toList();
        } catch (SQLException e) {
            return new ArrayList<>();
        }
    }

    private Comment convert(CommentDto dto) {
        return new Comment(dto.getId(), dto.getUsername(), dto.getUserId(), dto.getPlantId(), dto.getText(), dto.getCreated_at());
    }

    private CommentDto convert(Comment comment) {
        return new CommentDto(comment.getId(), comment.getUsername(), comment.getUserId(), comment.getPlantId(), comment.getText(), comment.getCreated_at());
    }
}
