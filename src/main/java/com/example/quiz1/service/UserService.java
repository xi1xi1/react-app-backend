package com.example.quiz1.service;

import com.example.quiz1.model.user.PageBean;
import com.example.quiz1.model.Result;
import com.example.quiz1.model.user.User;

import java.util.List;

public interface UserService {
    //add user to sql
    public Result saveUser(String username, String password, String checkpassword, String role);

    //接口：
    public boolean deleteUserById(Long id);
    public boolean deleteUserByName(String username);

    public PageBean page(Integer page, Integer pageSize);

    public List<User> findByName(String keyword);

    // UserService.java
    boolean updateUser(Long id, String username, String password);

    public User login(String username, String password);


}
