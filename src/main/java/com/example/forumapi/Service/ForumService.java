package com.example.forumapi.Service;

import com.example.forumapi.Repository.ForumRepository;
import com.example.forumapi.dto.Forum;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ForumService {
    private final ForumRepository forumRepository;

    public ForumService(ForumRepository forumRepository) {
        this.forumRepository = forumRepository;
    }

    public List<Forum> findAll() { return forumRepository.findAll(); }

    @Transactional
    public Forum saveForum(long userId, Forum forum) {
        if (forum.getTitle() == null || forum.getTitle().isEmpty()) {
            throw new IllegalArgumentException("Title is empty");
        }

        forumRepository.insertForum(userId,forum);
        return forum;
    }
}
