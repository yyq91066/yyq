package com.example.qking.mapper;

import com.example.qking.entity.Post;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PostMapper {
    @Select("SELECT * FROM posts")
    List<Post> findAll();

    @Select("SELECT * FROM posts WHERE id = #{id}")
    Post findById(Long id);

    @Insert("INSERT INTO posts(title, content, author, create_time, update_time) VALUES(#{title}, #{content}, #{author}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Post post);

    @Update("UPDATE posts SET title = #{title}, content = #{content}, author = #{author}, update_time = #{updateTime} WHERE id = #{id}")
    void update(Post post);

    @Delete("DELETE FROM posts WHERE id = #{id}")
    void deleteById(Long id);
}