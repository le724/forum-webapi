package com.example.forumapi.Service;

import com.example.forumapi.Repository.ForumRepository;
import com.example.forumapi.dto.Forum;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ForumService {
    private final ForumRepository forumRepository;

    public ForumService(ForumRepository forumRepository) {
        this.forumRepository = forumRepository;
    }

    public List<Forum> findAll() { return forumRepository.findAll(); }
}
