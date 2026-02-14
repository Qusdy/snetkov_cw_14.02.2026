package ru.kpfu.itis.snetkov.service;

import ru.kpfu.itis.snetkov.dto.CommentDto;

import java.util.List;

public interface CommentsService {
    boolean save(CommentDto comment);
    List<CommentDto> getComments(Long plantId);
}
