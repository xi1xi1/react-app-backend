package com.example.quiz1.controller;

import com.example.quiz1.mapper.UserMapper;
import com.example.quiz1.model.user.PageBean;
import com.example.quiz1.model.Result;
import com.example.quiz1.model.user.User;
import com.example.quiz1.service.UserService;
import com.example.quiz1.utils.JwtUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class UserController {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserService userService;

    @PostMapping("/register")
//      public Result addUser(String username, String password, String checkpassword)
    public Result register(@RequestBody Map<String, String> registerData){
        String username = registerData.get("username");
        String password = registerData.get("password");
        String checkpassword = registerData.get("checkpassword");

        if (StringUtils.isAnyBlank(username, password, checkpassword)) {
            return Result.error("用户名或密码为空");
        }
        final String role = "0";  //普通用户;
        Result result = userService.saveUser(username, password, checkpassword,role);
        return result;
    }

    @PostMapping("/addUser")
    //public Result addUser(String username, String password, String checkpassword)
    public Result addUser(@RequestBody Map<String, String> userData){
        String username = userData.get("username");
        String password = userData.get("password");
        String checkpassword = userData.get("checkpassword");
        String role = userData.get("userrole");

        if (StringUtils.isAnyBlank(username, password, checkpassword, role)) {
            return Result.error("用户名或密码为空");
        }
        Result result = userService.saveUser(username, password, checkpassword,role);
        return result;
    }

    @PostMapping("/login")
    public Result login(@RequestBody Map<String, String> loginData){
        String username = loginData.get("username");
        String password = loginData.get("password");

        if (StringUtils.isAnyBlank(username, password)) {
            return Result.error("用户名或密码为空");
        }

        User userResult = userService.login(username, password);
        if(userResult != null){
            // 检查用户角色：如果是普通用户(role=0)，不允许登录管理前端
            if(userResult.getUserRole() == 0){
                return Result.error("invalid account");
            }

            // 使用 JwtUtil.generateToken 方法，传递用户名
            String token = JwtUtil.generateToken(userResult.getUserName());
            Result result = Result.success("用户登录成功");
            result.setData(token);
            return result;
        }else{
            return Result.error("用户登录失败");
        }
    }

    @PostMapping("/user/login")
    public Result userLogin(@RequestBody Map<String, String> loginData){
        String username = loginData.get("username");
        String password = loginData.get("password");

        if (StringUtils.isAnyBlank(username, password)) {
            return Result.error("用户名或密码为空");
        }

        User userResult = userService.login(username, password);
        if(userResult != null){
            // 使用 JwtUtil.generateToken 方法，传递用户名
            String token = JwtUtil.generateToken(userResult.getUserName());
            Result result = Result.success("用户登录成功");
            result.setData(token);
            return result;
        }else{
            return Result.error("用户登录失败");
        }
    }



    @GetMapping ("/deleteById")
    public Result deleteUserById(Long id) {
        boolean success = userService.deleteUserById(id);
        if (success) {
            return Result.success("用户已删除");
        }
        return Result.error("用户不存在或已被删除");
    }

    @GetMapping("/deleteByName")
    public Result deleteUser(String username) {
        boolean success = userService.deleteUserByName(username);
        if (success) {
            return Result.success("用户已删除");
        }
        return Result.error("用户不存在或已被删除");
    }

    @GetMapping("/users")
    public Result getPage(@RequestParam(defaultValue="1")Integer page, @RequestParam(defaultValue="5")Integer pageSize){
        PageBean pageBean=userService.page(page, pageSize);
        return Result.success(pageBean);
    }

    @GetMapping("/findUser")
    public Result getUser(String keyword){
        List<User> users=userService.findByName(keyword);
        return Result.success(users);
    }

    // UserController.java
    // UserController.java - 修改updateUser方法
    @PostMapping("/updateUser")
    public Result updateUser(@RequestBody Map<String, Object> request) {
        try {
            Long id = Long.valueOf(request.get("id").toString());
            String username = (String) request.get("username");
            String password = (String) request.get("password");

            System.out.println("更新用户参数: id=" + id + ", username=" + username);

            boolean success = userService.updateUser(id, username, password);
            if (success) {
                return Result.success("用户更新成功");
            }
            return Result.error("用户更新失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("参数错误: " + e.getMessage());
        }
    }
}
