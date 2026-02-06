package com.istlc.backend.productos_lfgl.productos_api_lfgl.common.exception;

public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}