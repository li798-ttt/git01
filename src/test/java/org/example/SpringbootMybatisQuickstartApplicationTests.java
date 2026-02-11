package org.example;

import com.hanjia.pojo.User;
import org.example.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class SpringbootMybatisQuickstartApplicationTests {
    @Autowired
    private UserMapper userMapper;

    @Test
    public void testFindAll() {
        List<User> userList = userMapper.findAll();
        userList.forEach(System.out::println);
    }
    @Test
    public void testDeleteById() {
         userMapper.deleteById(5);

    }
    @Test
    public void testInsert() {
        User user = new User(null, "hanjia", "123456", "寒假", 18);
        userMapper.insert(user);
    }
    @Test
    public void testUpdate() {
        User user = new User(2, "douyin", "123414", "抖音", 20);
        userMapper.update(user);
    }
    @Test
    public void testfindByUsernameAndPassword() {
        User user = userMapper.findByUsernameAndPassword("hanjia","123456");
        System.out.println( user);
        }
}
