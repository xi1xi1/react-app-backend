package com.example.quiz1.service.impl;

import com.example.quiz1.mapper.UserMapper;
import com.example.quiz1.model.user.PageBean;
import com.example.quiz1.model.Result;
import com.example.quiz1.model.user.User;
import com.example.quiz1.service.UserService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    public Result saveUser(String username, String password, String checkpassword,String role) {
        //代码逻辑步骤；
        //1、用户输入的账户和密码不能为空；
        if (StringUtils.isAnyBlank(username, password, checkpassword)) {
            return Result.error("用户名或密码为空");
        }

        if (!password.equals(checkpassword)) {
            return Result.error("两次输入的密码不一致");
        }

        String regex = "^[a-zA-Z0-9]+$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(username);
        if (!matcher.matches()) {
            return Result.error("用户名包含特殊字符");
        }

        //涉及到数据库查询；暂时不实现；
        int userExist = userMapper.existsByName(username);
        if (userExist > 0) {
            return Result.error("用户名已经存在");
        }

        //对密码进行加密
        final String SALT = "com.quiz";
        String encrptedPassword = DigestUtils.md5DigestAsHex((SALT + password).getBytes());

        User user = new User();
        user.setUserName(username);
        user.setUserPassword(encrptedPassword);
        user.setUserRole(Integer.parseInt(role));
        /**
         * 注册默认是普通用户，所以userRole设置为0；
         */
//        user.setUserRole(0);
        user.setIsDelete(0);

        Date now = new Date();
        user.setCreateTime(now);
        user.setUpdateTime(now);

        //4.插入到数据库；
        int result = userMapper.saveUser(user);

        if (result > 0)
            return Result.success("新增用户成功");
        else
            return Result.error("注册用户失败");

    }
        @Override
        public boolean deleteUserById(Long id) {
            int result = userMapper.deleteUserById(id);
            return result > 0;
        }

        @Override
        public boolean deleteUserByName(String username) {  // 修正方法名
            int result = userMapper.deleteByUsername(username);
            return result > 0;
        }

        @Override
        public PageBean page(Integer page, Integer pageSize){
            //获取总的记录数；
            Integer total=userMapper.count();

            //获取分页查询结果列表；
            Integer start = (page-1)*pageSize;
            List<User> userList=userMapper.page(start, pageSize);

            //封装PageBean对象；
            PageBean pageBean = new PageBean();
            pageBean.setTotal(total);
            pageBean.setRows(userList);

            return pageBean;
        }
        @Override
        public List<User> findByName(String keyword){
            List<User> userList=userMapper.findByName(keyword);
            for(User user:userList){
                user.setUserPassword("*******");
            }
            return userList;
        }

    // UserServiceImpl.java
    @Override
    public boolean updateUser(Long id, String username, String password) {
        try {
            // 对密码进行加密
            final String SALT = "com.quiz";
            String encryptedPassword = DigestUtils.md5DigestAsHex((SALT + password).getBytes());

            int result = userMapper.updateUser(id, username, encryptedPassword);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public User login(String username, String password){
        //对密码进行加密;
        final String SALT = "com.quiz";
        String encrptedPassword = DigestUtils.md5DigestAsHex((SALT + password).getBytes());

        return userMapper.getByNameAndPassword(username,encrptedPassword);
    }


}

