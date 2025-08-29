package com.helpvictory.modules.hello.mapper;

import com.helpvictory.modules.hello.model.Hello;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface HelloMapper {
    @Select("SELECT id, message, created_at as createdAt FROM hello")
    List<Hello> findAll();
    @Insert("INSERT INTO hello(message, created_at) VALUES(#{message}, #{createdAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Hello hello);
}
