package com.example.quiz1.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result {
    private Integer code; // 1是成功，0是失败
    private String msg;   // 成功消息或者失败消息
    private Object data;  // 放数据

    // 成功静态方法（无数据）
    public static Result success() {
        return new Result(1, "操作成功", null);
    }

    // 成功静态方法（带数据）
    public static Result success(Object data) {
        return new Result(1, "操作成功", data);
    }

    // 成功静态方法（自定义消息和数据）
    public static Result success(String msg, Object data) {
        return new Result(1, msg, data);
    }

    public static Result success(String msg) {
        return new Result(1, msg, null);
    }

    // 失败静态方法
    public static Result error(String msg) {
        return new Result(0, msg, null);
    }

    // 失败静态方法（带数据）
    public static Result error(String msg, Object data) {
        return new Result(0, msg, data);
    }
}