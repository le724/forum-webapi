package com.example.forumapi.Repository;

import com.example.forumapi.Mapper.ForumMapper;
import com.example.forumapi.dto.Forum;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ForumRepository {
    private final ForumMapper forumMapper;

    public ForumRepository(ForumMapper forumMapper) {
        this.forumMapper = forumMapper;
    }

    public List<Forum> findAll() {return forumMapper.selectAll();}

    public int insertForum(long userId,Forum forum) {
        return forumMapper.insertForum(userId,forum);
    }
}
