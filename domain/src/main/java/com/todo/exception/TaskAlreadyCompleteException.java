package com.todo.exception;

public class TaskAlreadyCompleteException extends RuntimeException {

    public TaskAlreadyCompleteException(final String message) {
        super(message);
    }
}
