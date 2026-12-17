package com.itdo.backend.global.response;

import com.itdo.backend.global.exception.ErrorCode;
import lombok.Getter;

@Getter
public class ApiResponse<T> {
    private final boolean success;
    private final String code;
    private final String message;
    private final T data;

    private ApiResponse(boolean success, String code, String message, T data) {
        this.success = success;
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> ApiResponse<T> success(SuccessCode successCode, T data) {
        return success(successCode, successCode.getMessage(), data);
    }
    public static <T> ApiResponse<T> success(SuccessCode successCode, String message, T data) {
        return new ApiResponse<>(true, successCode.name(), message, data);
    }
    public static ApiResponse<Void> success(SuccessCode successCode) {
        return success(successCode, null);
    }

    public static ApiResponse<Void> error(ErrorCode errorCode, String message) {
        return error(errorCode, message, null);
    }
    public static <T> ApiResponse<T> error(ErrorCode errorCode, String message, T data) {
        return new ApiResponse<>(false, errorCode.name(), message, data);
    }
    public static ApiResponse<Void> error(ErrorCode errorCode) {
        return error(errorCode, errorCode.getMessage());
    }

}
