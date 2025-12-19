package com.lzx.result;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通用返回结果类（简化代码）
 * @param <T> 数据类型
 */
@Data
public class Result<T> {
    private boolean success;
    private String msg;
    private T data;

    public Result(boolean success, String msg, T data) {
        this.success = success;
        this.msg = msg;
        this.data = data;
    }

    public static <T> Result<T> ok(String msg, T data) {
        return new Result<>(true, msg, data);
    }

    public static <T> Result<T> ok(String msg) {
        return new Result<>(true, msg, null);
    }

    public static <T> Result<T> error(String msg) {
        return new Result<>(false, msg, null);
    }
}