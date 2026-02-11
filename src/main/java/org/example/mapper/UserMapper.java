package org.example.mapper;

import com.hanjia.pojo.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
   // @Select("select * from user")
    public List<User> findAll();
    @Delete("delete from user where id = #{id}")
    public void deleteById(Integer id);
    @Insert("insert into user(username,password,name,age) values(#{username},#{password},#{name},#{age})")
    public void insert(User user);
    @Update("update user set username = #{username},password=#{password},name=#{name},age=#{age} where id = #{id}")
    public void update(User user);
    @Select("select * from user where username = #{username1} and password = #{password1}")
    public User findByUsernameAndPassword(@Param("username1") String username,@Param("password1") String password);
}
