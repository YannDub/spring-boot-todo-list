package com.todo.exception;

public class TaskTitleBlankException extends RuntimeException {
    public TaskTitleBlankException(String message) {
        super(message);
    }
}
