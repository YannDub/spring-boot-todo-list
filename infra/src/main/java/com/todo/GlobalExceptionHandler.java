package com.todo;

import com.todo.exception.ProjectNotFoundException;
import com.todo.exception.TaskAlreadyCompleteException;
import com.todo.exception.TaskNotFoundException;
import com.todo.exception.TaskTitleBlankException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({TaskNotFoundException.class, ProjectNotFoundException.class})
    public ProblemDetail handleTaskNotFoundException(final Exception ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler({TaskAlreadyCompleteException.class, TaskTitleBlankException.class})
    public ProblemDetail handleTaskAlreadyCompleteException(final Exception ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
    }
}
