package com.example.forumapi.Mapper;

import com.example.forumapi.dto.Forum;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ForumMapper {
    @Select("SELECT * FROM forum")
    List<Forum> selectAll();

    @Insert("INSERT INTO forum (user_id,title) VALUES(#{userId},#{title})")
    int insertForum(long userId,Forum forum);
}

