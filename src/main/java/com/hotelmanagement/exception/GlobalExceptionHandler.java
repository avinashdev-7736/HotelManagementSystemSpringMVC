package com.hotelmanagement.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidCredentialsException.class)
    public String handleInvalidCredentials(InvalidCredentialsException exception, Model model) {
        model.addAttribute("errorMessage", exception.getMessage());
        return "auth/login";
    }

    @ExceptionHandler({
            RoomNotFoundException.class,
            CustomerNotFoundException.class,
            UserNotFoundException.class,
            BookingNotFoundException.class,
            PaymentNotFoundException.class
    })
    public String handleNotFoundExceptions(RuntimeException exception, Model model) {
        model.addAttribute("errorMessage", exception.getMessage());
        return "error/404";
    }

    @ExceptionHandler({
            RoomUnavailableException.class,
            BookingException.class,
            PaymentException.class,
            BusinessException.class
    })
    public String handleBusinessExceptions(RuntimeException exception, Model model) {
        model.addAttribute("errorMessage", exception.getMessage());
        return "error/500";
    }

    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception exception, Model model) {
        exception.printStackTrace();
        model.addAttribute("errorMessage", exception.getMessage());
        return "error/500";
    }
}