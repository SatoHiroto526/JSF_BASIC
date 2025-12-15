package com.example.exception;

public class OriginalException extends RuntimeException {
    public OriginalException() {
        super("独自例外が発生しました");
    }
}
