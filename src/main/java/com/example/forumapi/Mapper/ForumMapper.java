package com.example.forumapi.Mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ForumMapper {
    @Select("SELECT * FROM thread")
    List<Thread> selectAll();

    
}

