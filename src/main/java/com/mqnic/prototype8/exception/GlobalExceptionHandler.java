package com.mqnic.prototype8.exception;


import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;


@ControllerAdvice
public class GlobalExceptionHandler {

    // 404 에러 처리 (잘못된 URL 요청 등)
    @ExceptionHandler(NoHandlerFoundException.class)
    public String handleNotFoundException(NoHandlerFoundException e, Model model) {
        model.addAttribute("message", "페이지를 찾을 수 없습니다.");
        return "error/404"; // templates/error/404.html
    }

    // 500 에러 처리 (서버 내부 오류)
    @ExceptionHandler(Exception.class)
    public String handleException(Exception e, Model model) {
        model.addAttribute("message", "서버 내부 오류가 발생했습니다.");
        return "error/500"; // templates/error/500.html
    }
}
